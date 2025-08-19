package com.bytedance.android.live.room.incentiveinfo.viewholder;

import X.AbstractC1605600rm7;
import X.C1605160rlP;
import X.C1605580rm5;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C945080aal;
import X.HandlerC1606120rmx;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS173S0000000_2;
import Y.AUListenerS170S0300000_32;
import Y.AUListenerS218S0200000_20;
import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.message.IDouplusIndicatorMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.incentiveinfo.executor.CommonItemChangeExecutor;
import com.bytedance.android.live.room.incentiveinfo.viewholder.DouPlusHolder;
import com.bytedance.android.livesdk.chatroom.event.NewLiveProfileDialogShowEvent;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class DouPlusHolder extends AbstractC1605600rm7 {
    public static final /* synthetic */ int LJJJJJ = 0;
    public final int LJIIIZ;
    public ViewGroup LJIIJ;
    public ViewGroup LJIIJJI;
    public ViewGroup LJIIL;
    public ViewGroup LJIILIIL;
    public HSImageView LJIILJJIL;
    public TextSwitcher LJIILL;
    public TextView LJIILLIIL;
    public HandlerC1606120rmx LJIIZILJ;
    public final List<String> LJIJ;
    public RelativeLayout LJIJI;
    public StrokeTextView LJIJJ;
    public LottieAnimationView LJIJJLI;
    public ValueAnimator LJIL;
    public ValueAnimator LJJ;
    public ValueAnimator LJJI;
    public View LJJIFFI;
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
    public Dialog LJJIL;
    public int LJJIZ;
    public IRoom LJJJ;
    public Integer LJJJI;
    public int LJJJIL;
    public int LJJJJ;
    public boolean LJJJJI;
    public boolean LJJJJIZL;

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
        LottieAnimationView lottieAnimationView = this.LJIJJLI;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        ValueAnimator valueAnimator = this.LJIL;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJJ;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.LJJI;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        LJIIL();
    }

    public final void LJIILL() {
        LottieAnimationView lottieAnimationView = this.LJIJJLI;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        final LottieAnimationView lottieAnimationView2 = this.LJIJJLI;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.07sL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    int width;
                    int height;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup.LayoutParams layoutParams = lottieAnimationView2.getLayoutParams();
                    ViewGroup viewGroup = this.LJIIJ;
                    if (viewGroup != null) {
                        width = viewGroup.getWidth();
                    } else {
                        width = 0;
                    }
                    layoutParams.width = width;
                    ViewGroup viewGroup2 = this.LJIIJ;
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
        this.LJJIJL = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZJ(this.LIZIZ))).LIZJ(new AConsumerS119S0100000_32(this, 67), RxUtil.LIZIZ);
    }

    public final void LJIIJ() {
        View currentView;
        LJI(1);
        this.LJJIJLIJ.clear();
        if (this.LJJJJIZL) {
            this.LJJJJI = false;
            return;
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
        this.LJJJJI = true;
        ValueAnimator valueAnimator = this.LJIL;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJIL = ValueAnimator.ofFloat(0.0f, 1.0f);
        final Ref.IntRef intRef = new Ref.IntRef();
        ValueAnimator valueAnimator2 = this.LJIL;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0rmv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    StrokeTextView strokeTextView = this.a.LJIJJ;
                    if (strokeTextView != null) {
                        strokeTextView.setGravity(1);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    LottieAnimationView lottieAnimationView = douPlusHolder.LJIJJLI;
                    if (lottieAnimationView == null) {
                        douPlusHolder.LJIILL();
                    } else {
                        lottieAnimationView.playAnimation();
                    }
                    HandlerC1606120rmx handlerC1606120rmx = this.a.LJIIZILJ;
                    if (handlerC1606120rmx != null) {
                        handlerC1606120rmx.sendEmptyMessageDelayed(1, 4000L);
                    }
                    StrokeTextView strokeTextView = this.a.LJIJJ;
                    if (strokeTextView != null) {
                        strokeTextView.setGravity(1);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    int width;
                    String str;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJIILIIL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    TextSwitcher textSwitcher = this.a.LJJIJIIJI;
                    if (textSwitcher != null) {
                        textSwitcher.setVisibility(8);
                    }
                    View view = this.a.LJJIFFI;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    HSImageView hSImageView = this.a.LJIILJJIL;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(8);
                    }
                    TextSwitcher textSwitcher2 = this.a.LJIILL;
                    if (textSwitcher2 != null) {
                        textSwitcher2.setVisibility(0);
                    }
                    TextView textView2 = this.a.LJIILLIIL;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    Ref.IntRef intRef2 = intRef;
                    ViewGroup viewGroup2 = this.a.LJIIJ;
                    if (viewGroup2 != null) {
                        width = viewGroup2.getWidth();
                    } else {
                        width = 0;
                    }
                    intRef2.element = width;
                    DouPlusHolder douPlusHolder = this.a;
                    TextSwitcher textSwitcher3 = douPlusHolder.LJIILL;
                    if (textSwitcher3 != null) {
                        List<String> list2 = douPlusHolder.LJIJ;
                        if (list2 != null) {
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                        } else {
                            str = null;
                        }
                        textSwitcher3.setCurrentText(str);
                        List<String> list3 = douPlusHolder.LJIJ;
                        if (list3 != null) {
                            ((ArrayList) list3).remove(0);
                        }
                    }
                    StrokeTextView strokeTextView = this.a.LJIJJ;
                    if (strokeTextView != null) {
                        strokeTextView.setGravity(8388611);
                    }
                }
            });
            valueAnimator2.addUpdateListener(new AUListenerS170S0300000_32(valueAnimator2, this, intRef, 0));
            valueAnimator2.setStartDelay(500L);
            valueAnimator2.setDuration(500L);
            valueAnimator2.start();
        }
        ValueAnimator valueAnimator3 = this.LJJI;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FF356F")));
        this.LJJI = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rn1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FF356F"));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"));
                }
            });
            valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, this, 0));
            valueAnimatorOfObject.setStartDelay(500L);
            valueAnimatorOfObject.setDuration(500L);
        }
        ValueAnimator valueAnimator4 = this.LJJI;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIIJJI() {
        View currentView;
        ValueAnimator valueAnimator = this.LJJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJJIJLIJ.clear();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f")));
        this.LJJI = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rn2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJIILIIL(douPlusHolder.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                }
            });
            valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, this, 1));
            if (!this.LJFF) {
                valueAnimatorOfObject.setStartDelay(0L);
                valueAnimatorOfObject.setDuration(0L);
            } else {
                valueAnimatorOfObject.setStartDelay(200L);
                valueAnimatorOfObject.setDuration(300L);
            }
        }
        ValueAnimator valueAnimator2 = this.LJJI;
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
        ValueAnimator valueAnimator3 = this.LJJ;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJJ = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rmz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    HandlerC1606120rmx handlerC1606120rmx;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJIILJJIL(1.0f, douPlusHolder.LJIIL);
                    DouPlusHolder douPlusHolder2 = this.a;
                    douPlusHolder2.LJJJJIZL = false;
                    douPlusHolder2.LJJJJ = 10;
                    List<String> list2 = douPlusHolder2.LJIJ;
                    if (list2 != null && !((ArrayList) list2).isEmpty() && (handlerC1606120rmx = this.a.LJIIZILJ) != null) {
                        handlerC1606120rmx.sendEmptyMessageDelayed(3, 1000L);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    TextSwitcher textSwitcher;
                    HandlerC1606120rmx handlerC1606120rmx;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJJJJIZL = false;
                    douPlusHolder.LJJJJ = 10;
                    douPlusHolder.LJIILL();
                    Integer num = this.a.LJJJI;
                    if (num != null && num.intValue() == 1) {
                        TextSwitcher textSwitcher2 = this.a.LJJIJIIJI;
                        if (textSwitcher2 != null) {
                            textSwitcher2.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119566));
                        }
                        DouPlusHolder douPlusHolder2 = this.a;
                        int i = douPlusHolder2.LJJIZ;
                        if (i > 0) {
                            douPlusHolder2.LJIIIIZZ(i);
                        }
                    } else {
                        Integer num2 = this.a.LJJJI;
                        if (num2 != null && num2.intValue() == 4 && (textSwitcher = this.a.LJJIJIIJI) != null) {
                            textSwitcher.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119562));
                        }
                    }
                    List<String> list2 = this.a.LJIJ;
                    if (list2 != null && !((ArrayList) list2).isEmpty() && (handlerC1606120rmx = this.a.LJIIZILJ) != null) {
                        handlerC1606120rmx.sendEmptyMessageDelayed(3, 1000L);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJIIL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    DouPlusHolder douPlusHolder = this.a;
                    douPlusHolder.LJIILJJIL(0.0f, douPlusHolder.LJIIL);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfFloat, this, 2));
            valueAnimatorOfFloat.setStartDelay(500L);
            valueAnimatorOfFloat.setDuration(200L);
        }
        ValueAnimator valueAnimator4 = this.LJJ;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIIL() {
        TextSwitcher textSwitcher;
        ViewGroup viewGroup;
        int childCount;
        TextView textView;
        View currentView;
        this.LJJJIL = -1;
        this.LJJIZ = 0;
        this.LJJIJIIJIL = null;
        ValueAnimator valueAnimator = this.LJJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJIL;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.LJJJI = -1;
        this.LJJJJ = 11;
        this.LJJJJI = false;
        TextSwitcher textSwitcher2 = this.LJJIJIIJI;
        if (textSwitcher2 != null) {
            textSwitcher2.setCurrentText("");
        }
        TextSwitcher textSwitcher3 = this.LJIILL;
        if (textSwitcher3 != null) {
            textSwitcher3.setCurrentText("");
        }
        ViewGroup viewGroup2 = this.LJIIJJI;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        AbstractC1605600rm7.LJII();
        this.LJJIJLIJ.clear();
        Disposable disposable = this.LJJIJL;
        if (disposable != null) {
            disposable.dispose();
        }
        LottieAnimationView lottieAnimationView = this.LJIJJLI;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        List<TextSwitcher> list = this.LJJIJIL;
        if (list != null) {
            for (TextSwitcher textSwitcher4 : list) {
                if (textSwitcher4 != null) {
                    currentView = textSwitcher4.getCurrentView();
                } else {
                    currentView = null;
                }
                if (currentView instanceof TextView) {
                    View currentView2 = textSwitcher4.getCurrentView();
                    Intrinsics.checkNotNull(currentView2, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) currentView2).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
                } else if (textSwitcher4 != null) {
                }
                textSwitcher4.setCurrentText("");
            }
        }
        TextView textView2 = this.LJJIJ;
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
        }
        TextSwitcher textSwitcher5 = this.LJIILL;
        if (textSwitcher5 != null && (childCount = textSwitcher5.getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View childAt = textSwitcher5.getChildAt(i);
                if ((childAt instanceof TextView) && (textView = (TextView) childAt) != null) {
                    textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
                    textView.setMaxEms(6);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setText("");
                }
                if (i == childCount) {
                    break;
                } else {
                    i++;
                }
            }
        }
        ViewGroup viewGroup3 = this.LJIILIIL;
        if (viewGroup3 != null && viewGroup3.getVisibility() == 0 && (viewGroup = this.LJIILIIL) != null) {
            viewGroup.setVisibility(8);
        }
        TextSwitcher textSwitcher6 = this.LJJIJIIJI;
        if (textSwitcher6 != null && textSwitcher6.getVisibility() == 8 && (textSwitcher = this.LJJIJIIJI) != null) {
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
        StrokeTextView strokeTextView;
        TextSwitcher textSwitcher;
        TextView textView;
        IRoom room;
        TextSwitcher textSwitcher2;
        TextSwitcher textSwitcher3;
        TextSwitcher textSwitcher4;
        TextSwitcher textSwitcher5;
        TextSwitcher textSwitcher6;
        TextSwitcher textSwitcher7;
        TextSwitcher textSwitcher8;
        DataCenterCommonFields dataCenterCommonFieldsMiddlewareCommon;
        View view = this.LIZJ;
        TextView textView2 = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sjf);
        } else {
            viewGroup = null;
        }
        this.LJIIJ = viewGroup;
        View view2 = this.LIZJ;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ga6);
        } else {
            viewGroup2 = null;
        }
        this.LJIIJJI = viewGroup2;
        View view3 = this.LIZIZ;
        if (view3 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.akq);
        } else {
            viewGroup3 = null;
        }
        this.LJIIL = viewGroup3;
        View view4 = this.LIZIZ;
        if (view4 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fow);
        } else {
            viewGroup4 = null;
        }
        this.LJIILIIL = viewGroup4;
        View view5 = this.LIZJ;
        if (view5 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zlm);
        } else {
            lottieAnimationView = null;
        }
        this.LJIJJLI = lottieAnimationView;
        View view6 = this.LIZIZ;
        if (view6 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.lql);
        } else {
            hSImageView = null;
        }
        this.LJIILJJIL = hSImageView;
        View view7 = this.LIZIZ;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.lqi);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJJIFFI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view8 = this.LIZJ;
        if (view8 != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.sje);
        } else {
            relativeLayout = null;
        }
        this.LJIJI = relativeLayout;
        View view9 = this.LIZJ;
        if (view9 != null) {
            strokeTextView = (StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.omj);
        } else {
            strokeTextView = null;
        }
        this.LJIJJ = strokeTextView;
        View view10 = this.LIZIZ;
        if (view10 != null) {
            textSwitcher = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.lqs);
        } else {
            textSwitcher = null;
        }
        this.LJIILL = textSwitcher;
        View view11 = this.LIZIZ;
        if (view11 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.lqp);
        } else {
            textView = null;
        }
        this.LJIILLIIL = textView;
        SpannableString spannableString = new SpannableString("dou+");
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0865b4);
        drawableLJIIJJI.setBounds(0, 0, (int) UtilityKotlinExtentionsKt.LJIIIZ(21), (int) UtilityKotlinExtentionsKt.LJIIIZ(9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawableLJIIJJI, 1), 0, spannableString.length(), 17);
        TextView textView3 = this.LJIILLIIL;
        if (textView3 != null) {
            textView3.append(C1621630sBy.LJJIII(R.string.__res_0x7f119563));
            textView3.append(spannableString);
            textView3.append(C1621630sBy.LJJIII(R.string.__res_0x7f119564));
        }
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0rmx
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                String str;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 1) {
                    List<String> list = this.r.LJIJ;
                    if (list != null && ((ArrayList) list).isEmpty()) {
                        HandlerC1606120rmx handlerC1606120rmx = this.r.LJIIZILJ;
                        if (handlerC1606120rmx != null) {
                            handlerC1606120rmx.sendEmptyMessage(2);
                            return;
                        }
                        return;
                    }
                    HandlerC1606120rmx handlerC1606120rmx2 = this.r.LJIIZILJ;
                    if (handlerC1606120rmx2 != null) {
                        handlerC1606120rmx2.sendEmptyMessageDelayed(1, 2000L);
                    }
                    DouPlusHolder douPlusHolder = this.r;
                    TextSwitcher textSwitcher9 = douPlusHolder.LJIILL;
                    if (textSwitcher9 == null) {
                        return;
                    }
                    List<String> list2 = douPlusHolder.LJIJ;
                    if (list2 != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                    } else {
                        str = null;
                    }
                    textSwitcher9.setText(str);
                    List<String> list3 = douPlusHolder.LJIJ;
                    if (list3 == null) {
                        return;
                    }
                    ((ArrayList) list3).remove(0);
                    return;
                }
                if (i == 2) {
                    final DouPlusHolder douPlusHolder2 = this.r;
                    ValueAnimator valueAnimator = douPlusHolder2.LJIL;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    douPlusHolder2.LJIL = ValueAnimator.ofFloat(1.0f, 0.0f);
                    final Ref.IntRef intRef = new Ref.IntRef();
                    ValueAnimator valueAnimator2 = douPlusHolder2.LJIL;
                    if (valueAnimator2 != null) {
                        TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0rmw
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationCancel(animation);
                                DouPlusHolder douPlusHolder3 = douPlusHolder2;
                                douPlusHolder3.LJJJJI = false;
                                douPlusHolder3.LJFF();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation, boolean z) {
                                int width;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Ref.IntRef intRef2 = intRef;
                                ViewGroup viewGroup5 = douPlusHolder2.LJIIJ;
                                if (viewGroup5 != null) {
                                    width = viewGroup5.getWidth();
                                } else {
                                    width = 0;
                                }
                                intRef2.element = width;
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation, boolean z) {
                                TextSwitcher textSwitcher10;
                                ViewGroup viewGroup5;
                                ViewGroup.LayoutParams layoutParams;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                DouPlusHolder douPlusHolder3 = douPlusHolder2;
                                douPlusHolder3.LJJJJI = false;
                                TextSwitcher textSwitcher11 = douPlusHolder3.LJIILL;
                                if (textSwitcher11 != null) {
                                    textSwitcher11.setCurrentText("");
                                }
                                TextSwitcher textSwitcher12 = douPlusHolder2.LJIILL;
                                if (textSwitcher12 != null) {
                                    textSwitcher12.setVisibility(8);
                                }
                                TextView textView4 = douPlusHolder2.LJIILLIIL;
                                if (textView4 != null) {
                                    textView4.setVisibility(8);
                                }
                                DouPlusHolder douPlusHolder4 = douPlusHolder2;
                                douPlusHolder4.LJIILJJIL(1.0f, douPlusHolder4.LJIJI);
                                DouPlusHolder douPlusHolder5 = douPlusHolder2;
                                int i2 = douPlusHolder5.LJJIZ;
                                if (i2 > 0) {
                                    douPlusHolder5.LJIIIIZZ(i2);
                                } else {
                                    ViewGroup viewGroup6 = douPlusHolder5.LJIILIIL;
                                    if (viewGroup6 != null && viewGroup6.getVisibility() == 0 && (viewGroup5 = douPlusHolder2.LJIILIIL) != null) {
                                        viewGroup5.setVisibility(8);
                                    }
                                    TextSwitcher textSwitcher13 = douPlusHolder2.LJJIJIIJI;
                                    if (textSwitcher13 != null && textSwitcher13.getVisibility() == 8 && (textSwitcher10 = douPlusHolder2.LJJIJIIJI) != null) {
                                        textSwitcher10.setVisibility(0);
                                    }
                                }
                                View view12 = douPlusHolder2.LJJIFFI;
                                if (view12 != null) {
                                    view12.setVisibility(0);
                                }
                                HSImageView hSImageView2 = douPlusHolder2.LJIILJJIL;
                                if (hSImageView2 != null) {
                                    hSImageView2.setVisibility(0);
                                }
                                if (douPlusHolder2.LJIJ != null && (!((ArrayList) r0).isEmpty())) {
                                    douPlusHolder2.LJIIJ();
                                    return;
                                }
                                douPlusHolder2.LJFF();
                                RelativeLayout relativeLayout2 = douPlusHolder2.LJIJI;
                                if (relativeLayout2 == null || (layoutParams = relativeLayout2.getLayoutParams()) == null) {
                                    return;
                                }
                                layoutParams.width = -2;
                            }
                        });
                        valueAnimator2.addUpdateListener(new AUListenerS170S0300000_32(valueAnimator2, douPlusHolder2, intRef, 3));
                        valueAnimator2.setDuration(200L);
                        valueAnimator2.start();
                    }
                    ValueAnimator valueAnimator3 = douPlusHolder2.LJJI;
                    if (valueAnimator3 != null) {
                        valueAnimator3.cancel();
                    }
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f")));
                    douPlusHolder2.LJJI = valueAnimatorOfObject;
                    if (valueAnimatorOfObject != null) {
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rn4
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                DouPlusHolder douPlusHolder3 = douPlusHolder2;
                                douPlusHolder3.LJIILIIL(douPlusHolder3.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation, boolean z) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                DouPlusHolder douPlusHolder3 = douPlusHolder2;
                                douPlusHolder3.LJIILIIL(douPlusHolder3.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                            }
                        });
                        valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, douPlusHolder2, 15));
                        valueAnimatorOfObject.setDuration(200L);
                    }
                    ValueAnimator valueAnimator4 = douPlusHolder2.LJJI;
                    if (valueAnimator4 == null) {
                        return;
                    }
                    valueAnimator4.start();
                    return;
                }
                if (i != 3) {
                    return;
                }
                DouPlusHolder douPlusHolder3 = this.r;
                if (douPlusHolder3.LJJJJI) {
                    return;
                }
                douPlusHolder3.LJIIJ();
            }
        };
        QmiHandler.setName2(transmitHandler, "DouPlusHolder_onInit");
        this.LJIIZILJ = (HandlerC1606120rmx) transmitHandler;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null && (dataCenterCommonFieldsMiddlewareCommon = DataCenterMiddlewareExKt.middlewareCommon(dataCenter)) != null) {
            room = dataCenterCommonFieldsMiddlewareCommon.getRoom();
        } else {
            room = null;
        }
        this.LJJJ = room;
        View view12 = this.LIZIZ;
        if (view12 != null) {
            textSwitcher2 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.tqw);
        } else {
            textSwitcher2 = null;
        }
        this.LJJIIZI = textSwitcher2;
        View view13 = this.LIZIZ;
        if (view13 != null) {
            textSwitcher3 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.bz__res_0x7f0a110c);
        } else {
            textSwitcher3 = null;
        }
        this.LJJIII = textSwitcher3;
        View view14 = this.LIZIZ;
        if (view14 != null) {
            textSwitcher4 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.fsq);
        } else {
            textSwitcher4 = null;
        }
        this.LJJIIJ = textSwitcher4;
        View view15 = this.LIZIZ;
        if (view15 != null) {
            textSwitcher5 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.kwa);
        } else {
            textSwitcher5 = null;
        }
        this.LJJIIJZLJL = textSwitcher5;
        View view16 = this.LIZIZ;
        if (view16 != null) {
            textSwitcher6 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id._0g__res_0x7f0aac8c);
        } else {
            textSwitcher6 = null;
        }
        this.LJJIIZ = textSwitcher6;
        View view17 = this.LIZIZ;
        if (view17 != null) {
            textSwitcher7 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id._3ti_res_0x7f0ac171);
        } else {
            textSwitcher7 = null;
        }
        this.LJJII = textSwitcher7;
        View view18 = this.LIZIZ;
        if (view18 != null) {
            textSwitcher8 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id.lt_);
        } else {
            textSwitcher8 = null;
        }
        this.LJJIJIIJI = textSwitcher8;
        View view19 = this.LIZIZ;
        if (view19 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view19, R.id.uah);
        }
        this.LJJIJ = textView2;
        this.LJJIJIL = CollectionsKt__CollectionsKt.mutableListOf(this.LJJII, this.LJJIII, this.LJJIIJ, this.LJJIIJZLJL, this.LJJIIZ, this.LJJIIZI);
        ViewGroup viewGroup5 = this.LJIIL;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS41S0100000_3(this, 83));
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(NewLiveProfileDialogShowEvent.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(this, 111), 66));
        if (disposableSubscribe != null) {
            this.LJ.add(disposableSubscribe);
        }
        LJIIL();
    }

    @Override // X.InterfaceC1605390rlm
    public final void LIZLLL(String str) {
        this.LJI = "";
        HSImageView hSImageView = this.LJIILJJIL;
        if (hSImageView != null) {
            hSImageView.setImageResource(R.drawable.__res_0x7f0865b4);
        }
    }

    public final void LJIIIZ(String str) {
        boolean z;
        TextSwitcher textSwitcher;
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.LJIILIIL;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (viewGroup = this.LJIILIIL) != null) {
            viewGroup.setVisibility(8);
        }
        TextSwitcher textSwitcher2 = this.LJJIJIIJI;
        if (textSwitcher2 != null && textSwitcher2.getVisibility() == 8 && (textSwitcher = this.LJJIJIIJI) != null) {
            textSwitcher.setVisibility(0);
        }
        TextSwitcher textSwitcher3 = this.LJJIJIIJI;
        if (textSwitcher3 != null) {
            textSwitcher3.setCurrentText(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r8) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.incentiveinfo.viewholder.DouPlusHolder.LJIIIIZZ(int):void");
    }

    @Override // X.InterfaceC1605390rlm
    public final void LIZJ(C1605160rlP c1605160rlP) {
        IMessage iMessage;
        IDouplusIndicatorMessage iDouplusIndicatorMessage;
        Long status;
        boolean zBooleanValue;
        long jLongValue;
        long jLongValue2;
        String toast;
        List<String> list;
        Integer num;
        View currentView;
        Boolean bool;
        if (c1605160rlP != null) {
            iMessage = c1605160rlP.LIZIZ;
        } else {
            iMessage = null;
        }
        if (iMessage instanceof IDouplusIndicatorMessage) {
            iDouplusIndicatorMessage = (IDouplusIndicatorMessage) iMessage;
        } else {
            iDouplusIndicatorMessage = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process holder binding, status: ");
        if (iDouplusIndicatorMessage != null) {
            status = iDouplusIndicatorMessage.getStatus();
        } else {
            status = null;
        }
        sb.append(status);
        sb.append(", curStatus: ");
        sb.append(this.LJJJI);
        sb.append(", showStatus: ");
        sb.append(this.LJJJJ);
        ALogger.d("DouPlusHolder", StringBuilderCache.release(sb));
        if (iDouplusIndicatorMessage == null) {
            return;
        }
        if (c1605160rlP != null && (bool = c1605160rlP.LIZJ) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LJFF = zBooleanValue;
        Long status2 = iDouplusIndicatorMessage.getStatus();
        if (status2 != null) {
            jLongValue = status2.longValue();
        } else {
            jLongValue = 0;
        }
        int i = (int) jLongValue;
        Long number = iDouplusIndicatorMessage.getNumber();
        if (number != null) {
            jLongValue2 = number.longValue();
        } else {
            jLongValue2 = 0;
        }
        int i2 = (int) jLongValue2;
        if ((i == 1 || i == 4) && this.LJJJJ == 11 && !this.LJJJJIZL) {
            this.LJJJI = Integer.valueOf(i);
            this.LJJJJIZL = true;
            ValueAnimator valueAnimator = this.LJJI;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.LJIL;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.LJJIJLIJ.clear();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.LJIL = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rmy
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroup = this.a.LJIIJJI;
                        if (viewGroup != null) {
                            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                            layoutParams.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(52);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z) {
                        TextSwitcher textSwitcher;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroup = this.a.LJIIJJI;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                        }
                        this.a.getClass();
                        AbstractC1605600rm7.LJII();
                        Integer num2 = this.a.LJJJI;
                        if (num2 != null && num2.intValue() == 1) {
                            TextSwitcher textSwitcher2 = this.a.LJJIJIIJI;
                            if (textSwitcher2 != null) {
                                textSwitcher2.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119566));
                            }
                        } else {
                            Integer num3 = this.a.LJJJI;
                            if (num3 != null && num3.intValue() == 4 && (textSwitcher = this.a.LJJIJIIJI) != null) {
                                textSwitcher.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119562));
                            }
                        }
                        DouPlusHolder douPlusHolder = this.a;
                        douPlusHolder.LJIILJJIL(0.0f, douPlusHolder.LJIIL);
                        DouPlusHolder douPlusHolder2 = this.a;
                        douPlusHolder2.LJIILIIL(douPlusHolder2.LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                    }
                });
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0200000_20(valueAnimatorOfFloat, this, 4));
                if (!this.LJFF) {
                    valueAnimatorOfFloat.setDuration(0L);
                } else {
                    valueAnimatorOfFloat.setDuration(500L);
                }
            }
            ValueAnimator valueAnimator3 = this.LJIL;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
            }
            LJIIJJI();
            if (i2 > 0) {
                this.LJJIZ = i2;
                return;
            }
            return;
        }
        if (i == 2 && (((num = this.LJJJI) == null || num.intValue() != 2) && this.LJJJJ == 10)) {
            this.LJJJI = Integer.valueOf(i);
            this.LJJIZ = 0;
            this.LJJJJI = false;
            LJI(1);
            Disposable disposable = this.LJJIJL;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJJIJLIJ.clear();
            LottieAnimationView lottieAnimationView = this.LJIJJLI;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.LJIJJLI;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
            List<TextSwitcher> list2 = this.LJJIJIL;
            if (list2 != null) {
                for (ViewAnimator viewAnimator : list2) {
                    if (viewAnimator != null) {
                        currentView = viewAnimator.getCurrentView();
                    } else {
                        currentView = null;
                    }
                    if (currentView instanceof TextView) {
                        View currentView2 = viewAnimator.getCurrentView();
                        Intrinsics.checkNotNull(currentView2, "null cannot be cast to non-null type android.widget.TextView");
                        ((TextView) currentView2).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e8d));
                    }
                }
            }
            TextView textView = this.LJJIJ;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0622a5));
            }
            CompositeDisposable compositeDisposable = this.LJJIJLIJ;
            Observable observableJust = Observable.just(this);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Observable observableDelay = observableJust.delay(5000L, timeUnit);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableDelay.compose(new C945080aal());
            AConsumerS119S0100000_32 aConsumerS119S0100000_32 = new AConsumerS119S0100000_32(this, 75);
            AConsumerS173S0000000_2 aConsumerS173S0000000_2 = RxUtil.LIZIZ;
            compositeDisposable.add(observableCompose.subscribe(aConsumerS119S0100000_32, aConsumerS173S0000000_2));
            this.LJJIJLIJ.add(Observable.just(this).delay(9000L, timeUnit).compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 76), aConsumerS173S0000000_2));
            return;
        }
        if (i == 1) {
            if (this.LJJJJ != 10) {
                return;
            }
            this.LJJIZ = i2;
            Integer num2 = this.LJJJI;
            if (num2 != null && num2.intValue() == 2) {
                this.LJJJI = Integer.valueOf(i);
                LJIIJJI();
            } else {
                this.LJJJI = Integer.valueOf(i);
            }
            if (this.LJJJJI) {
                return;
            }
            if (i2 > 0) {
                LJIIIIZZ(i2);
                return;
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119566);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            LJIIIZ(strLJJIII);
            return;
        }
        if (i == 4) {
            if (this.LJJJJ != 10) {
                return;
            }
            Integer num3 = this.LJJJI;
            if (num3 != null && num3.intValue() == 2) {
                this.LJJJI = Integer.valueOf(i);
                LJIIJJI();
                return;
            }
            this.LJJJI = Integer.valueOf(i);
            if (this.LJJJJI) {
                TextSwitcher textSwitcher = this.LJJIJIIJI;
                if (textSwitcher == null) {
                    return;
                }
                textSwitcher.setCurrentText(C1621630sBy.LJJIII(R.string.__res_0x7f119562));
                return;
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119562);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            LJIIIZ(strLJJIII2);
            return;
        }
        if (i == 3) {
            if (TextUtils.isEmpty(iDouplusIndicatorMessage.getBuyerNickname())) {
                return;
            }
            String buyerNickname = iDouplusIndicatorMessage.getBuyerNickname();
            if (buyerNickname != null && (list = this.LJIJ) != null) {
                ((ArrayList) list).add(buyerNickname);
            }
            if (this.LJJIZ < i2) {
                this.LJJIZ = i2;
            }
            if (this.LJJJJ != 10) {
                return;
            }
            this.LJJJI = 3;
            List<String> list3 = this.LJIJ;
            if (list3 == null || ((ArrayList) list3).size() != 1 || this.LJJJJI) {
                return;
            }
            LJIIJ();
            return;
        }
        if ((i != 6 && i != 5) || TextUtils.isEmpty(iDouplusIndicatorMessage.getToast()) || (toast = iDouplusIndicatorMessage.getToast()) == null) {
            return;
        }
        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
        ActivityUtil.LIZ.getClass();
        UIToastUtil.showTextToast$default(uIToastUtil, (Context) ActivityUtil.LIZLLL(), toast, 0, false, false, 28, (Object) null);
    }

    public final void LJIILJJIL(float f, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LJIILJJIL(f, viewGroup.getChildAt(i));
            }
            return;
        }
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void LJIILIIL(ViewGroup viewGroup, int i, int i2) {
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
            int i3 = this.LJJJIL;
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
    public DouPlusHolder(DataCenter dataCenter, View itemView, int i, View parentView) {
        super(dataCenter, itemView, parentView);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIIIZ = i;
        this.LJIJ = new ArrayList();
        this.LJJIJLIJ = new CompositeDisposable();
        this.LJJJI = -1;
        this.LJJJIL = -1;
        this.LJJJJ = 11;
    }
}
