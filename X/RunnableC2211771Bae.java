package X;

import O.O;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.utils.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.command.bean.api.EncryptCmd;
import com.ss.cast.command.bean.impl.request.HeartBeatRequest;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

/* renamed from: X.1Bae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2211771Bae implements Runnable {
    public static final String f = RunnableC2211771Bae.class.getSimpleName();
    public CallbackRunnable _d_p;
    public final Socket a;
    public final CastLogger b;
    public InterfaceC460220HuT c;
    public final boolean d;
    public InterfaceC2211701BaX e;

    @Override // java.lang.Runnable
    public final void run() {
        String str = f;
        try {
            String jsonIgnoreException = "";
            InterfaceC2211701BaX interfaceC2211701BaX = this.e;
            if (interfaceC2211701BaX != null) {
                C2211651BaS c2211651BaS = ((C2211681BaV) interfaceC2211701BaX).LIZ;
                HeartBeatRequest heartBeatRequest = new HeartBeatRequest(UUID.randomUUID().toString());
                if (C2211531BaG.LIZIZ(c2211651BaS.LJIIIZ)) {
                    jsonIgnoreException = GsonUtils.toJsonIgnoreException(new EncryptCmd(heartBeatRequest));
                } else {
                    jsonIgnoreException = GsonUtils.toJsonIgnoreException(heartBeatRequest);
                }
            }
            if (TextUtils.isEmpty(jsonIgnoreException)) {
                return;
            }
            Socket socket = this.a;
            if (socket == null) {
                this.b.d(str, " send message failed , mSocket is null ");
                InterfaceC460220HuT interfaceC460220HuT = this.c;
                if (interfaceC460220HuT != null) {
                    interfaceC460220HuT.LIZ(1, "socket is null", this.d);
                    return;
                }
                return;
            }
            OutputStream outputStream = socket.getOutputStream();
            byte[] bytes = jsonIgnoreException.getBytes();
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN).putInt(length);
            byteBufferAllocate.put(bytes);
            outputStream.write(byteBufferAllocate.array());
            outputStream.flush();
            this.b.d(str, " send message success ");
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.soc1.SocketHeartTask", "ru", "java/io/IOException", ProfileManager.VERSION);
            this.b.d(str, O.C(" send message failed  exception ", e.getMessage()));
            InterfaceC460220HuT interfaceC460220HuT2 = this.c;
            if (interfaceC460220HuT2 != null) {
                interfaceC460220HuT2.LIZ(2, "send message exception", this.d);
            }
        }
    }

    public RunnableC2211771Bae(ContextManager.CastContext castContext, Socket socket, boolean z) {
        this.a = socket;
        this.d = z;
        this.b = ContextManager.getLogger(castContext);
    }
}
