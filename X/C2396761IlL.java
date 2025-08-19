package X;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingHelper;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1IlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2396761IlL extends AbstractC2396691IlE {
    public final View u;
    public float v;

    @Override // X.AbstractC2396691IlE, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC2396691IlE
    public final void LJI() {
        super.LJI();
        this.v = 0.0f;
    }

    @Override // X.C1IUO
    public final void LIZ() {
        this.g = false;
        this.f = 0.0f;
        this.h = 0;
        this.n = 2.14748365E9f;
    }

    @Override // X.AbstractC2396691IlE
    public final void LJIIIIZZ() {
        View view = this.p;
        if (view != null) {
            view.clearAnimation();
        }
        super.LJIIIIZZ();
    }

    public C2396761IlL(View mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.u = mRootView;
    }

    @Override // X.C1IUO
    public final void LIZIZ(float f, float f2, int i) {
        C20848816bT c20848816bTLJIIIZ;
        C20848816bT c20848816bTLJIIIZ2;
        boolean z = true;
        this.b = true;
        if (f <= f2) {
            z = false;
        }
        this.k = z;
        if (z) {
            C094F viewModel = ICastService.LIZ.getInstance().getViewModel();
            if (viewModel != null && (c20848816bTLJIIIZ2 = viewModel.LJIIIZ()) != null) {
                c20848816bTLJIIIZ2.setValue(Boolean.TRUE);
            }
        } else {
            C094F viewModel2 = ICastService.LIZ.getInstance().getViewModel();
            if (viewModel2 != null && (c20848816bTLJIIIZ = viewModel2.LJIIIZ()) != null) {
                c20848816bTLJIIIZ.setValue(Boolean.FALSE);
            }
        }
        if (this.k) {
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

    @Override // X.C1IUO
    public final void LIZJ(float f, float f2, int i, final int i2, int i3, int i4, double d, double d2, int i5, int i6, View view, View view2, Aweme aweme, boolean z, boolean z2, boolean z3, float f3) {
        String str;
        String aid;
        float f4;
        String str2;
        String aid2;
        float f5;
        TranslateAnimation translateAnimation;
        FragmentActivity fragmentActivity;
        float f6 = f;
        if (view == null) {
            return;
        }
        if (aweme != null && aweme.isMeteor()) {
            return;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !Intrinsics.areEqual(((C1230400i0x) ViewModelProviders.of(fragmentActivity).get(C1230400i0x.class)).a.getValue(), Boolean.TRUE)) {
            if (aweme != null) {
                aweme.getAid();
            }
            LIZLLL(f6);
        }
        this.p = view;
        if (this.n == 2.14748365E9f) {
            this.n = view.getY();
        }
        float f7 = this.c;
        if (f7 > f6 && !this.g && this.f == 0.0f) {
            this.c = f6;
            return;
        }
        if (f7 < f6 && this.g && this.f == this.v) {
            this.c = f6;
            return;
        }
        this.c = f6;
        if (this.b) {
            if (!this.j) {
                if (this.k) {
                    str2 = "AutoAnimUp";
                } else {
                    str2 = "AutoAnimDown";
                }
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SurfaceView, transYStart: ");
                sb.append(this.b);
                sb.append(", doingAnim: ");
                sb.append(this.j);
                C391501Xi.LIZ(str2, aid2, StringBuilderCache.release(sb));
                final boolean z4 = this.k;
                this.j = true;
                if (this.h == 0) {
                    this.h = i2;
                }
                double d3 = i2;
                float measuredHeight = (this.u.getMeasuredHeight() - this.l) + i6;
                final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
                double d4 = ((this.n + (d3 * 0.0d)) + ((1.0d * d3) / 2)) - (measuredHeight / 2);
                doubleRef.element = d4;
                if (z4) {
                    f5 = 0.0f;
                    translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.f, -((float) d4));
                } else {
                    f5 = 0.0f;
                    translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.f, 0.0f);
                }
                AnimationSet animationSet = new AnimationSet(true);
                animationSet.setDuration(250L);
                animationSet.setFillAfter(true);
                animationSet.setInterpolator(PathInterpolatorCompat.create(0.42f, f5, 0.58f, 1.0f));
                animationSet.addAnimation(translateAnimation);
                animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1IlP
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        if (z4) {
                            C2396761IlL c2396761IlL = this;
                            c2396761IlL.f = -((float) doubleRef.element);
                            c2396761IlL.h = i2;
                            c2396761IlL.g = true;
                        } else {
                            C2396761IlL c2396761IlL2 = this;
                            c2396761IlL2.f = 0.0f;
                            c2396761IlL2.h = i2;
                            c2396761IlL2.g = false;
                        }
                        C2396761IlL c2396761IlL3 = this;
                        c2396761IlL3.v = -((float) doubleRef.element);
                        c2396761IlL3.b = false;
                        c2396761IlL3.j = false;
                    }
                });
                view.startAnimation(animationSet);
                return;
            }
            return;
        }
        if (this.k) {
            str = "ManualAnimUp";
        } else {
            str = "ManualAnimDown";
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SurfaceView, transYStart: ");
        sb2.append(this.b);
        C391501Xi.LIZ(str, aid, StringBuilderCache.release(sb2));
        if (this.h == 0) {
            this.h = i2;
        }
        double d5 = i2;
        double d6 = 1.0d * d5;
        float measuredHeight2 = this.u.getMeasuredHeight();
        float f8 = this.l;
        float f9 = (measuredHeight2 - f8) + i6;
        float f10 = f6 / f8;
        float f11 = i2;
        float f12 = f11 - ((float) ((f9 / d6) * d5));
        float f13 = (float) ((-(((this.n + (d5 * 0.0d)) + (d6 / 2)) - (f9 / 2))) * f10);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, this.f, f13);
        if (!z && z2) {
            Lazy lazy = VideoScalingHelper.LIZ;
            int i7 = (int) f9;
            float f14 = i;
            float f15 = (1.0f * f14) / f11;
            if (f15 > 0.0f && f15 <= 0.75f) {
                f4 = (f14 - (f14 - (i7 * 0.75f))) / f15;
            } else {
                f4 = i7;
            }
            f12 = f11 - f4;
        }
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setDuration(0L);
        animationSet2.setFillAfter(true);
        animationSet2.addAnimation(translateAnimation2);
        view.startAnimation(animationSet2);
        this.f = f13;
        this.h = (int) (f11 - (f12 * f10));
    }
}
