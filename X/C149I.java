package X;

import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.loading.ECLoadMoreView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.KolBottomPanelStyle;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.widget.KolCustomRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.149I, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C149I {
    public final FrameLayout LIZ;
    public final C149U LIZIZ;
    public TextView LIZJ;
    public LinearLayout LIZLLL;
    public KolCustomRecyclerView LJ;
    public C202600149b LJFF;
    public ViewGroup LJI;
    public ViewGroup LJII;
    public ViewGroup LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ViewStub LJIIJ;
    public ECLoadMoreView LJIIJJI;
    public SimpleDraweeView LJIIL;
    public SimpleDraweeView LJIILIIL;
    public SimpleDraweeView LJIILJJIL;
    public DmtTextView LJIILL;
    public boolean LJIILLIIL;

    public final void LJ(boolean z) {
        String str;
        if (this.LJIILLIIL == z) {
            return;
        }
        this.LJIILLIIL = z;
        if (z) {
            LIZIZ(false);
        } else {
            LIZIZ(true);
            ViewGroup viewGroup = this.LJIIIIZZ;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.LIZIZ.LIZ(z);
        }
        Context context = this.LIZ.getContext();
        if (z) {
            str = "fold";
        } else {
            str = "unfold";
        }
        if (context != null) {
            C149S c149s = new C149S();
            c149s.LJ = str;
            C1067640dmR.LIZIZ(c149s, context, null);
        }
    }

    public final void LIZ(int i) {
        C202603149e c202603149e;
        C202600149b c202600149b = this.LJFF;
        if (c202600149b != null) {
            Iterator<InterfaceC202605149g> it = c202600149b.c.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                InterfaceC202605149g next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC202605149g interfaceC202605149g = next;
                if ((interfaceC202605149g instanceof C202603149e) && (c202603149e = (C202603149e) interfaceC202605149g) != null) {
                    if (i2 == i) {
                        c202603149e.LJIIJJI = true;
                        c202600149b.notifyItemChanged(i2);
                    } else if (c202603149e.LJIIJJI) {
                        c202603149e.LJIIJJI = false;
                        c202600149b.notifyItemChanged(i2);
                    }
                }
                i2 = i3;
            }
        }
        KolCustomRecyclerView kolCustomRecyclerView = this.LJ;
        if (kolCustomRecyclerView != null) {
            kolCustomRecyclerView.smoothScrollToPosition(i);
        }
    }

    public final void LIZIZ(final boolean z) {
        if (!z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 0));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.149K
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z2) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJII;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    ViewGroup viewGroup2 = this.a.LJIIIIZZ;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    this.a.LIZIZ.LIZ(!z);
                }
            });
            valueAnimatorOfFloat.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS209S0100000_24(this, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0cuN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z2) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup viewGroup = this.a.LJII;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = this.a.LJI;
                if (viewGroup2 != null) {
                    viewGroup2.setTranslationY(C047S.LIZ(300));
                }
            }
        });
        valueAnimatorOfFloat2.start();
    }

    public final void LIZJ(boolean z) throws Resources.NotFoundException {
        Context context;
        View viewInflate;
        ECLoadMoreView eCLoadMoreView;
        if (!z) {
            if (this.LJIIJJI != null && (eCLoadMoreView = this.LJIIJJI) != null) {
                eCLoadMoreView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.LJIIJJI == null) {
            ViewStub viewStub = this.LJIIJ;
            if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                this.LJIIJJI = (ECLoadMoreView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.oj__res_0x7f0a6165);
            } else {
                return;
            }
        }
        ECLoadMoreView eCLoadMoreView2 = this.LJIIJJI;
        if (eCLoadMoreView2 != null && (context = eCLoadMoreView2.getContext()) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060845);
            ECLoadMoreView eCLoadMoreView3 = this.LJIIJJI;
            if (eCLoadMoreView3 != null) {
                eCLoadMoreView3.setLoadMoreTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            ECLoadMoreView eCLoadMoreView4 = this.LJIIJJI;
            if (eCLoadMoreView4 != null) {
                eCLoadMoreView4.setVisibility(0);
            }
        }
    }

    public final void LIZLLL(KolBottomPanelStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i = C149Q.LIZ[style.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.LIZ.setVisibility(0);
                        LIZJ(true);
                        ViewGroup viewGroup = this.LJII;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = this.LJIIIIZZ;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LIZ.setVisibility(8);
                LIZJ(false);
                return;
            }
            this.LIZ.setVisibility(0);
            ViewGroup viewGroup3 = this.LJII;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = this.LJIIIIZZ;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            LIZJ(false);
            this.LJIILLIIL = false;
        }
    }

    public C149I(FrameLayout parent, C149H actionListener) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.LIZ = parent;
        this.LIZIZ = actionListener;
    }
}
