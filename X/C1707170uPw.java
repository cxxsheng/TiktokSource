package X;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707170uPw extends ExViewStub {
    public boolean a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1aa9;
    }

    public final void LJI() {
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) getParentView();
        if (dmLikeExprViewWrapper != null && dmLikeExprViewWrapper.c) {
            dmLikeExprViewWrapper.setVisibility(8);
            AbstractC1707180uPx abstractC1707180uPx = dmLikeExprViewWrapper.a;
            if (abstractC1707180uPx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                abstractC1707180uPx = null;
            }
            abstractC1707180uPx.LIZIZ();
        }
    }

    public C1707170uPw(ViewStub viewStub) {
        super(viewStub);
    }

    public final void LIZLLL(CharSequence s) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(s, "s");
        View realView = getRealView();
        if (realView == null) {
            return;
        }
        Object systemService = realView.getContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled()) {
            if (Build.VERSION.SDK_INT >= 28) {
                realView.setAccessibilityLiveRegion(1);
                realView.setContentDescription(s);
            } else {
                realView.announceForAccessibility(s);
            }
        }
    }

    public final void LJ(int i) {
        ViewGroup.LayoutParams layoutParams;
        View parentView = getParentView();
        LinearLayout.LayoutParams layoutParams2 = null;
        if (parentView != null) {
            layoutParams = parentView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.gravity = i;
        }
        View parentView2 = getParentView();
        if (parentView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(parentView2, layoutParams2);
        }
    }

    public final void LJFF(C0UVH data) {
        Intrinsics.checkNotNullParameter(data, "data");
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) getParentView();
        if (dmLikeExprViewWrapper != null) {
            boolean z = this.a;
            if (dmLikeExprViewWrapper.c) {
                dmLikeExprViewWrapper.setVisibility(0);
                AbstractC1707180uPx abstractC1707180uPx = dmLikeExprViewWrapper.a;
                if (abstractC1707180uPx == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    abstractC1707180uPx = null;
                }
                abstractC1707180uPx.LJ(data, z);
            }
        }
    }

    public final void LIZJ(int i, AbstractC1707180uPx likeContentView) {
        Intrinsics.checkNotNullParameter(likeContentView, "likeContentView");
        setVisibility(0);
        DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) getParentView();
        if (dmLikeExprViewWrapper != null) {
            if (dmLikeExprViewWrapper.c) {
                dmLikeExprViewWrapper.a = likeContentView;
                likeContentView.LIZJ(dmLikeExprViewWrapper);
            } else {
                dmLikeExprViewWrapper.c = true;
                LinearLayout.inflate(dmLikeExprViewWrapper.getContext(), i, dmLikeExprViewWrapper);
                dmLikeExprViewWrapper.a = likeContentView;
                likeContentView.LIZJ(dmLikeExprViewWrapper);
            }
        }
        IMViewExtKt.setBottomMargin(getParentView(), 0);
    }
}
