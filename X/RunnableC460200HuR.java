package X;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: X.0HuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC460200HuR implements Runnable {
    public static final String f = RunnableC460200HuR.class.getSimpleName();
    public CallbackRunnable _d_p;
    public final C2211741Bab a;
    public InterfaceC460190HuQ b;
    public boolean c = true;
    public final CastLogger d;
    public byte[] e;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        InputStream inputStream;
        int i;
        String str = f;
        try {
            Socket socket = this.a.LIZLLL;
            if (socket != null) {
                inputStream = socket.getInputStream();
            } else {
                inputStream = null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.e = new byte[98304];
            while (this.c) {
                try {
                    byte[] bArr = new byte[4];
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        this.d.d(str, "read input return -1");
                        InterfaceC460190HuQ interfaceC460190HuQ = this.b;
                        if (interfaceC460190HuQ != null) {
                            interfaceC460190HuQ.onError(30000204, "read input return -1");
                            return;
                        }
                        return;
                    }
                    if (i2 != 4) {
                        i = 0;
                    } else {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        i = byteBufferWrap.getInt();
                        byteArrayOutputStream.reset();
                    }
                    CastLogger castLogger = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" len is ");
                    sb.append(i);
                    sb.append(" bytesRead :");
                    sb.append(i2);
                    castLogger.d(str, StringBuilderCache.release(sb));
                    int i3 = 0;
                    while (i3 < i) {
                        byte[] bArr2 = this.e;
                        int i4 = inputStream.read(bArr2, 0, Math.min(bArr2.length, i - i3));
                        byteArrayOutputStream.write(this.e, 0, i4);
                        i3 += i4;
                    }
                    String str2 = new String(byteArrayOutputStream.toByteArray());
                    Arrays.fill(this.e, (byte) 0);
                    byteArrayOutputStream.reset();
                    CastLogger castLogger2 = this.d;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" msg is ");
                    sb2.append(str2);
                    castLogger2.d(str, StringBuilderCache.release(sb2));
                    InterfaceC460190HuQ interfaceC460190HuQ2 = this.b;
                    if (interfaceC460190HuQ2 != null) {
                        interfaceC460190HuQ2.onSuccess(str2);
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.cas.soc1.SocketReceiver", "ru", "java/io/IOException", ProfileManager.VERSION);
                    InterfaceC460190HuQ interfaceC460190HuQ3 = this.b;
                    if (interfaceC460190HuQ3 != null) {
                        interfaceC460190HuQ3.onError(30000202, e.getMessage());
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.cas.soc1.SocketReceiver", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC460190HuQ interfaceC460190HuQ4 = this.b;
                    if (interfaceC460190HuQ4 != null) {
                        interfaceC460190HuQ4.onError(30000203, e2.getMessage());
                        return;
                    }
                    return;
                }
            }
        } catch (SocketException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.cas.soc1.SocketReceiver", "ru", "java/net/SocketException", ProfileManager.VERSION);
            CastLogger castLogger3 = this.d;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" receive message SocketException ");
            sb3.append(e3.getMessage());
            castLogger3.d(str, StringBuilderCache.release(sb3));
            InterfaceC460190HuQ interfaceC460190HuQ5 = this.b;
            if (interfaceC460190HuQ5 != null) {
                interfaceC460190HuQ5.onError(30000200, e3.getMessage());
            }
        } catch (IOException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.cas.soc1.SocketReceiver", "ru", "java/io/IOException", ProfileManager.VERSION);
            CastLogger castLogger4 = this.d;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" receive message IOException ");
            sb4.append(e4.getMessage());
            castLogger4.d(str, StringBuilderCache.release(sb4));
            InterfaceC460190HuQ interfaceC460190HuQ6 = this.b;
            if (interfaceC460190HuQ6 != null) {
                interfaceC460190HuQ6.onError(30000201, e4.getMessage());
            }
        }
    }

    public RunnableC460200HuR(ContextManager.CastContext castContext, C2211741Bab c2211741Bab) {
        this.a = c2211741Bab;
        this.d = ContextManager.getLogger(castContext);
    }
}
