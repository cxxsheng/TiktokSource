package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F89, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F89 {
    public final C1F8C LIZ;
    public final C409510Fus<C470570IQq, Bitmap> LIZIZ = new C409510Fus<>(36);
    public final LinkedBlockingQueue<C470570IQq> LIZJ = new LinkedBlockingQueue<>();
    public final ExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final TransmitHandler LJ;

    public C1F89(C697820RIr c697820RIr) {
        this.LIZ = c697820RIr;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.1F88
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message it) {
                C1F8B c1f8b;
                boolean z;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.what == 0) {
                    Object obj = it.obj;
                    if ((obj instanceof C1F8B) && (c1f8b = (C1F8B) obj) != null) {
                        C1F89 c1f89 = this.a;
                        C1F87 c1f87 = c1f8b.LIZ;
                        C470570IQq c470570IQq = new C470570IQq(c1f87.LIZ, c1f87.LIZIZ, c1f87.LIZJ, c1f87.LIZLLL);
                        Bitmap bitmap = c1f8b.LIZIZ;
                        c1f89.LIZJ.remove(c470570IQq);
                        if (bitmap != null) {
                            c1f89.LIZIZ.LIZJ(c470570IQq, c1f8b.LIZIZ);
                        }
                        Function3<String, Long, Boolean, Unit> function3 = c1f8b.LIZ.LJ;
                        String str = c470570IQq.LIZ;
                        Long lValueOf = Long.valueOf(c470570IQq.LIZIZ);
                        if (bitmap != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        function3.invoke(str, lValueOf, Boolean.valueOf(z));
                    }
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "FramesProvider_<init>_handler");
        this.LJ = transmitHandler;
    }

    public static Bitmap LIZ(C1F89 c1f89, String path, long j) {
        c1f89.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        return c1f89.LIZIZ.LIZIZ(new C470570IQq(path, j, "range_section", true));
    }

    public static void LIZIZ(final C1F89 c1f89, final String path, final long j, final int i, final int i2, final Function3 block) {
        boolean z;
        final String str = "range_section";
        final boolean z2 = true;
        c1f89.getClass();
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(block, "block");
        C470570IQq c470570IQq = new C470570IQq(path, j, "range_section", true);
        if (c1f89.LIZJ.contains(c470570IQq)) {
            String str2 = c470570IQq.LIZ;
            Long lValueOf = Long.valueOf(c470570IQq.LIZIZ);
            if (c1f89.LIZIZ.LIZIZ(c470570IQq) != null) {
                z = true;
            } else {
                z = false;
            }
            block.invoke(str2, lValueOf, Boolean.valueOf(z));
            return;
        }
        c1f89.LIZJ.put(c470570IQq);
        c1f89.LIZLLL.execute(new Runnable() { // from class: X.1F8A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapLIZ;
                if (!this.a.LIZLLL.isShutdown()) {
                    C1F8C c1f8c = this.a.LIZ;
                    if (c1f8c != null) {
                        String str3 = path;
                        bitmapLIZ = c1f8c.LIZ(i, j, i2, str3, z2);
                    } else {
                        bitmapLIZ = null;
                    }
                    Message.obtain(this.a.LJ, 0, new C1F8B(new C1F87(path, j, str, z2, block), bitmapLIZ)).sendToTarget();
                }
            }
        });
    }
}
