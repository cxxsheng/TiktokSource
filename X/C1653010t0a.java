package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653010t0a {
    public static final C1653010t0a LIZ = new C1653010t0a();
    public static Handler LIZIZ;
    public static boolean LIZJ;

    public final synchronized void LIZJ() {
        if (!LIZJ) {
            LIZJ = true;
            LIZIZ = LegoExecutor.INSTANCE.getLegoHandler();
        }
    }

    public final void LIZ(RunnableC780560Uct runnableC780560Uct) {
        if (!LIZJ) {
            LIZJ();
        }
        Handler handler = LIZIZ;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWorkHandler");
            handler = null;
        }
        handler.post(runnableC780560Uct);
    }

    public final void LIZIZ(RunnableC780560Uct runnableC780560Uct) {
        if (!LIZJ) {
            LIZJ();
        }
        Handler handler = LIZIZ;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWorkHandler");
            handler = null;
        }
        handler.postDelayed(runnableC780560Uct, 0L);
    }
}
