package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621370OIq {
    public static FrameLayout LIZ(View view) {
        if (view == null) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gzh);
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            C1185050gpo.LJIIJ = false;
            return frameLayout;
        }
        FrameLayout frameLayout2 = new FrameLayout(view.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new FrameLayout.LayoutParams(-1, -2, 80));
        frameLayout2.setId(R.id.gzh);
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.ss.android.ugc.aweme.search.common.layers.floating.SearchFloatBottomCart$Companion.findCartContainerView()");
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((ViewGroup) parent).addView(frameLayout2);
        return frameLayout2;
    }

    public static FrameLayout LIZIZ(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof CoordinatorLayout) {
            if (!(view.getParent() instanceof FrameLayout)) {
                return null;
            }
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.gzh);
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                C1185050gpo.LJIIJ = false;
                return frameLayout;
            }
            FrameLayout frameLayout2 = new FrameLayout(view.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new FrameLayout.LayoutParams(-1, -2, 80));
            frameLayout2.setId(R.id.gzh);
            SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.ss.android.ugc.aweme.search.common.layers.floating.SearchFloatBottomCart$Companion.findCartContainerView()");
            ViewParent parent2 = view.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((ViewGroup) parent2).addView(frameLayout2);
            return frameLayout2;
        }
        if (!(view.getParent() instanceof View)) {
            return null;
        }
        Object parent3 = view.getParent();
        Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.View");
        return LIZIZ((View) parent3);
    }
}
