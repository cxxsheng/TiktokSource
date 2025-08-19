package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656050t5U {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final PinchDetailFeedParam pinchDetailFeedParam, final View view, final Runnable callback) {
        final View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null && pinchDetailFeedParam != null && pinchDetailFeedParam.i > 0 && pinchDetailFeedParam.h > 0) {
            if (view.getWidth() > 0) {
                LIZ(pinchDetailFeedParam, view, view2, callback);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0t5T
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        C1656050t5U.LIZ(pinchDetailFeedParam, view, view2, callback);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                    }
                });
            }
        }
    }

    public static void LIZ(PinchDetailFeedParam pinchDetailFeedParam, View view, View view2, Runnable runnable) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, new int[2]);
        float f = pinchDetailFeedParam.f - r1[0];
        float f2 = pinchDetailFeedParam.g - r1[1];
        if (ChapterSeekBarOptExperiment.LIZ()) {
            f = pinchDetailFeedParam.f;
            f2 = pinchDetailFeedParam.g;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = pinchDetailFeedParam.h;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = pinchDetailFeedParam.i;
        }
        view.setX(f);
        view.setY(f2);
        runnable.run();
    }
}
