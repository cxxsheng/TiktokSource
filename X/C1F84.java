package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import androidx.collection.RenamedLruCache;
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

/* renamed from: X.1F84, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F84 {
    public final C1F85 LIZ;
    public final RenamedLruCache<C792990Uww, Bitmap> LIZIZ = new RenamedLruCache<>(60);
    public final LinkedBlockingQueue<C792990Uww> LIZJ = new LinkedBlockingQueue<>();
    public final ExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final TransmitHandler LJ;

    public final void LIZ() {
        if (!this.LIZLLL.isShutdown()) {
            this.LIZLLL.shutdownNow();
        }
        QmiHandler.removeMessages2(this.LJ, 0);
        C1F85 c1f85 = this.LIZ;
        if (c1f85 != null) {
            c1f85.onCleared();
        }
    }

    public C1F84(C683020Qjx c683020Qjx) {
        this.LIZ = c683020Qjx;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.1F81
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
                C1F82 c1f82;
                boolean z;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.what == 0) {
                    Object obj = it.obj;
                    if ((obj instanceof C1F82) && (c1f82 = (C1F82) obj) != null) {
                        C1F84 c1f84 = this.a;
                        C1F80 c1f80 = c1f82.LIZ;
                        C792990Uww c792990Uww = new C792990Uww(c1f80.LIZ, c1f80.LIZIZ, c1f80.LIZJ);
                        Bitmap bitmap = c1f82.LIZIZ;
                        c1f84.LIZJ.remove(c792990Uww);
                        if (bitmap != null) {
                            c1f84.LIZIZ.put(c792990Uww, c1f82.LIZIZ);
                        }
                        Function3<String, Long, Boolean, Unit> function3 = c1f82.LIZ.LIZLLL;
                        String str = c792990Uww.LIZ;
                        Long lValueOf = Long.valueOf(c792990Uww.LIZIZ);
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
        QmiHandler.setName2(transmitHandler, "AdvancedFramesProvider_<init>_handler");
        this.LJ = transmitHandler;
    }

    public final void LIZIZ(final String path, final long j, final int i, final int i2, final boolean z, final Function3 block) {
        boolean z2;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(block, "block");
        C792990Uww c792990Uww = new C792990Uww(path, j, "range");
        if (this.LIZJ.contains(c792990Uww)) {
            String str = c792990Uww.LIZ;
            Long lValueOf = Long.valueOf(c792990Uww.LIZIZ);
            if (this.LIZIZ.get(c792990Uww) != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            block.invoke(str, lValueOf, Boolean.valueOf(z2));
            return;
        }
        this.LIZJ.put(c792990Uww);
        this.LIZLLL.execute(new Runnable() { // from class: X.1F83
            public CallbackRunnable _d_p;
            public final /* synthetic */ String g = "range";

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapLIZ;
                if (!this.a.LIZLLL.isShutdown()) {
                    C1F85 c1f85 = this.a.LIZ;
                    if (c1f85 != null) {
                        String str2 = path;
                        bitmapLIZ = c1f85.LIZ(i, j, i2, str2, z);
                    } else {
                        bitmapLIZ = null;
                    }
                    Message.obtain(this.a.LJ, 0, new C1F82(new C1F80(path, j, this.g, block), bitmapLIZ)).sendToTarget();
                }
            }
        });
    }
}
