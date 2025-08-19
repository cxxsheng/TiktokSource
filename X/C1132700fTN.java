package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;
import com.ss.android.ugc.pendant_base.presenter.PendantController;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132700fTN extends AbstractC1132080fSN implements InterfaceC1133260fUH {
    public final ViewOnClickListenerC1129930fOu a;
    public C1132710fTO b;
    public C1132720fTP c;
    public View d;
    public View e;
    public Animator f;
    public Animator g;
    public Animator h;
    public View i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f2951m;
    public View n;
    public View o;
    public int p;
    public boolean q;

    @Override // X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final C1132720fTP LJJLIIJ() {
        C1132720fTP c1132720fTP = this.c;
        if (c1132720fTP != null) {
            return c1132720fTP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doubleBonusViewHolder");
        return null;
    }

    public final View LJJLJ() {
        View view = this.e;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutRedPacket");
        return null;
    }

    public final View LLLFF() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
        return null;
    }

    public final C1132710fTO LLLIIL() {
        C1132710fTO c1132710fTO = this.b;
        if (c1132710fTO != null) {
            return c1132710fTO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("openRedpacketHolder");
        return null;
    }

    public final void LJJJZ() {
        Animator animator = this.f;
        Animator animator2 = this.h;
        this.f = null;
        this.h = null;
        if (animator != null) {
            animator.cancel();
        }
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        if (this.e != null) {
            LJJJZ();
            UIUtils.setViewVisibility(LJJLJ(), 8);
            LLLIIL().LIZJ();
            LJJLIIJ().LIZJ();
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        C1132710fTO c1132710fTOLLLIIL = LLLIIL();
        c1132710fTOLLLIIL.LIZJ.LJII();
        c1132710fTOLLLIIL.LIZLLL.LJII();
        c1132710fTOLLLIIL.LJ.LJII();
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        if (this.e != null) {
            LJJJZ();
            UIUtils.setViewVisibility(LJJLJ(), 0);
            LJJLJ().setAlpha(1.0f);
            if (this.q) {
                PendantController pendantController = PendantController.a;
                if (!(!FloatViewActiveStatusManager.a.LJJIJL()) && !LLLIIL().LJI()) {
                    UIUtils.setViewVisibility(LLLFF(), 0);
                    return;
                }
            }
            UIUtils.setViewVisibility(LLLFF(), 8);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void LIZLLL(boolean z) {
        if (z) {
            show();
        } else {
            hide();
        }
    }

    public C1132700fTN(ViewOnClickListenerC1129930fOu pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        PendantBusinessType.RED_PACKET_DEFAULT.getPriority();
        this.a = pendantView;
        this.p = 8388611;
        this.q = true;
    }

    @Override // X.InterfaceC1133260fUH
    public final void LLLLLZ(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pyl);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C1141290fhE.LIZ("pendant_template", (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str, null);
        }
    }

    @Override // X.InterfaceC1133260fUH
    public final void LJJIIJZLJL(Function1<? super View, AnimatorSet> animCreator) {
        Intrinsics.checkNotNullParameter(animCreator, "animCreator");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k23);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            Animator animator = this.g;
            if (animator != null && animator.isRunning()) {
                return;
            }
            AnimatorSet animatorSetInvoke = animCreator.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            animatorSetInvoke.start();
            this.g = animatorSetInvoke;
        }
    }

    @Override // X.InterfaceC1133260fUH
    public final void LJLJL(Function1<? super View, ? extends Animator> animCreator) {
        Intrinsics.checkNotNullParameter(animCreator, "animCreator");
        if (this.e != null && LJJLJ().getVisibility() != 0) {
            LJJJZ();
            Animator animatorInvoke = animCreator.invoke(LJJLJ());
            this.f = animatorInvoke;
            if (animatorInvoke != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorInvoke, new AnimatorListenerAdapter() { // from class: X.0fTT
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1132700fTN c1132700fTN = this.a;
                        c1132700fTN.f = null;
                        c1132700fTN.show();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!this.a.LLLIIL().LJI()) {
                            C1132700fTN c1132700fTN = this.a;
                            if (c1132700fTN.d != null) {
                                c1132700fTN.LLLFF().setVisibility(0);
                            }
                        }
                    }
                });
                animatorInvoke.start();
            }
        }
    }

    @Override // X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        if (this.q) {
            if (!LLLIIL().LJI()) {
                UIUtils.setViewVisibility(LLLFF(), 0);
                return;
            }
            return;
        }
        UIUtils.setViewVisibility(LLLFF(), 8);
    }

    @Override // X.InterfaceC1133260fUH
    public final void LIZIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        FrameLayout.LayoutParams layoutParams5;
        FrameLayout.LayoutParams layoutParams6;
        FrameLayout.LayoutParams layoutParams7;
        FrameLayout.LayoutParams layoutParams8;
        FrameLayout.LayoutParams layoutParams9;
        if (i != this.p) {
            this.p = i;
            View view = this.n;
            ViewGroup.LayoutParams layoutParams10 = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams9 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams9.gravity = i;
                View view2 = this.n;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams9);
                }
            }
            View view3 = this.o;
            if (view3 != null) {
                layoutParams2 = view3.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams8 = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams8.gravity = i;
                View view4 = this.o;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams8);
                }
            }
            View view5 = this.k;
            if (view5 != null) {
                layoutParams3 = view5.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams7 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams7.gravity = i;
                View view6 = this.k;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams7);
                }
            }
            View view7 = this.l;
            if (view7 != null) {
                layoutParams4 = view7.getLayoutParams();
            } else {
                layoutParams4 = null;
            }
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams6 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams6.gravity = i;
                View view8 = this.l;
                if (view8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams6);
                }
            }
            View view9 = this.f2951m;
            if (view9 != null) {
                layoutParams10 = view9.getLayoutParams();
            }
            if ((layoutParams10 instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams10) != null) {
                layoutParams5.gravity = i;
                View view10 = this.f2951m;
                if (view10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view10, layoutParams5);
                }
            }
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        ((C1126410fJE) bContext).LIZIZ(InterfaceC1133260fUH.class, this);
        View viewA = this.a.a(R.id.oft);
        Intrinsics.checkNotNullParameter(viewA, "<set-?>");
        this.e = viewA;
        Intrinsics.checkNotNullParameter(this.a.a(R.id.skw), "<set-?>");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n_n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewA2 = this.a.a(R.id.sli);
        View viewLLLFF = LLLFF();
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu = this.a;
        this.b = new C1132710fTO(viewA2, viewLLLFF, viewOnClickListenerC1129930fOu, (SimpleRoundProgress) viewOnClickListenerC1129930fOu.a(R.id.progress));
        this.c = new C1132720fTP(this.a.a(R.id.gbe), this.a, this);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k23);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.progress);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2g);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2e);
        this.f2951m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k1_);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i30);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i3z);
        ABManager.getInstance().getIntValue(true, "lite_widget_hide_number", 31744, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01c2  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0fTS] */
    @Override // X.InterfaceC1128660fMr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIFFJFJJ(final X.C1129790fOg r11, final android.animation.Animator.AnimatorListener r12) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132700fTN.LLIFFJFJJ(X.0fOg, android.animation.Animator$AnimatorListener):void");
    }
}
