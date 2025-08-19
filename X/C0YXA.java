package X;

import Y.ACListenerS58S0100000_21;
import Y.AUListenerS206S0100000_21;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YXA, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXA extends C0OBJ {
    public ECScrollViewController a;
    public C1182040gkx b;
    public FrameLayout c;
    public FrameLayout d;
    public ImageView e;
    public final long f;
    public ValueAnimator g;
    public boolean h;
    public final AUListenerS206S0100000_21 i;
    public final int j;
    public boolean k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        this.g = null;
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        this.h = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YXA(Fragment fragment) throws Resources.NotFoundException {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int dimensionPixelSize = appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0e);
        int dimensionPixelSize2 = appContextManager.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a0d);
        this.f = 300L;
        this.i = new AUListenerS206S0100000_21(this, 10);
        this.j = dimensionPixelSize + dimensionPixelSize2;
        this.k = true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ECScrollViewController eCScrollViewController;
        Integer resourceWithTheme;
        boolean z;
        C1182040gkx c1182040gkx = (C1182040gkx) getQContext().vmOfFragment(C1182040gkx.class);
        this.b = c1182040gkx;
        if (c1182040gkx != null) {
            ECSearchParam eCSearchParam = c1182040gkx.d;
            if (eCSearchParam != null && eCSearchParam.getShouldHideToolbarFunction() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.k = !z;
        }
        this.a = (ECScrollViewController) ViewModelProviders.of(getFragment()).get(ECScrollViewController.class);
        this.c = (FrameLayout) getQuery().find(R.id.axg).view();
        this.d = (FrameLayout) getQuery().find(R.id.bk5).view();
        this.e = (ImageView) getQuery().find(R.id.bk6).view();
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        Integer resourceWithTheme2 = null;
        if (iSearchBusinessServiceLIZIZ != null) {
            resourceWithTheme2 = iSearchBusinessServiceLIZIZ.getResourceWithTheme(getFragment().requireContext(), 1, R.drawable.__res_0x7f08548b);
        }
        if (resourceWithTheme2 != null) {
            Drawable drawable = ContextCompat.getDrawable(getFragment().requireContext(), resourceWithTheme2.intValue());
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                frameLayout.setBackground(drawable);
            }
        } else {
            FrameLayout frameLayout2 = this.d;
            if (frameLayout2 != null) {
                Context contextRequireContext = getFragment().requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                frameLayout2.setBackground(C1184560gp1.LIZJ(R.drawable.__res_0x7f08548b, 16, contextRequireContext));
            }
        }
        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ2 != null && (resourceWithTheme = iSearchBusinessServiceLIZIZ2.getResourceWithTheme(getFragment().requireContext(), 1, R.drawable.__res_0x7f085484)) != null) {
            Drawable drawable2 = ContextCompat.getDrawable(getFragment().requireContext(), resourceWithTheme.intValue());
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setBackground(drawable2);
            }
        } else {
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                Context contextRequireContext2 = getFragment().requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                imageView2.setBackground(C1184560gp1.LIZJ(R.drawable.__res_0x7f085484, 16, contextRequireContext2));
            }
        }
        if (this.k && (eCScrollViewController = this.a) != null) {
            eCScrollViewController.ng(new InterfaceC901630ZIo() { // from class: X.0YX8
                @Override // X.InterfaceC901630ZIo
                public final void Mq(float f) {
                    boolean z2;
                    String strBV;
                    String strLl1;
                    String strKl1;
                    ECSearchResultFragment eCSearchResultFragment;
                    View view = this.a.getFragment().getView();
                    if (view != null) {
                        final C0YXA c0yxa = this.a;
                        if (view.getHeight() != 0 && f > view.getHeight()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (c0yxa.h != z2) {
                            c0yxa.h = z2;
                            if (z2) {
                                ValueAnimator valueAnimator = c0yxa.g;
                                if (valueAnimator != null) {
                                    valueAnimator.end();
                                }
                                FrameLayout frameLayout3 = c0yxa.c;
                                if (frameLayout3 != null) {
                                    frameLayout3.setVisibility(0);
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.addUpdateListener(c0yxa.i);
                                valueAnimatorOfFloat.setDuration(c0yxa.f);
                                valueAnimatorOfFloat.start();
                                c0yxa.g = valueAnimatorOfFloat;
                                C0YX7 c0yx7 = new C0YX7("return_to_top_show");
                                C1182040gkx c1182040gkx2 = c0yxa.b;
                                String strZk1 = null;
                                if (c1182040gkx2 != null && (eCSearchResultFragment = c1182040gkx2.e) != null) {
                                    strBV = eCSearchResultFragment.BV();
                                } else {
                                    strBV = null;
                                }
                                c0yx7.LIZJ("ecommerce_subtab_name", strBV);
                                C1182040gkx c1182040gkx3 = c0yxa.b;
                                if (c1182040gkx3 != null) {
                                    strLl1 = c1182040gkx3.ll1();
                                } else {
                                    strLl1 = null;
                                }
                                c0yx7.LIZJ("search_keyword", strLl1);
                                C1182040gkx c1182040gkx4 = c0yxa.b;
                                if (c1182040gkx4 != null) {
                                    strKl1 = c1182040gkx4.kl1();
                                } else {
                                    strKl1 = null;
                                }
                                c0yx7.LIZJ("search_id", strKl1);
                                C1182040gkx c1182040gkx5 = c0yxa.b;
                                if (c1182040gkx5 != null) {
                                    strZk1 = c1182040gkx5.Zk1();
                                }
                                c0yx7.LIZJ("enter_from", strZk1);
                                c0yx7.LIZLLL();
                                return;
                            }
                            ValueAnimator valueAnimator2 = c0yxa.g;
                            if (valueAnimator2 != null) {
                                valueAnimator2.end();
                            }
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat2.addUpdateListener(c0yxa.i);
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0YX9
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    FrameLayout frameLayout4 = c0yxa.c;
                                    if (frameLayout4 != null) {
                                        frameLayout4.setVisibility(8);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    FrameLayout frameLayout4 = c0yxa.c;
                                    if (frameLayout4 != null) {
                                        frameLayout4.setVisibility(8);
                                    }
                                }
                            });
                            valueAnimatorOfFloat2.setDuration(c0yxa.f);
                            valueAnimatorOfFloat2.start();
                            c0yxa.g = valueAnimatorOfFloat2;
                        }
                    }
                }
            });
        }
        FrameLayout frameLayout3 = this.c;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS58S0100000_21(this, 71));
        }
    }
}
