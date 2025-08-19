package X;

import android.view.View;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.CommentFoldScreenVideoSizeFixOpt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelCloseSpeedExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelOpenSpeedExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.settings.SurfaceScalingOptSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396751IlK extends AbstractC2396691IlE {
    public final View u;
    public final View v;
    public float w;
    public int x;
    public boolean y;

    @Override // X.AbstractC2396691IlE, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C1IUO
    public final void LIZ() {
        this.g = false;
        this.f = 0.0f;
        this.h = 0;
        this.n = 2.14748365E9f;
        this.y = true;
    }

    @Override // X.AbstractC2396691IlE
    public final void LJI() {
        super.LJI();
        this.w = 0.0f;
        this.y = true;
    }

    @Override // X.AbstractC2396691IlE
    public final void LJIIIIZZ() {
        View view = this.p;
        if (view != null) {
            view.clearAnimation();
        }
        super.LJIIIIZZ();
    }

    @Override // X.AbstractC2396691IlE
    public final void onResume() throws NoSuchMethodException, SecurityException {
        View view;
        super.onResume();
        if (SurfaceScalingOptSettings.LIZ() && (view = this.p) != null && this.c != 0.0f && (view instanceof C0ZR5)) {
            C0ZR5 c0zr5 = (C0ZR5) view;
            if (c0zr5.getWidth() > ScreenUtils.getScreenWidth()) {
                c0zr5.LIZLLL();
            }
        }
    }

    public C2396751IlK(View mRootView, View view) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.u = mRootView;
        this.v = view;
        this.y = true;
    }

    @Override // X.C1IUO
    public final void LIZIZ(float f, float f2, int i) {
        if (CommentFoldScreenVideoSizeFixOpt.LIZ()) {
            this.n = 2.14748365E9f;
        }
        boolean z = true;
        this.b = true;
        if (f <= f2) {
            z = false;
        }
        this.k = z;
        if (z) {
            this.l = AbstractC2396691IlE.LJFF();
        }
        if (i > 0) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().getExperimentService().getClass();
            if (!C1058120dX5.LIZIZ()) {
                this.l = AbstractC2396691IlE.LJFF() + i;
            }
        }
    }

    public final AnimationSet LJIIIZ(boolean z, boolean z2, boolean z3) {
        long j;
        int iLIZ;
        AnimationSet animationSet = new AnimationSet(true);
        VideoScalingParams videoScalingParams = this.f5041t;
        if (videoScalingParams != null && videoScalingParams.LJIIJJI) {
            if (z2) {
                iLIZ = DetailPagePanelOpenSpeedExperiment.LIZ();
            } else {
                iLIZ = DetailPagePanelCloseSpeedExperiment.LIZ();
            }
            animationSet.setDuration(iLIZ - 30);
        } else if (!z) {
            animationSet.setDuration(300L);
        } else {
            if (!z3) {
                if (z2) {
                    j = 120;
                } else {
                    j = 160;
                }
            } else {
                j = 250;
            }
            animationSet.setDuration(j);
        }
        animationSet.setFillAfter(true);
        animationSet.setInterpolator(C1059150dYk.LIZ(z3));
        return animationSet;
    }

    public final ScaleAnimation LJIIJ(double d, double d2, boolean z, float f, int i, boolean z2) {
        int i2 = i;
        double d3 = ((d - d2) / 2) + d2;
        float f2 = i2;
        if (z) {
            float f3 = this.h / f2;
            float f4 = f / f2;
            return new ScaleAnimation(f3, f4, f3, f4, 1, 0.5f, 1, (float) d3);
        }
        if (z2) {
            if (this.x == 0) {
                this.x = this.d;
            }
            i2 = this.x;
        }
        float f5 = this.h / f2;
        float f6 = i2 / f2;
        return new ScaleAnimation(f5, f6, f5, f6, 1, 0.5f, 1, (float) d3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0626 A[PHI: r0
      0x0626: PHI (r0v35 double) = (r0v34 double), (r0v34 double), (r0v34 double), (r0v124 double) binds: [B:263:0x0427, B:265:0x042c, B:267:0x0434, B:269:0x0447] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0629  */
    @Override // X.C1IUO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(float r40, float r41, int r42, final int r43, int r44, int r45, double r46, double r48, int r50, int r51, final android.view.View r52, android.view.View r53, com.ss.android.ugc.aweme.feed.model.Aweme r54, boolean r55, boolean r56, boolean r57, float r58) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2396751IlK.LIZJ(float, float, int, int, int, int, double, double, int, int, android.view.View, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean, boolean, float):void");
    }
}
