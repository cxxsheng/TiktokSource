package X;

import com.byted.cast.proxy.Config;
import com.byted.cast.proxy.ILogger;
import com.byted.cast.proxy.IServerListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.danikula.videocache.ProxyCacheException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1A0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176681A0p {
    public final Object LIZ;
    public final Map<String, C2176701A0r> LIZIZ;
    public final C2176741A0v LIZJ;
    public ILogger LIZLLL;
    public boolean LJ;
    public IServerListener LJFF;

    public final int LIZIZ() {
        int i;
        synchronized (this.LIZ) {
            Iterator it = ((ConcurrentHashMap) this.LIZIZ).values().iterator();
            i = 0;
            while (it.hasNext()) {
                i += ((C2176701A0r) it.next()).LIZ.get();
            }
        }
        return i;
    }

    public final void LIZLLL(String str) {
        ILogger iLogger;
        if (this.LJ && (iLogger = this.LIZLLL) != null) {
            iLogger.onDebug("HttpProxyCacheServer", str);
        }
    }

    public final void LIZJ(ProxyCacheException proxyCacheException) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpProxyCacheServer error: ");
        sb.append(proxyCacheException);
        String strRelease = StringBuilderCache.release(sb);
        ILogger iLogger = this.LIZLLL;
        if (iLogger != null) {
            iLogger.onError("HttpProxyCacheServer", strRelease);
        }
    }

    public C2176681A0p(Config config) {
        C2176741A0v c2176741A0v = new C2176741A0v(new C2176751A0w().LIZ, config);
        this.LIZ = new Object();
        this.LIZIZ = new ConcurrentHashMap();
        this.LJ = true;
        this.LIZJ = c2176741A0v;
        if (config != null) {
            this.LJ = config.isEnableDebug();
            this.LIZLLL = config.getLogger();
            this.LJFF = config.getServerListener();
        }
    }

    public final C2176701A0r LIZ(String str) {
        C2176701A0r c2176701A0r;
        synchronized (this.LIZ) {
            c2176701A0r = (C2176701A0r) ((ConcurrentHashMap) this.LIZIZ).get(str);
            if (c2176701A0r == null) {
                c2176701A0r = new C2176701A0r(str, this.LIZJ);
                ((ConcurrentHashMap) this.LIZIZ).put(str, c2176701A0r);
            }
        }
        return c2176701A0r;
    }

    public final void LJ(Socket socket) throws IOException {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException unused) {
            LIZLLL("Releasing input stream… Socket is closed by client.");
        } catch (IOException e) {
            LIZJ(new ProxyCacheException("Error closing socket input stream", e));
        }
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to close socket on proxy side: +");
            sb.append(e2);
            sb.append(". It seems client have already closed connection.");
            String strRelease = StringBuilderCache.release(sb);
            ILogger iLogger = this.LIZLLL;
            if (iLogger != null) {
                iLogger.onWarn("HttpProxyCacheServer", strRelease);
            }
        }
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e3) {
            LIZJ(new ProxyCacheException("Error closing socket", e3));
        }
    }
}
