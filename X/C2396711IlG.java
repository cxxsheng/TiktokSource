package X;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396711IlG extends AbstractC2396701IlF {
    public final View LJIJJLI;
    public float LJIL;

    @Override // X.AbstractC2396701IlF
    public final void LJII() {
        super.LJII();
        this.LJIL = 0.0f;
    }

    @Override // X.InterfaceC2396641Il9
    public final void LIZ() {
        this.LJI = false;
        this.LJFF = 0.0f;
        this.LJII = 0;
        this.LJIILJJIL = 2.14748365E9f;
    }

    @Override // X.AbstractC2396701IlF
    public final void LJIIJ() {
        View view = this.LJIILLIIL;
        if (view != null) {
            view.clearAnimation();
        }
        LJII();
    }

    public C2396711IlG(View mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LJIJJLI = mRootView;
    }

    @Override // X.InterfaceC2396641Il9
    public final void LIZJ(C21589719Um transYAnimParams) {
        String aid;
        Aweme aweme;
        float fLJI;
        C20848816bT c20848816bTLJIIIZ;
        Intrinsics.checkNotNullParameter(transYAnimParams, "transYAnimParams");
        boolean z = true;
        this.LIZIZ = true;
        if (transYAnimParams.LIZ <= transYAnimParams.LIZIZ) {
            z = false;
        }
        this.LJIIJJI = z;
        C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
        if (viewModel != null && (c20848816bTLJIIIZ = viewModel.LJIIIZ()) != null) {
            c20848816bTLJIIIZ.setValue(Boolean.valueOf(this.LJIIJJI));
        }
        if (this.LJIIJJI) {
            if (transYAnimParams.LIZLLL == PanelType.COMMENT) {
                fLJI = AbstractC2396701IlF.LJI();
            } else {
                fLJI = transYAnimParams.LIZ;
            }
            this.LJIIL = fLJI;
        }
        if (transYAnimParams.LIZJ > 0) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().getExperimentService().getClass();
            if (!C1058120dX5.LIZIZ() && transYAnimParams.LIZLLL == PanelType.COMMENT) {
                this.LJIIL = AbstractC2396701IlF.LJI() + transYAnimParams.LIZJ;
            }
        }
        VideoItemParams videoItemParams = this.LJIJ;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panelTransYStart: isUp = ");
        sb.append(this.LJIIJJI);
        sb.append(", panelTotalHeight = ");
        sb.append(this.LJIIL);
        sb.append(", panelType = ");
        sb.append(transYAnimParams.LIZLLL);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2396641Il9
    public final void LIZIZ(C21588719Uc videoScalingConfig) {
        FragmentActivity fragmentActivity;
        boolean z;
        TranslateAnimation translateAnimation;
        Intrinsics.checkNotNullParameter(videoScalingConfig, "videoScalingConfig");
        View view = videoScalingConfig.LJIJ.LIZ;
        if (view == null) {
            return;
        }
        Aweme aweme = videoScalingConfig.LJIIZILJ;
        if (aweme != null && aweme.isMeteor()) {
            return;
        }
        float f = videoScalingConfig.LIZ;
        if (f < 0.0f) {
            f = 0.0f;
        }
        Context context = view.getContext();
        String aid = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (videoScalingConfig.LIZJ == PanelType.COMMENT) {
            z = true;
        } else {
            z = false;
        }
        if (fragmentActivity != null && !Intrinsics.areEqual(((C1230400i0x) ViewModelProviders.of(fragmentActivity).get(C1230400i0x.class)).a.getValue(), Boolean.TRUE)) {
            if (aweme != null) {
                aweme.getAid();
            }
            LJ(f, z);
        }
        this.LJIILLIIL = view;
        if (this.LJIILJJIL == 2.14748365E9f) {
            this.LJIILJJIL = view.getY();
        }
        float f2 = this.LIZJ;
        if (f2 > f && !this.LJI && this.LJFF == 0.0f) {
            this.LIZJ = f;
            return;
        }
        if (f2 < f && this.LJI && this.LJFF == this.LJIL) {
            this.LIZJ = f;
            return;
        }
        this.LIZJ = f;
        if (this.LIZIZ) {
            if (!this.LJIIJ) {
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start videoAutoAnimation, isUp = ");
                sb.append(this.LJIIJJI);
                sb.append(", CastControlView, transYStart= ");
                sb.append(this.LIZIZ);
                sb.append(", doingAnim= ");
                sb.append(this.LJIIJ);
                C19MZ.LIZ(aid, StringBuilderCache.release(sb));
                final boolean z2 = this.LJIIJJI;
                final int i = videoScalingConfig.LJIJ.LIZJ;
                this.LJIIJ = true;
                if (this.LJII == 0) {
                    this.LJII = i;
                }
                double d = i;
                final double measuredHeight = ((this.LJIILJJIL + (d * 0.0d)) + ((1.0d * d) / 2)) - (((this.LJIJJLI.getMeasuredHeight() - this.LJIIL) + videoScalingConfig.LIZLLL) / 2);
                if (z2) {
                    translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.LJFF, -((float) measuredHeight));
                } else {
                    translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.LJFF, 0.0f);
                }
                AnimationSet animationSetLIZLLL = AbstractC2396701IlF.LIZLLL(z2, videoScalingConfig);
                animationSetLIZLLL.addAnimation(translateAnimation);
                animationSetLIZLLL.setAnimationListener(new Animation.AnimationListener() { // from class: X.1IlQ
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        if (z2) {
                            C2396711IlG c2396711IlG = this;
                            c2396711IlG.LJFF = -((float) measuredHeight);
                            c2396711IlG.LJII = i;
                            c2396711IlG.LJI = true;
                        } else {
                            C2396711IlG c2396711IlG2 = this;
                            c2396711IlG2.LJFF = 0.0f;
                            c2396711IlG2.LJII = i;
                            c2396711IlG2.LJI = false;
                        }
                        C2396711IlG c2396711IlG3 = this;
                        c2396711IlG3.LJIL = -((float) measuredHeight);
                        c2396711IlG3.LIZIZ = false;
                        c2396711IlG3.LJIIJ = false;
                    }
                });
                view.startAnimation(animationSetLIZLLL);
                return;
            }
            return;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C19MZ.LIZ(aid, "start videoManualAnimation, CastControlView");
        videoScalingConfig.LJIJ.getClass();
        int i2 = videoScalingConfig.LJIJ.LIZJ;
        if (this.LJII == 0) {
            this.LJII = i2;
        }
        double d2 = i2;
        double d3 = 1.0d * d2;
        float measuredHeight2 = this.LJIJJLI.getMeasuredHeight();
        float f3 = this.LJIIL;
        float f4 = (float) ((((measuredHeight2 - f3) + videoScalingConfig.LIZLLL) / d3) * d2);
        float f5 = f / f3;
        float f6 = i2;
        float f7 = (float) ((-(((this.LJIILJJIL + (d2 * 0.0d)) + (d3 / 2)) - (r12 / 2))) * f5);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, this.LJFF, f7);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(0L);
        animationSet.setFillAfter(true);
        animationSet.addAnimation(translateAnimation2);
        view.startAnimation(animationSet);
        this.LJFF = f7;
        this.LJII = (int) (f6 - ((f6 - f4) * f5));
    }
}
