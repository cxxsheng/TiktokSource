package X;

import Y.ACallableS392S0100000_4;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864230yVG {
    public static final C1864230yVG LIZ = new C1864230yVG();
    public static final List<AbstractC1864240yVH> LIZIZ = DefaultMessageTabFlavorService.LJIJI().LJIIL();
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZLLL && !C1149760fut.LIZ) {
            synchronized (this) {
                if (!LIZLLL && !C1149760fut.LIZ) {
                    LIZLLL = true;
                    for (AbstractC1864240yVH abstractC1864240yVH : LIZIZ) {
                        if (!C1149760fut.LIZ) {
                            abstractC1864240yVH.LJFF(false);
                            abstractC1864240yVH.LIZ(context);
                            abstractC1864240yVH.LIZJ(context, abstractC1864240yVH.LIZIZ);
                            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                                abstractC1864240yVH.LIZ.run();
                                abstractC1864240yVH.LIZIZ.run();
                            } else {
                                Task.callInBackground(new ACallableS392S0100000_4(new ALambdaS867S0100000_36(abstractC1864240yVH, 627), 33));
                            }
                        }
                    }
                    return;
                }
                IMLog.i("duplicate preload ignore2");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duplicate preload ignore1 hasPreloadTask=");
        sb.append(LIZLLL);
        sb.append(" isFirstFrameFinish=");
        sb.append(C1149760fut.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public static void LIZ(Fragment fragment, C1865970yY4 c1865970yY4) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RipsDslKt.scopedData(fragment, c1865970yY4, new ALambdaS920S0100000_36(fragment, 299));
        View view = fragment.getView();
        Intrinsics.checkNotNull(view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        if (!C1865870yXu.LIZJ) {
            C1865870yXu.LIZJ = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserverOnPreDrawListenerC1020230cXy(viewTreeObserver));
        }
    }
}
