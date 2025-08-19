package X;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.0HuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC460210HuS implements Runnable {
    public static final String f = RunnableC460210HuS.class.getSimpleName();
    public CallbackRunnable _d_p;
    public final Socket a;
    public final String b;
    public final CastLogger c;
    public InterfaceC460220HuT d;
    public final boolean e;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String str = f;
        try {
            Socket socket = this.a;
            if (socket == null) {
                this.c.d(str, " send message failed , mSocket is null ");
                InterfaceC460220HuT interfaceC460220HuT = this.d;
                if (interfaceC460220HuT != null) {
                    interfaceC460220HuT.LIZ(30000100, "socket is null", this.e);
                    return;
                }
                return;
            }
            OutputStream outputStream = socket.getOutputStream();
            byte[] bytes = this.b.getBytes();
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN).putInt(length);
            byteBufferAllocate.put(bytes);
            try {
                outputStream.write(byteBufferAllocate.array());
                outputStream.flush();
                this.c.d(str, " send message success ,msg is : " + this.b + " length is " + length);
                InterfaceC460220HuT interfaceC460220HuT2 = this.d;
                if (interfaceC460220HuT2 != null) {
                    interfaceC460220HuT2.onSuccess();
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.soc1.SocketSender", "ru", "java/io/IOException", ProfileManager.VERSION);
                this.c.d(str, " send message failed ,msg is : " + this.b + "exception " + e.getMessage());
                InterfaceC460220HuT interfaceC460220HuT3 = this.d;
                if (interfaceC460220HuT3 != null) {
                    interfaceC460220HuT3.LIZ(30000103, "send message exception", this.e);
                }
            }
        } catch (SocketException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.cas.soc1.SocketSender", "ru", "java/net/SocketException", ProfileManager.VERSION);
            this.c.d(str, " send message failed ,msg is : " + this.b + "exception " + e2.getMessage());
            InterfaceC460220HuT interfaceC460220HuT4 = this.d;
            if (interfaceC460220HuT4 != null) {
                interfaceC460220HuT4.LIZ(30000101, "send message exception", this.e);
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.cas.soc1.SocketSender", "ru", "java/io/IOException", ProfileManager.VERSION);
            this.c.d(str, " send message failed ,msg is : " + this.b + "exception " + e3.getMessage());
            InterfaceC460220HuT interfaceC460220HuT5 = this.d;
            if (interfaceC460220HuT5 != null) {
                interfaceC460220HuT5.LIZ(30000102, "send message exception", this.e);
            }
        }
    }

    public RunnableC460210HuS(ContextManager.CastContext castContext, Socket socket, String str, boolean z) {
        this.a = socket;
        this.b = str;
        this.e = z;
        this.c = ContextManager.getLogger(castContext);
    }
}
