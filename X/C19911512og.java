package X;

import android.content.Context;
import bolts.Task;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.praise.IPraiseKeva;
import com.ss.android.ugc.aweme.praise.PraiseKeva;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19911512og {
    public static final C19911512og LIZ = new C19911512og();
    public static final IPraiseKeva LIZIZ;

    static {
        IPraiseKeva iPraiseKevaLJIIL = PraiseKeva.LJIIL();
        LIZIZ = iPraiseKevaLJIIL;
        iPraiseKevaLJIIL.LJ(true);
    }

    public static void LIZ(final String msg, boolean z) {
        final String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZIZ.LJIIJ()) {
            if (z) {
                str = "active dialog ";
            } else {
                str = "like dialog ";
            }
            Task.call(new Callable() { // from class: X.05o2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(msg);
                    DmtToast.makePositiveToast(applicationContext, StringBuilderCache.release(sb)).show();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public static void LIZIZ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShow But:");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb), z);
    }
}
