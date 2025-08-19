package X;

import Y.AObjectS164S0100000_26;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166570gM0 {
    public final View LIZ;
    public final String LIZIZ;
    public final SearchNewGoldTaskViewModel LIZJ;
    public final View LIZLLL;
    public final TextView LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public InterfaceC1166590gM2 LJIIIIZZ;
    public ObjectAnimator LJIIIZ;

    public final void LIZ() {
        final View rootView;
        InterfaceC1166590gM2 interfaceC1166590gM2 = this.LJIIIIZZ;
        if (interfaceC1166590gM2 != null) {
            interfaceC1166590gM2.onFinish();
        }
        InterfaceC1166590gM2 interfaceC1166590gM22 = this.LJIIIIZZ;
        if (interfaceC1166590gM22 != null && (rootView = interfaceC1166590gM22.getRootView()) != null) {
            if (C158200cL.LIZ) {
                ObjectAnimator objectAnimator = this.LJIIIZ;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rootView, "TranslationY", 0.0f, -rootView.getHeight());
                this.LJIIIZ = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(200L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0gM1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1166570gM0 c1166570gM0 = this.a;
                        View view = rootView;
                        if ((c1166570gM0.LJIIIIZZ instanceof C1166110gLG) && c1166570gM0.LIZJ.f10318m) {
                            TimonTransmit.android_view_View_post(view, new RunnableC1166600gM3(c1166570gM0));
                        }
                        view.setVisibility(8);
                        rootView.setTranslationY(0.0f);
                    }
                });
                objectAnimatorOfFloat.start();
                return;
            }
            if ((this.LJIIIIZZ instanceof C1166110gLG) && this.LIZJ.f10318m) {
                TimonTransmit.android_view_View_post(rootView, new RunnableC1166600gM3(this));
            }
            rootView.setVisibility(8);
        }
    }

    public final void LIZIZ() {
        InterfaceC1166590gM2 interfaceC1166590gM2;
        View rootView;
        View rootView2;
        InterfaceC1166590gM2 c13415056s;
        View rootView3;
        InterfaceC1166590gM2 interfaceC1166590gM22 = this.LJIIIIZZ;
        if (interfaceC1166590gM22 != null) {
            interfaceC1166590gM22.onFinish();
        }
        InterfaceC1166590gM2 interfaceC1166590gM23 = this.LJIIIIZZ;
        if (interfaceC1166590gM23 != null && (rootView3 = interfaceC1166590gM23.getRootView()) != null) {
            rootView3.setVisibility(8);
        }
        this.LIZJ.el1();
        this.LJIIIIZZ = null;
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModel = this.LIZJ;
        if (searchNewGoldTaskViewModel.b) {
            if (searchNewGoldTaskViewModel.l) {
                final View view = this.LIZLLL;
                if (view == null) {
                    return;
                }
                final TextView textView = this.LJ;
                c13415056s = new InterfaceC1166590gM2(view, textView) { // from class: X.05iw
                    public final View LIZ;
                    public final TextView LIZIZ;

                    @Override // X.InterfaceC1166590gM2
                    public final void LIZ(int i) {
                    }

                    @Override // X.InterfaceC1166590gM2
                    public final void onFinish() {
                    }

                    @Override // X.InterfaceC1166590gM2
                    public final View getRootView() {
                        return this.LIZ;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
                    @Override // X.InterfaceC1166590gM2
                    public final void LIZIZ(Integer num) {
                        TextView textView2 = this.LIZIZ;
                        if (textView2 != null) {
                            Context context = this.LIZ.getContext();
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f11797e);
                            }
                            textView2.setText(new SpannableString(context.getString(((Number) callScope.getCallResult().value).intValue())));
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(view, "goldView");
                        this.LIZ = view;
                        this.LIZIZ = textView;
                    }
                };
            } else if (searchNewGoldTaskViewModel.f10318m) {
                View view2 = (View) this.LJFF.getValue();
                if (view2 == null) {
                    return;
                }
                this.LJI.getValue();
                c13415056s = new C13415056s(view2, this.LIZJ);
            } else {
                final View view3 = this.LIZLLL;
                if (view3 == null) {
                    return;
                }
                final TextView textView2 = this.LJ;
                final String str = searchNewGoldTaskViewModel.h;
                c13415056s = new InterfaceC1166590gM2(view3, textView2, str) { // from class: X.0gLG
                    public final View LIZ;
                    public final TextView LIZIZ;
                    public final String LIZJ;

                    @Override // X.InterfaceC1166590gM2
                    public final void onFinish() {
                    }

                    @Override // X.InterfaceC1166590gM2
                    public final View getRootView() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1166590gM2
                    public final void LIZIZ(Integer num) {
                        LIZ(num.intValue());
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0142  */
                    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.Integer] */
                    @Override // X.InterfaceC1166590gM2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(int r14) {
                        /*
                            Method dump skipped, instructions count: 349
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1166110gLG.LIZ(int):void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(view3, "goldView");
                        this.LIZ = view3;
                        this.LIZIZ = textView2;
                        this.LIZJ = str;
                    }
                };
            }
            this.LJIIIIZZ = c13415056s;
        }
        InterfaceC1166590gM2 interfaceC1166590gM24 = this.LJIIIIZZ;
        if (interfaceC1166590gM24 != null && (rootView2 = interfaceC1166590gM24.getRootView()) != null) {
            rootView2.setVisibility(0);
        }
        Integer value = this.LIZJ.bl1().LIZIZ.getValue();
        if (value != null) {
            if (value.intValue() == -1) {
                LIZ();
                return;
            }
            if (value.intValue() == -2) {
                InterfaceC1166590gM2 interfaceC1166590gM25 = this.LJIIIIZZ;
                if (interfaceC1166590gM25 != null && (rootView = interfaceC1166590gM25.getRootView()) != null) {
                    rootView.setVisibility(8);
                }
                this.LJIIIIZZ = null;
                return;
            }
            if (value.intValue() < 0 || (interfaceC1166590gM2 = this.LJIIIIZZ) == null) {
                return;
            }
            interfaceC1166590gM2.LIZIZ(value);
        }
    }

    public C1166570gM0(View view, Fragment fragment, FragmentActivity activity, String str) {
        View viewInflate;
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = view;
        this.LIZIZ = str;
        SearchNewGoldTaskViewModel searchNewGoldTaskViewModel = (SearchNewGoldTaskViewModel) new ViewModelProvider(activity).get(SearchNewGoldTaskViewModel.class);
        this.LIZJ = searchNewGoldTaskViewModel;
        if (searchNewGoldTaskViewModel.b && view != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6e)) != null && (viewInflate = viewStub.inflate()) != null) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n_s)).setImageResource(ISearchGoldService.Companion.getGoldCoinIconId());
        } else {
            viewInflate = null;
        }
        this.LIZLLL = viewInflate;
        this.LJ = viewInflate != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0js_res_0x7f0aacf0) : null;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 300));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 299));
        AObjectS164S0100000_26 aObjectS164S0100000_26 = new AObjectS164S0100000_26(this, 80);
        if (C860140Xhx.LIZ() && view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06013d));
        }
        if (view != null) {
            view.setVisibility(8);
        }
        if (viewInflate != null) {
            viewInflate.setVisibility(8);
        }
        searchNewGoldTaskViewModel.bl1().LIZIZ.observe(activity, aObjectS164S0100000_26);
    }
}
