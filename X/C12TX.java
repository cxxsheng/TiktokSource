package X;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.MockCrashException;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.12TX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TX extends TransmitThread {
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public int B;
    public PthreadHandlerThreadV2 C;
    public TransmitHandler D;
    public CallbackRunnable _d_p;
    public final String u;
    public final Function2<Integer, JSONObject, Unit> v;
    public LocalSocket w;
    public LocalServerSocket x;
    public DataOutputStream y;
    public DataInputStream z;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJ();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final boolean LJI() {
        LocalSocket localSocket;
        if (!this.A || (localSocket = this.w) == null || !localSocket.isConnected()) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        if (this.C == null) {
            synchronized (this) {
                if (this.C == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("VBridgeMessenger-SendMsg");
                    this.C = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.C;
                    if (pthreadHandlerThreadV22 != null) {
                        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
                        QmiHandler.setName2(transmitHandler, "VBridgeMessenger_prepareSendMsgHandler_sendMsgHandler");
                        this.D = transmitHandler;
                    }
                }
            }
        }
    }

    public final void LIZLLL() {
        try {
            if (this.x != null) {
                C19802412Tb.LIZ("VBridgeMessenger", "close server.");
            } else {
                C19802412Tb.LIZ("VBridgeMessenger", "close client.");
            }
            this.A = false;
            LocalServerSocket localServerSocket = this.x;
            if (localServerSocket != null) {
                localServerSocket.close();
            }
            DataOutputStream dataOutputStream = this.y;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
            DataInputStream dataInputStream = this.z;
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            LocalSocket localSocket = this.w;
            if (localSocket != null) {
                localSocket.close();
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.C;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
            }
            this.C = null;
            this.D = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.ms.VBridgeMessenger", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZJ("VBridgeMessenger", "closeMessenger", th);
        }
    }

    public final void LJ() {
        OutputStream outputStream;
        InputStream inputStream;
        LocalSocket localSocketAccept;
        OutputStream outputStream2;
        InputStream inputStream2;
        super.run();
        if (this.x != null) {
            try {
                this.A = true;
                C19802412Tb.LIZ("VBridgeMessenger", "server started.");
                while (this.A) {
                    LocalServerSocket localServerSocket = this.x;
                    if (localServerSocket != null) {
                        localSocketAccept = localServerSocket.accept();
                    } else {
                        localSocketAccept = null;
                    }
                    this.w = localSocketAccept;
                    if (localSocketAccept != null) {
                        C19802412Tb.LIZ("VBridgeMessenger", "client connected.");
                        LocalSocket localSocket = this.w;
                        if (localSocket != null && (inputStream2 = localSocket.getInputStream()) != null) {
                            this.z = new DataInputStream(inputStream2);
                        }
                        LocalSocket localSocket2 = this.w;
                        if (localSocket2 != null && (outputStream2 = localSocket2.getOutputStream()) != null) {
                            this.y = new DataOutputStream(outputStream2);
                        }
                        LJFF();
                    }
                }
                return;
            } catch (MockCrashException e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.ms.VBridgeMessenger", "handleServer", "com/bytedance/scx/utils/MockCrashException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.ms.VBridgeMessenger", "handleServer", "java/lang/Throwable", ProfileManager.VERSION);
                C19802412Tb.LIZJ("VBridgeMessenger", "handleServer", th);
                SCXMonitor.LIZ("VBridgeMessenger_handleServer", th.getMessage());
                return;
            }
        }
        try {
            LocalSocket localSocket3 = this.w;
            if (localSocket3 != null) {
                localSocket3.connect(new LocalSocketAddress(this.u, LocalSocketAddress.Namespace.ABSTRACT));
            }
            LocalSocket localSocket4 = this.w;
            if (localSocket4 != null && (inputStream = localSocket4.getInputStream()) != null) {
                this.z = new DataInputStream(inputStream);
            }
            LocalSocket localSocket5 = this.w;
            if (localSocket5 != null && (outputStream = localSocket5.getOutputStream()) != null) {
                this.y = new DataOutputStream(outputStream);
            }
            this.A = true;
            C19802412Tb.LIZ("VBridgeMessenger", "client started.");
            LJFF();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.scx.ms.VBridgeMessenger", "hcli", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZJ("VBridgeMessenger", "handleClient", th2);
            SCXMonitor.LIZ("VBridgeMessenger_handleClient", th2.getMessage());
        }
    }

    public final void LJFF() throws IOException {
        Integer numValueOf;
        int i;
        int i2;
        int i3;
        String str;
        byte[] bArr = new byte[32768];
        while (this.A) {
            try {
                DataInputStream dataInputStream = this.z;
                if (dataInputStream != null && dataInputStream.available() >= 0) {
                    if (this.A) {
                        DataInputStream dataInputStream2 = this.z;
                        if (dataInputStream2 != null) {
                            numValueOf = Integer.valueOf(dataInputStream2.readInt());
                        } else {
                            numValueOf = null;
                        }
                        DataInputStream dataInputStream3 = this.z;
                        if (dataInputStream3 != null) {
                            i = dataInputStream3.readInt();
                        } else {
                            i = -1;
                        }
                        DataInputStream dataInputStream4 = this.z;
                        if (dataInputStream4 != null && (i2 = dataInputStream4.readInt()) > 0) {
                            if (i2 > bArr.length) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('@');
                                sb.append(ThreadMethodProxy.currentThread().getName());
                                sb.append(">[");
                                if (this.x == null) {
                                    str = "Client";
                                } else {
                                    str = "Unity";
                                }
                                sb.append(str);
                                sb.append("] Rev[SeqNo:");
                                sb.append(i);
                                sb.append("]: type = ");
                                sb.append(numValueOf);
                                sb.append(",alloc new buffer[");
                                sb.append(i2);
                                sb.append(']');
                                C19802412Tb.LIZLLL("VBridgeMessenger", StringBuilderCache.release(sb));
                                bArr = new byte[i2];
                            }
                            int i4 = 0;
                            while (true) {
                                int i5 = i2 - i4;
                                if (i5 <= 0 || !this.A) {
                                    break;
                                }
                                DataInputStream dataInputStream5 = this.z;
                                if (dataInputStream5 != null && (i3 = dataInputStream5.read(bArr, i4, i5)) > 0) {
                                    i4 += i3;
                                }
                            }
                            if (i4 == i2) {
                                this.v.invoke(numValueOf, new JSONObject(new String(bArr, 0, i2, Charsets.UTF_8)));
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("handleReadData Error,receivedBytes = ");
                                sb2.append(i4);
                                sb2.append(",length = ");
                                sb2.append(i2);
                                C19802412Tb.LIZIZ("VBridgeMessenger", StringBuilderCache.release(sb2));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("receivedBytes = ");
                                sb3.append(i4);
                                sb3.append(",length = ");
                                sb3.append(i2);
                                SCXMonitor.LIZ("handleReadData_Error", StringBuilderCache.release(sb3));
                            }
                        }
                    } else {
                        return;
                    }
                }
            } catch (MockCrashException e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.ms.VBridgeMessenger", "handleReadData", "com/bytedance/scx/utils/MockCrashException", ProfileManager.VERSION);
                throw e;
            } catch (EOFException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.scx.ms.VBridgeMessenger", "handleReadData", "java/io/EOFException", ProfileManager.VERSION);
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.scx.ms.VBridgeMessenger", "handleReadData", "java/io/IOException", ProfileManager.VERSION);
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.scx.ms.VBridgeMessenger", "handleReadData", "java/lang/Exception", ProfileManager.VERSION);
                C19802412Tb.LIZJ("VBridgeMessenger", "handleReadData", e4);
                SCXMonitor.LIZ("VBridgeMessenger_handleReadData", e4.getMessage());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12TX(String str, Function2<? super Integer, ? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.u = str;
        this.v = callback;
    }

    public final boolean LJIIIIZZ(int i, String str) throws IOException {
        if (str == null) {
            return true;
        }
        try {
            if (this.y == null) {
                return false;
            }
            System.currentTimeMillis();
            this.B++;
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            DataOutputStream dataOutputStream = this.y;
            if (dataOutputStream != null) {
                dataOutputStream.writeInt(i);
            }
            DataOutputStream dataOutputStream2 = this.y;
            if (dataOutputStream2 != null) {
                dataOutputStream2.writeInt(this.B);
            }
            DataOutputStream dataOutputStream3 = this.y;
            if (dataOutputStream3 != null) {
                dataOutputStream3.writeInt(bytes.length);
            }
            DataOutputStream dataOutputStream4 = this.y;
            if (dataOutputStream4 != null) {
                dataOutputStream4.write(bytes);
            }
            DataOutputStream dataOutputStream5 = this.y;
            if (dataOutputStream5 != null) {
                dataOutputStream5.flush();
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.ms.VBridgeMessenger", "senms", "java/lang/Exception", ProfileManager.VERSION);
            C19802412Tb.LIZJ("VBridgeMessenger", "sendMsg", e);
            SCXMonitor.LIZ("VBridgeMessenger_sendMsg", e.getMessage());
            return false;
        }
    }
}
