package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS173S0000000_2;
import Y.AUListenerS218S0200000_20;
import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.message.IFreshmanSupportMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.incentiveinfo.executor.CommonItemChangeExecutor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1606020rmn extends AbstractC1605600rm7 {
    public static final /* synthetic */ int LJJIL = 0;
    public final int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public ViewGroup LJIILL;
    public ViewGroup LJIILLIIL;
    public ViewGroup LJIIZILJ;
    public ViewGroup LJIJ;
    public HSImageView LJIJI;
    public RelativeLayout LJIJJ;
    public View LJIJJLI;
    public LottieAnimationView LJIL;
    public ValueAnimator LJJ;
    public ValueAnimator LJJI;
    public ValueAnimator LJJIFFI;
    public TextSwitcher LJJII;
    public TextSwitcher LJJIII;
    public TextSwitcher LJJIIJ;
    public TextSwitcher LJJIIJZLJL;
    public TextSwitcher LJJIIZ;
    public TextSwitcher LJJIIZI;
    public TextView LJJIJ;
    public TextSwitcher LJJIJIIJI;
    public String LJJIJIIJIL;
    public List<TextSwitcher> LJJIJIL;
    public Disposable LJJIJL;
    public final CompositeDisposable LJJIJLIJ;

    @Override // X.InterfaceC1605390rlm
    public final int getItemType() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1605390rlm
    public final C1605580rm5 LIZ() {
        return new C1605580rm5();
    }

    @Override // X.InterfaceC1605390rlm
    public final CommonItemChangeExecutor LJ() {
        return new CommonItemChangeExecutor();
    }

    @Override // X.AbstractC1605600rm7, X.InterfaceC1605390rlm
    public final void onDestroy() {
        super.onDestroy();
        this.LJJIJLIJ.clear();
        Disposable disposable = this.LJJIJL;
        if (disposable != null) {
            disposable.dispose();
        }
        LottieAnimationView lottieAnimationView = this.LJIL;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        ValueAnimator valueAnimator = this.LJJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJJI;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.LJJIFFI;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        LJIILIIL();
    }

    public final void LJIIIZ() {
        this.LJIILJJIL = true;
        ValueAnimator valueAnimator = this.LJJIFFI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJJ;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.LJJIJLIJ.clear();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJJ = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rmp
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJIILLIIL;
                    if (viewGroup != null) {
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        layoutParams.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(52);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJIILLIIL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    this.a.getClass();
                    AbstractC1605600rm7.LJII();
                    C1606020rmn c1606020rmn = this.a;
                    if (c1606020rmn.LJIIJJI == 1) {
                        TextSwitcher textSwitcher = c1606020rmn.LJJIJIIJI;
                        if (textSwitcher != null) {
                            textSwitcher.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119566));
                        }
                        C1606020rmn c1606020rmn2 = this.a;
                        c1606020rmn2.LJIILL(0.0f, c1606020rmn2.LJIIZILJ);
                        C1606020rmn c1606020rmn3 = this.a;
                        c1606020rmn3.LJIILJJIL(c1606020rmn3.LJIILLIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                    }
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0200000_20(valueAnimatorOfFloat, this, 0));
            if (!this.LJFF) {
                valueAnimatorOfFloat.setDuration(0L);
            } else {
                valueAnimatorOfFloat.setDuration(500L);
            }
        }
        ValueAnimator valueAnimator3 = this.LJJ;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
        LJIIL();
    }

    public final void LJIIIIZZ() {
        LJI(1);
        Disposable disposable = this.LJJIJL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJJIJLIJ.clear();
        LottieAnimationView lottieAnimationView = this.LJIL;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.LJIL;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(8);
        }
        CompositeDisposable compositeDisposable = this.LJJIJLIJ;
        Observable observableJust = Observable.just(this);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Observable observableDelay = observableJust.delay(300L, timeUnit);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableDelay.compose(new C945080aal());
        AConsumerS107S0100000_20 aConsumerS107S0100000_20 = new AConsumerS107S0100000_20(this, 7);
        AConsumerS173S0000000_2 aConsumerS173S0000000_2 = RxUtil.LIZIZ;
        compositeDisposable.add(observableCompose.subscribe(aConsumerS107S0100000_20, aConsumerS173S0000000_2));
        this.LJJIJLIJ.add(Observable.just(this).delay(5000L, timeUnit).compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 72), aConsumerS173S0000000_2));
        this.LJJIJLIJ.add(Observable.just(this).delay(9000L, timeUnit).compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 73), aConsumerS173S0000000_2));
    }

    public final void LJIIL() {
        View currentView;
        ValueAnimator valueAnimator = this.LJJIFFI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJJIJLIJ.clear();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f")));
        this.LJJIFFI = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rmr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1606020rmn c1606020rmn = this.a;
                    c1606020rmn.LJIILJJIL(c1606020rmn.LJIILLIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1606020rmn c1606020rmn = this.a;
                    c1606020rmn.LJIILJJIL(c1606020rmn.LJIILLIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                }
            });
            valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, this, 6));
            if (!this.LJFF) {
                valueAnimatorOfObject.setStartDelay(0L);
                valueAnimatorOfObject.setDuration(0L);
            } else {
                valueAnimatorOfObject.setStartDelay(200L);
                valueAnimatorOfObject.setDuration(300L);
            }
        }
        ValueAnimator valueAnimator2 = this.LJJIFFI;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
        List<TextSwitcher> list = this.LJJIJIL;
        if (list != null) {
            for (ViewAnimator viewAnimator : list) {
                if (viewAnimator != null) {
                    currentView = viewAnimator.getCurrentView();
                } else {
                    currentView = null;
                }
                if (currentView instanceof TextView) {
                    View currentView2 = viewAnimator.getCurrentView();
                    Intrinsics.checkNotNull(currentView2, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) currentView2).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
                }
            }
        }
        TextView textView = this.LJJIJ;
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
        }
        ValueAnimator valueAnimator3 = this.LJJI;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJJI = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rmo
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1606020rmn c1606020rmn = this.a;
                    c1606020rmn.LJIILL(1.0f, c1606020rmn.LJIIZILJ);
                    C1606020rmn c1606020rmn2 = this.a;
                    c1606020rmn2.LJIILJJIL = false;
                    c1606020rmn2.LJIIJ = 1;
                    c1606020rmn2.LJFF();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final C1606020rmn c1606020rmn = this.a;
                    c1606020rmn.LJIILJJIL = false;
                    c1606020rmn.LJIIJ = 1;
                    LottieAnimationView lottieAnimationView = c1606020rmn.LJIL;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(0);
                    }
                    final LottieAnimationView lottieAnimationView2 = c1606020rmn.LJIL;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03fX
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation2, boolean z) {
                                int width;
                                int height;
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                ViewGroup.LayoutParams layoutParams = lottieAnimationView2.getLayoutParams();
                                ViewGroup viewGroup = c1606020rmn.LJIILL;
                                if (viewGroup != null) {
                                    width = viewGroup.getWidth();
                                } else {
                                    width = 0;
                                }
                                layoutParams.width = width;
                                ViewGroup viewGroup2 = c1606020rmn.LJIILL;
                                if (viewGroup2 != null) {
                                    height = viewGroup2.getHeight();
                                } else {
                                    height = 0;
                                }
                                layoutParams.height = height;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView2, layoutParams);
                                lottieAnimationView2.setVisibility(0);
                            }
                        });
                        lottieAnimationView2.setAnimation("rank_indicator_sweep.json");
                        lottieAnimationView2.setImageAssetsFolder("rank_indicator/");
                        lottieAnimationView2.loop(false);
                    }
                    c1606020rmn.LJJIJL = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZJ(c1606020rmn.LIZIZ))).LIZJ(new AConsumerS119S0100000_32(c1606020rmn, 74), RxUtil.LIZIZ);
                    C1606020rmn c1606020rmn2 = this.a;
                    if (c1606020rmn2.LJIIJJI == 1) {
                        TextSwitcher textSwitcher = c1606020rmn2.LJJIJIIJI;
                        if (textSwitcher != null) {
                            textSwitcher.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119566));
                        }
                        C1606020rmn c1606020rmn3 = this.a;
                        int i = c1606020rmn3.LJIIL;
                        if (i > 0) {
                            c1606020rmn3.LJIIJJI(i);
                        }
                    }
                    this.a.LJFF();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJIIZILJ;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    C1606020rmn c1606020rmn = this.a;
                    c1606020rmn.LJIILL(0.0f, c1606020rmn.LJIIZILJ);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfFloat, this, 7));
            valueAnimatorOfFloat.setStartDelay(500L);
            valueAnimatorOfFloat.setDuration(200L);
        }
        ValueAnimator valueAnimator4 = this.LJJI;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIILIIL() {
        TextSwitcher textSwitcher;
        ViewGroup viewGroup;
        View currentView;
        this.LJIILIIL = -1;
        this.LJIIL = 0;
        this.LJJIJIIJIL = null;
        ValueAnimator valueAnimator = this.LJJIFFI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJJ;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.LJIIJJI = 1;
        this.LJIIJ = 0;
        TextSwitcher textSwitcher2 = this.LJJIJIIJI;
        if (textSwitcher2 != null) {
            textSwitcher2.setCurrentText("");
        }
        ViewGroup viewGroup2 = this.LJIILLIIL;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        AbstractC1605600rm7.LJII();
        Disposable disposable = this.LJJIJL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJJIJLIJ.clear();
        LottieAnimationView lottieAnimationView = this.LJIL;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        List<TextSwitcher> list = this.LJJIJIL;
        if (list != null) {
            for (ViewAnimator viewAnimator : list) {
                if (viewAnimator != null) {
                    currentView = viewAnimator.getCurrentView();
                } else {
                    currentView = null;
                }
                if (currentView instanceof TextView) {
                    View currentView2 = viewAnimator.getCurrentView();
                    Intrinsics.checkNotNull(currentView2, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) currentView2).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
                }
            }
        }
        TextView textView = this.LJJIJ;
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
        }
        ViewGroup viewGroup3 = this.LJIJ;
        if (viewGroup3 != null && viewGroup3.getVisibility() == 0 && (viewGroup = this.LJIJ) != null) {
            viewGroup.setVisibility(8);
        }
        TextSwitcher textSwitcher3 = this.LJJIJIIJI;
        if (textSwitcher3 != null && textSwitcher3.getVisibility() == 8 && (textSwitcher = this.LJJIJIIJI) != null) {
            textSwitcher.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1605390rlm
    public final void onInit() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        LottieAnimationView lottieAnimationView;
        HSImageView hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RelativeLayout relativeLayout;
        TextSwitcher textSwitcher;
        TextSwitcher textSwitcher2;
        TextSwitcher textSwitcher3;
        TextSwitcher textSwitcher4;
        TextSwitcher textSwitcher5;
        TextSwitcher textSwitcher6;
        TextSwitcher textSwitcher7;
        View view = this.LIZJ;
        TextView textView = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sjf);
        } else {
            viewGroup = null;
        }
        this.LJIILL = viewGroup;
        View view2 = this.LIZJ;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ga6);
        } else {
            viewGroup2 = null;
        }
        this.LJIILLIIL = viewGroup2;
        View view3 = this.LIZIZ;
        if (view3 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.akq);
        } else {
            viewGroup3 = null;
        }
        this.LJIIZILJ = viewGroup3;
        View view4 = this.LIZIZ;
        if (view4 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fow);
        } else {
            viewGroup4 = null;
        }
        this.LJIJ = viewGroup4;
        View view5 = this.LIZJ;
        if (view5 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zlm);
        } else {
            lottieAnimationView = null;
        }
        this.LJIL = lottieAnimationView;
        View view6 = this.LIZIZ;
        if (view6 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.lql);
        } else {
            hSImageView = null;
        }
        this.LJIJI = hSImageView;
        View view7 = this.LIZIZ;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.lqi);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJIJJLI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view8 = this.LIZJ;
        if (view8 != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.sje);
        } else {
            relativeLayout = null;
        }
        this.LJIJJ = relativeLayout;
        View view9 = this.LIZJ;
        if (view9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.omj);
        }
        View view10 = this.LIZIZ;
        if (view10 != null) {
            textSwitcher = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.tqw);
        } else {
            textSwitcher = null;
        }
        this.LJJIIZI = textSwitcher;
        View view11 = this.LIZIZ;
        if (view11 != null) {
            textSwitcher2 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.bz__res_0x7f0a110c);
        } else {
            textSwitcher2 = null;
        }
        this.LJJIII = textSwitcher2;
        View view12 = this.LIZIZ;
        if (view12 != null) {
            textSwitcher3 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.fsq);
        } else {
            textSwitcher3 = null;
        }
        this.LJJIIJ = textSwitcher3;
        View view13 = this.LIZIZ;
        if (view13 != null) {
            textSwitcher4 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.kwa);
        } else {
            textSwitcher4 = null;
        }
        this.LJJIIJZLJL = textSwitcher4;
        View view14 = this.LIZIZ;
        if (view14 != null) {
            textSwitcher5 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id._0g__res_0x7f0aac8c);
        } else {
            textSwitcher5 = null;
        }
        this.LJJIIZ = textSwitcher5;
        View view15 = this.LIZIZ;
        if (view15 != null) {
            textSwitcher6 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id._3ti_res_0x7f0ac171);
        } else {
            textSwitcher6 = null;
        }
        this.LJJII = textSwitcher6;
        View view16 = this.LIZIZ;
        if (view16 != null) {
            textSwitcher7 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id.lt_);
        } else {
            textSwitcher7 = null;
        }
        this.LJJIJIIJI = textSwitcher7;
        View view17 = this.LIZIZ;
        if (view17 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id.uah);
        }
        this.LJJIJ = textView;
        this.LJJIJIL = CollectionsKt__CollectionsKt.mutableListOf(this.LJJII, this.LJJIII, this.LJJIIJ, this.LJJIIJZLJL, this.LJJIIZ, this.LJJIIZI);
        LJIILIIL();
        ViewGroup viewGroup5 = this.LJIIZILJ;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS41S0100000_3(this, 84));
        }
    }

    @Override // X.InterfaceC1605390rlm
    public final void LIZLLL(String str) {
        this.LJI = str;
        if (str != null) {
            ImageLoader.LJIIJ(this.LJIJI, str);
        }
    }

    public final void LJIIJ(int i) {
        boolean z;
        TextSwitcher textSwitcher;
        ViewGroup viewGroup;
        if (i > 0) {
            LJIIJJI(i);
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119566);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        ViewGroup viewGroup2 = this.LJIJ;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (viewGroup = this.LJIJ) != null) {
            viewGroup.setVisibility(8);
        }
        TextSwitcher textSwitcher2 = this.LJJIJIIJI;
        if (textSwitcher2 != null && textSwitcher2.getVisibility() == 8 && (textSwitcher = this.LJJIJIIJI) != null) {
            textSwitcher.setVisibility(0);
        }
        TextSwitcher textSwitcher3 = this.LJJIJIIJI;
        if (textSwitcher3 == null) {
            return;
        }
        textSwitcher3.setCurrentText(strLJJIII);
    }

    @Override // X.InterfaceC1605390rlm
    public void LIZJ(C1605160rlP c1605160rlP) {
        IMessage iMessage;
        IMessage iMessage2;
        IFreshmanSupportMessage iFreshmanSupportMessage;
        boolean zBooleanValue;
        int iLongValue;
        int iLongValue2;
        Long status = null;
        if (c1605160rlP != null) {
            iMessage = c1605160rlP.LIZIZ;
        } else {
            iMessage = null;
        }
        this.LJII = iMessage;
        if (c1605160rlP != null) {
            iMessage2 = c1605160rlP.LIZIZ;
        } else {
            iMessage2 = null;
        }
        if (iMessage2 instanceof IFreshmanSupportMessage) {
            iFreshmanSupportMessage = (IFreshmanSupportMessage) iMessage2;
        } else {
            iFreshmanSupportMessage = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process holder binding, status: ");
        if (iFreshmanSupportMessage != null) {
            status = iFreshmanSupportMessage.getStatus();
        }
        sb.append(status);
        sb.append(", curStatus: ");
        sb.append(this.LJIIJJI);
        sb.append(", showStatus: ");
        sb.append(this.LJIIJ);
        ALogger.d("CommonIncentiveHolder", StringBuilderCache.release(sb));
        if (iFreshmanSupportMessage == null) {
            return;
        }
        Boolean bool = c1605160rlP.LIZJ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LJFF = zBooleanValue;
        Long status2 = iFreshmanSupportMessage.getStatus();
        int iLongValue3 = 0;
        if (status2 != null && ((int) status2.longValue()) == 1 && this.LJIIJ == 0 && !this.LJIILJJIL) {
            this.LJIIJJI = 1;
            LJIIIZ();
            Long number = iFreshmanSupportMessage.getNumber();
            if (number != null && (iLongValue2 = (int) number.longValue()) > 0) {
                this.LJIIL = iLongValue2;
                return;
            }
            return;
        }
        Long status3 = iFreshmanSupportMessage.getStatus();
        if (status3 != null && ((int) status3.longValue()) == 2 && this.LJIIJ == 1) {
            this.LJIIJJI = 2;
            Long number2 = iFreshmanSupportMessage.getNumber();
            if (number2 != null && (iLongValue = (int) number2.longValue()) > this.LJIIL) {
                this.LJIIL = iLongValue;
            }
            LJIIJ(this.LJIIL);
            LJIIIIZZ();
            return;
        }
        Long status4 = iFreshmanSupportMessage.getStatus();
        if (status4 != null && ((int) status4.longValue()) == 1 && this.LJIIJ == 1) {
            Long number3 = iFreshmanSupportMessage.getNumber();
            if (number3 != null) {
                this.LJIIL = (int) number3.longValue();
            }
            if (this.LJIIJJI == 2) {
                this.LJIIJJI = 1;
                LJIIL();
            }
            Long number4 = iFreshmanSupportMessage.getNumber();
            if (number4 != null) {
                iLongValue3 = (int) number4.longValue();
            }
            LJIIJ(iLongValue3);
            this.LJIIJJI = 1;
            return;
        }
        LJI(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r8) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1606020rmn.LJIIJJI(int):void");
    }

    public final void LJIILL(float f, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LJIILL(f, viewGroup.getChildAt(i));
            }
            return;
        }
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void LJIILJJIL(ViewGroup viewGroup, int i, int i2) {
        Drawable background;
        Drawable background2 = null;
        if (viewGroup != null) {
            background = viewGroup.getBackground();
        } else {
            background = null;
        }
        if (background instanceof GradientDrawable) {
            if (viewGroup != null) {
                background2 = viewGroup.getBackground();
            }
            GradientDrawable gradientDrawable = (GradientDrawable) background2;
            if (gradientDrawable != null) {
                gradientDrawable.setColors(new int[]{i, i2});
            }
        }
    }

    public final void LJIILLIIL(TextSwitcher textSwitcher, int i, int i2) {
        if (textSwitcher != null) {
            int i3 = this.LJIILIIL;
            if (i3 != -1) {
                i3 = (i3 / i2) % 10;
            }
            int i4 = (i / i2) % 10;
            if (i4 == 0 && i < i2 * 10) {
                textSwitcher.setText("");
                textSwitcher.setVisibility(8);
                return;
            }
            if (textSwitcher.getVisibility() == 8) {
                textSwitcher.setVisibility(0);
            }
            if (i4 == i3) {
                return;
            }
            textSwitcher.setText(String.valueOf(i4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1606020rmn(DataCenter dataCenter, View itemView, int i, View parentView) {
        super(dataCenter, itemView, parentView);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIIIZ = i;
        this.LJIIJJI = 1;
        this.LJIILIIL = -1;
        this.LJJIJLIJ = new CompositeDisposable();
    }
}
