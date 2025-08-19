package com.byted.cast.linkcommon.cybergarage.http;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class HTTPServer implements Runnable {
    public static final String VERSION = "1.0";
    public CallbackRunnable _d_p;
    public InetAddress bindAddr;
    public int bindPort;
    public HTTPServerType httpServerType;
    public final ContextManager.CastContext mCastContext;
    public final CastLogger mLogger;
    public final CastMonitor mMonitor;
    public int timeout = 20000;
    public ListenerList httpRequestListenerList = new ListenerList();
    public Thread httpServerThread = null;
    public ServerSocket serverSock = null;

    public InetAddress getBindInetAddress() {
        return this.bindAddr;
    }

    public int getBindPort() {
        return this.bindPort;
    }

    public ServerSocket getServerSock() {
        return this.serverSock;
    }

    public synchronized int getTimeout() {
        return this.timeout;
    }

    public boolean isOpened() {
        if (this.serverSock != null) {
            return true;
        }
        return false;
    }

    public boolean stop() {
        this.httpServerThread = null;
        return true;
    }

    public String getBindAddress() {
        InetAddress inetAddress = this.bindAddr;
        if (inetAddress == null) {
            return "";
        }
        return inetAddress.toString();
    }

    public Socket accept() throws IOException {
        ServerSocket serverSocket = this.serverSock;
        if (serverSocket == null) {
            return null;
        }
        Socket socketAccept = serverSocket.accept();
        socketAccept.setSoTimeout(getTimeout());
        return socketAccept;
    }

    public boolean close() throws IOException {
        ServerSocket serverSocket = this.serverSock;
        if (serverSocket == null) {
            return true;
        }
        try {
            serverSocket.close();
            this.serverSock = null;
            this.bindAddr = null;
            this.bindPort = 0;
            return true;
        } catch (Exception e) {
            this.mLogger.e(e.getMessage());
            return false;
        }
    }

    /* renamed from: com.byted.cast.linkcommon.cybergarage.http.HTTPServer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$byted$cast$linkcommon$cybergarage$http$HTTPServerType;

        static {
            int[] iArr = new int[HTTPServerType.values().length];
            $SwitchMap$com$byted$cast$linkcommon$cybergarage$http$HTTPServerType = iArr;
            try {
                iArr[HTTPServerType.DLNA_SINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$byted$cast$linkcommon$cybergarage$http$HTTPServerType[HTTPServerType.DLNA_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$byted$cast$linkcommon$cybergarage$http$HTTPServerType[HTTPServerType.BDLINK_SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$byted$cast$linkcommon$cybergarage$http$HTTPServerType[HTTPServerType.BDLINK_SINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String getName() {
        String property = System.getProperty("os.name");
        String property2 = System.getProperty("os.version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(property);
        sb.append("/");
        sb.append(property2);
        sb.append(" ");
        sb.append("CyberHTTP");
        sb.append("/");
        sb.append("1.0");
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        if (!isOpened()) {
            return;
        }
        this.mLogger.d("HTTPServer", "start run");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        while (this.httpServerThread == threadCurrentThread) {
            Thread.yield();
            try {
                Socket socketAccept = accept();
                if (socketAccept != null) {
                    Dispatcher.getInstance().enqueue(new HTTPSocketRunnable(this.mCastContext, this, socketAccept));
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.httpServerType);
                sb.append("Http server run exception:");
                sb.append(e.getMessage());
                trackStartServerInfoEvent(StringBuilderCache.release(sb));
            }
        }
        this.mLogger.d("HTTPServer", "finish run");
    }

    public boolean start() throws JSONException {
        String str = "_DLNA_SEARCH";
        if (this.serverSock == null) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            if (HTTPServerType.DLNA_SOURCE != this.httpServerType) {
                str = "";
            }
            sb.append(str);
            sb.append(" start server failure serverSock null");
            castLogger.d("HTTPServer", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.httpServerType);
            sb2.append(" start server failure serverSock null");
            trackStartServerInfoEvent(StringBuilderCache.release(sb2));
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.httpServerType);
        sb3.append(".HTTPServer/");
        StringBuilder sb4 = new StringBuilder(StringBuilderCache.release(sb3));
        sb4.append(this.serverSock.getLocalSocketAddress());
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb5 = StringBuilderCache.get();
        if (HTTPServerType.DLNA_SOURCE != this.httpServerType) {
            str = "";
        }
        sb5.append(str);
        sb5.append(" start HTTPServer name:");
        sb5.append((Object) sb4);
        castLogger2.d("HTTPServer", StringBuilderCache.release(sb5));
        TransmitThread transmitThread = new TransmitThread(this, sb4.toString());
        this.httpServerThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        return true;
    }

    public void addRequestListener(HTTPRequestListener hTTPRequestListener) {
        this.httpRequestListenerList.add(hTTPRequestListener);
    }

    public void removeRequestListener(HTTPRequestListener hTTPRequestListener) {
        this.httpRequestListenerList.remove(hTTPRequestListener);
    }

    public synchronized void setTimeout(int i) {
        this.timeout = i;
    }

    public void performRequestListener(HTTPRequest hTTPRequest) {
        int size = this.httpRequestListenerList.size();
        for (int i = 0; i < size; i++) {
            ((HTTPRequestListener) this.httpRequestListenerList.get(i)).httpRequestRecieved(hTTPRequest);
        }
    }

    private void trackStartServerInfoEvent(String str) throws JSONException {
        this.mLogger.w("HTTPServer", str);
        int i = AnonymousClass1.$SwitchMap$com$byted$cast$linkcommon$cybergarage$http$HTTPServerType[this.httpServerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mMonitor.sendSinkEvent("BDLink_Start_Server_Info", str);
                        return;
                    }
                    return;
                }
                this.mMonitor.sendSourceEvent("BDLink_Start_Server_Info", str);
                return;
            }
            this.mMonitor.sendSourceEvent("BDDLNA_Start_Server_Info", str);
            return;
        }
        this.mMonitor.sendSinkEvent("BDDLNA_Start_Server_Info", str);
    }

    public HTTPServer(ContextManager.CastContext castContext, HTTPServerType hTTPServerType) {
        this.httpServerType = hTTPServerType;
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
    }

    public boolean open(InetAddress inetAddress, int i) throws JSONException, IOException {
        if (this.serverSock != null) {
            return true;
        }
        try {
            this.bindAddr = inetAddress;
            this.bindPort = i;
            ServerSocket serverSocket = new ServerSocket();
            this.serverSock = serverSocket;
            serverSocket.setReuseAddress(true);
            this.serverSock.bind(new InetSocketAddress(this.bindAddr, this.bindPort), 0);
            if (this.serverSock.getLocalPort() != this.bindPort) {
                this.bindPort = this.serverSock.getLocalPort();
            }
            return true;
        } catch (IOException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start server socket failure, addr:");
            sb.append(inetAddress);
            sb.append(", bindAddr:");
            sb.append(this.bindAddr);
            sb.append(", port:");
            sb.append(this.bindPort);
            sb.append(", error:");
            sb.append(e.getMessage());
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            castLogger.w("HTTPServer", StringBuilderCache.release(sb));
            close();
            if (this.httpServerType == HTTPServerType.BDLINK_SINK) {
                CastMonitor castMonitor = CastMonitor.getInstance();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BDLink HTTPServer open failure addr:");
                sb2.append(inetAddress);
                sb2.append(",port:");
                sb2.append(i);
                sb2.append(", error: ");
                sb2.append(e.getMessage());
                castMonitor.sendSinkEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb2));
            }
            return false;
        }
    }

    public HashMap<String, String> openServer(String str, int i) throws IOException {
        HashMap<String, String> map = new HashMap<>();
        if (this.serverSock != null) {
            map.put("result", "true");
            map.put("err_exception", "");
            return map;
        }
        try {
            this.bindAddr = InetAddress.getByName(str);
            this.bindPort = i;
            ServerSocket serverSocket = new ServerSocket();
            this.serverSock = serverSocket;
            serverSocket.setReuseAddress(true);
            this.serverSock.bind(new InetSocketAddress(this.bindAddr, this.bindPort), 0);
            if (this.serverSock.getLocalPort() != this.bindPort) {
                this.bindPort = this.serverSock.getLocalPort();
            }
            map.put("result", "true");
            map.put("err_exception", "");
            return map;
        } catch (IOException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start server socket failure, addr:");
            sb.append(str);
            sb.append(", bindAddr:");
            sb.append(this.bindAddr);
            sb.append(", port:");
            sb.append(this.bindPort);
            sb.append(", error:");
            sb.append(e.getMessage());
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            castLogger.w("HTTPServer", StringBuilderCache.release(sb));
            close();
            map.put("result", "false");
            map.put("err_exception", e.getMessage());
            return map;
        }
    }

    public boolean open(String str, int i) throws JSONException, IOException {
        if (this.serverSock != null) {
            return true;
        }
        try {
            this.bindAddr = InetAddress.getByName(str);
            this.bindPort = i;
            ServerSocket serverSocket = new ServerSocket();
            this.serverSock = serverSocket;
            serverSocket.setReuseAddress(true);
            this.serverSock.bind(new InetSocketAddress(this.bindAddr, this.bindPort), 0);
            if (this.serverSock.getLocalPort() != this.bindPort) {
                this.bindPort = this.serverSock.getLocalPort();
            }
            return true;
        } catch (IOException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start server socket failure, addr:");
            sb.append(str);
            sb.append(", bindAddr:");
            sb.append(this.bindAddr);
            sb.append(", port:");
            sb.append(this.bindPort);
            sb.append(", error:");
            sb.append(e.getMessage());
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            castLogger.w("HTTPServer", StringBuilderCache.release(sb));
            close();
            if (this.httpServerType == HTTPServerType.BDLINK_SINK) {
                CastMonitor monitor = ContextManager.getMonitor(this.mCastContext);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BDLink HTTPServer open failure addr:");
                sb2.append(str);
                sb2.append(",port:");
                sb2.append(i);
                sb2.append(", error: ");
                sb2.append(e.getMessage());
                monitor.sendSinkEvent("BDLink_Start_Server_Info", StringBuilderCache.release(sb2));
            }
            return false;
        }
    }
}
