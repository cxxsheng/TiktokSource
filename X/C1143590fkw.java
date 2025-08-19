package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143590fkw extends AbstractC1143580fkv<LottieData> {
    public final ViewOnClickListenerC1143500fkn LIZLLL;
    public LottieAnimationView LJ;
    public C1143600fkx LJFF;
    public LottieData LJI;

    @Override // X.AbstractC1143580fkv
    public final void LIZLLL() {
        C779860Ubl.LIZ("gold_entrance", "LottieFrame onDestroy");
        LottieAnimationView lottieAnimationView = this.LJ;
        if (lottieAnimationView != null) {
            lottieAnimationView.removeAllAnimatorListeners();
        }
    }

    public C1143590fkw(ViewOnClickListenerC1143500fkn frameManager) {
        Intrinsics.checkNotNullParameter(frameManager, "frameManager");
        this.LIZLLL = frameManager;
    }

    public final void LJ(LottieData lottieData) {
        ViewGroup.LayoutParams layoutParams = LIZJ().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = (int) UIUtils.dip2Px(LIZIZ(), lottieData.LJI);
        layoutParams2.height = (int) UIUtils.dip2Px(LIZIZ(), lottieData.LJII);
        layoutParams2.gravity = 81;
        LottieAnimationView lottieAnimationView = this.LJ;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView2 = this.LJ;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setRepeatCount(lottieData.LJ);
        }
        C779860Ubl.LIZ("gold_entrance", "start play lottieAnimation");
        LottieAnimationView lottieAnimationView3 = this.LJ;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
    }

    @Override // X.AbstractC1143580fkv
    public final View LIZ(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.LJ = lottieAnimationView;
        return lottieAnimationView;
    }
}
