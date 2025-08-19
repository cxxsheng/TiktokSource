package com.bytedance.android.live.room.incentiveinfo.viewholder;

import X.AbstractC1605600rm7;
import X.C1605160rlP;
import X.C1605580rm5;
import X.C1606280rnD;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2589809yf;
import X.C945080aal;
import X.HandlerC1606230rn8;
import X.InterfaceC918970Zue;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS173S0000000_2;
import Y.AUListenerS170S0300000_32;
import Y.AUListenerS218S0200000_20;
import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IRoomIndicatorMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.incentiveinfo.executor.CommonItemChangeExecutor;
import com.bytedance.android.live.room.incentiveinfo.model.BizContentType;
import com.bytedance.android.live.room.incentiveinfo.model.BizStatus;
import com.bytedance.android.live.room.incentiveinfo.model.UpdateAreaType;
import com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.model.roomindicator.BizContent;
import com.bytedance.android.livesdk.message.model.roomindicator.CommonBizInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class RoomIndicatorHolder extends AbstractC1605600rm7 {
    public static final /* synthetic */ int LJJL = 0;
    public final Integer LJIIIZ;
    public final int LJIIJ;
    public ViewGroup LJIIJJI;
    public ViewGroup LJIIL;
    public ViewGroup LJIILIIL;
    public ViewGroup LJIILJJIL;
    public ImageView LJIILL;
    public TextView LJIILLIIL;
    public TextSwitcher LJIIZILJ;
    public ImageView LJIJ;
    public ImageView LJIJI;
    public TextView LJIJJ;
    public HandlerC1606230rn8 LJIJJLI;
    public final List<String> LJIL;
    public final List<IImageModel> LJJ;
    public final List<String> LJJI;
    public final List<IImageModel> LJJIFFI;
    public BizContentType LJJII;
    public BizContentType LJJIII;
    public BizContentType LJJIIJ;
    public RelativeLayout LJJIIJZLJL;
    public StrokeTextView LJJIIZ;
    public LottieAnimationView LJJIIZI;
    public ValueAnimator LJJIJ;
    public ValueAnimator LJJIJIIJI;
    public ValueAnimator LJJIJIIJIL;
    public View LJJIJIL;
    public TextSwitcher LJJIJL;
    public TextSwitcher LJJIJLIJ;
    public TextSwitcher LJJIL;
    public TextSwitcher LJJIZ;
    public TextSwitcher LJJJ;
    public TextSwitcher LJJJI;
    public TextSwitcher LJJJIL;
    public String LJJJJ;
    public List<TextSwitcher> LJJJJI;
    public List<View> LJJJJIZL;
    public List<View> LJJJJJ;
    public Disposable LJJJJJL;
    public final CompositeDisposable LJJJJL;
    public long LJJJJLI;
    public IRoom LJJJJLL;
    public long LJJJJZ;
    public int LJJJJZI;
    public int LJJJLIIL;
    public boolean LJJJLL;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;

    @Override // X.InterfaceC1605390rlm
    public final void LIZLLL(String str) {
    }

    @Override // X.InterfaceC1605390rlm
    public final int getItemType() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1605600rm7, X.InterfaceC1605390rlm
    public final Integer getSubType() {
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
        this.LJJJJL.clear();
        Disposable disposable = this.LJJJJJL;
        if (disposable != null) {
            disposable.dispose();
        }
        LottieAnimationView lottieAnimationView = this.LJJIIZI;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        ValueAnimator valueAnimator = this.LJJIJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJJIJIIJI;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.LJJIJIIJIL;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        LJIILLIIL();
    }

    public final boolean LJIIJ() {
        if (((!this.LJIL.isEmpty()) && (!this.LJJI.isEmpty())) || (((!this.LJIL.isEmpty()) && (!this.LJJIFFI.isEmpty())) || (((!this.LJJ.isEmpty()) && (!this.LJJI.isEmpty())) || ((!this.LJJ.isEmpty()) && (!this.LJJIFFI.isEmpty()))))) {
            return true;
        }
        return false;
    }

    public final void LJIJI() {
        LottieAnimationView lottieAnimationView = this.LJJIIZI;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        final LottieAnimationView lottieAnimationView2 = this.LJJIIZI;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.07sM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    int width;
                    int height;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup.LayoutParams layoutParams = lottieAnimationView2.getLayoutParams();
                    ViewGroup viewGroup = this.LJIIJJI;
                    if (viewGroup != null) {
                        width = viewGroup.getWidth();
                    } else {
                        width = 0;
                    }
                    layoutParams.width = width;
                    ViewGroup viewGroup2 = this.LJIIJJI;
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
        this.LJJJJJL = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZJ(this.LIZIZ))).LIZJ(new AConsumerS119S0100000_32(this, 69), RxUtil.LIZIZ);
    }

    public final void LJIIL() {
        View currentView;
        LJI(1);
        this.LJJJJL.clear();
        if (this.LJJJLZIJ) {
            this.LJJJLL = false;
            return;
        }
        List<TextSwitcher> list = this.LJJJJI;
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
        this.LJJJLL = true;
        ValueAnimator valueAnimator = this.LJJIJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJJIJ = ValueAnimator.ofFloat(0.0f, 1.0f);
        final Ref.IntRef intRef = new Ref.IntRef();
        ValueAnimator valueAnimator2 = this.LJJIJ;
        if (valueAnimator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0rn9
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    StrokeTextView strokeTextView = this.a.LJJIIZ;
                    if (strokeTextView != null) {
                        strokeTextView.setGravity(1);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder roomIndicatorHolder = this.a;
                    LottieAnimationView lottieAnimationView = roomIndicatorHolder.LJJIIZI;
                    if (lottieAnimationView == null) {
                        roomIndicatorHolder.LJIJI();
                    } else {
                        lottieAnimationView.playAnimation();
                    }
                    HandlerC1606230rn8 handlerC1606230rn8 = this.a.LJIJJLI;
                    if (handlerC1606230rn8 != null) {
                        handlerC1606230rn8.sendEmptyMessageDelayed(1, 4000L);
                    }
                    StrokeTextView strokeTextView = this.a.LJJIIZ;
                    if (strokeTextView != null) {
                        strokeTextView.setGravity(1);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    int width;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.LJJIJIL;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    Ref.IntRef intRef2 = intRef;
                    ViewGroup viewGroup = this.a.LJIIJJI;
                    if (viewGroup != null) {
                        width = viewGroup.getWidth();
                    } else {
                        width = 0;
                    }
                    intRef2.element = width;
                    StrokeTextView strokeTextView = this.a.LJJIIZ;
                    if (strokeTextView != null) {
                        strokeTextView.setGravity(8388611);
                    }
                    this.a.LJIILL(true);
                }
            });
            valueAnimator2.addUpdateListener(new AUListenerS170S0300000_32(valueAnimator2, this, intRef, 1));
            valueAnimator2.setStartDelay(500L);
            valueAnimator2.setDuration(500L);
            valueAnimator2.start();
        }
        ValueAnimator valueAnimator3 = this.LJJIJIIJIL;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FF356F")));
        this.LJJIJIIJIL = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rnH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder.LJIJ(this.a.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FF356F"));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder.LJIJ(this.a.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FF356F"));
                }
            });
            valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, this, 3));
            valueAnimatorOfObject.setStartDelay(500L);
            valueAnimatorOfObject.setDuration(500L);
        }
        ValueAnimator valueAnimator4 = this.LJJIJIIJIL;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIILIIL() {
        View currentView;
        ValueAnimator valueAnimator = this.LJJIJIIJIL;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LJJJJL.clear();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f")));
        this.LJJIJIIJIL = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rnI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder.LJIJ(this.a.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder.LJIJ(this.a.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                }
            });
            valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, this, 4));
            if (!this.LJFF) {
                valueAnimatorOfObject.setStartDelay(0L);
                valueAnimatorOfObject.setDuration(0L);
            } else {
                valueAnimatorOfObject.setStartDelay(200L);
                valueAnimatorOfObject.setDuration(300L);
            }
        }
        ValueAnimator valueAnimator2 = this.LJJIJIIJIL;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
        List<TextSwitcher> list = this.LJJJJI;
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
        ValueAnimator valueAnimator3 = this.LJJIJIIJI;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJJIJIIJI = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rnB
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    HandlerC1606230rn8 handlerC1606230rn8;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder.LJIIZILJ(1.0f, this.a.LJIILIIL);
                    RoomIndicatorHolder roomIndicatorHolder = this.a;
                    roomIndicatorHolder.LJJJLZIJ = false;
                    roomIndicatorHolder.LJJJLIIL = 10;
                    if (roomIndicatorHolder.LJIIJ() && (handlerC1606230rn8 = this.a.LJIJJLI) != null) {
                        handlerC1606230rn8.sendEmptyMessageDelayed(3, 1000L);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    HandlerC1606230rn8 handlerC1606230rn8;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    RoomIndicatorHolder roomIndicatorHolder = this.a;
                    roomIndicatorHolder.LJJJLZIJ = false;
                    roomIndicatorHolder.LJJJLIIL = 10;
                    roomIndicatorHolder.LJIJI();
                    this.a.LJIIIIZZ();
                    if (this.a.LJIIJ() && (handlerC1606230rn8 = this.a.LJIJJLI) != null) {
                        handlerC1606230rn8.sendEmptyMessageDelayed(3, 1000L);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.LJIILIIL;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    RoomIndicatorHolder.LJIIZILJ(0.0f, this.a.LJIILIIL);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfFloat, this, 5));
            valueAnimatorOfFloat.setStartDelay(500L);
            valueAnimatorOfFloat.setDuration(200L);
        }
        ValueAnimator valueAnimator4 = this.LJJIJIIJI;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIIIIZZ() {
        IRoomIndicatorMessage iRoomIndicatorMessage;
        Long l;
        IRoomIndicatorMessage iRoomIndicatorMessage2;
        CommonBizInfo commonBizInfo;
        List<BizContent> list;
        C2589809yf c2589809yf;
        String str;
        IMessage iMessage = this.LJII;
        if ((iMessage instanceof IRoomIndicatorMessage) && (iRoomIndicatorMessage = (IRoomIndicatorMessage) iMessage) != null && (l = iRoomIndicatorMessage.c) != null) {
            l.longValue();
            if (this.LJJJJZ != l.longValue()) {
                this.LJJJJZ = l.longValue();
            }
            IMessage iMessage2 = this.LJII;
            if ((iMessage2 instanceof IRoomIndicatorMessage) && (iRoomIndicatorMessage2 = (IRoomIndicatorMessage) iMessage2) != null && (commonBizInfo = iRoomIndicatorMessage2.d) != null && (list = commonBizInfo.a) != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    BizContent bizContent = (BizContent) obj;
                    long jLongValue = l.longValue();
                    if (i == UpdateAreaType.FIRST_LINE.getValue()) {
                        int i3 = bizContent.e;
                        BizContentType bizContentType = BizContentType.TEXT;
                        if (i3 == bizContentType.getValue()) {
                            if (jLongValue == BizStatus.NEW_ORDER.getValue()) {
                                String str2 = bizContent.b;
                                if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                                    ((ArrayList) this.LJIL).add(str2);
                                }
                                this.LJJIII = bizContentType;
                            } else {
                                TextView textView = this.LJIILLIIL;
                                if (textView != null && textView.getVisibility() == 8) {
                                    LJIILJJIL(this.LJIILLIIL, this.LJJJJIZL);
                                }
                                TextView textView2 = this.LJIILLIIL;
                                if (textView2 != null) {
                                    textView2.setText(bizContent.b);
                                }
                                this.LJJII = bizContentType;
                            }
                        } else {
                            BizContentType bizContentType2 = BizContentType.IMAGE;
                            if (i3 == bizContentType2.getValue()) {
                                if (jLongValue == BizStatus.NEW_ORDER.getValue()) {
                                    IImageModel iImageModel = bizContent.c;
                                    if (iImageModel != null) {
                                        ((ArrayList) this.LJJ).add(iImageModel);
                                    }
                                    this.LJJIII = bizContentType2;
                                } else {
                                    ImageView imageView = this.LJIILL;
                                    if (imageView != null && imageView.getVisibility() == 8) {
                                        LJIILJJIL(this.LJIILL, this.LJJJJIZL);
                                    }
                                    this.LJJII = bizContentType2;
                                    LJIIIZ(this.LJIILL, bizContent.c);
                                }
                            }
                        }
                    } else if (i == UpdateAreaType.SECOND_LINE.getValue()) {
                        int i4 = bizContent.e;
                        BizContentType bizContentType3 = BizContentType.TEXT;
                        if (i4 == bizContentType3.getValue()) {
                            if (jLongValue == BizStatus.NEW_ORDER.getValue()) {
                                String str3 = bizContent.b;
                                if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
                                    ((ArrayList) this.LJJI).add(str3);
                                }
                                this.LJJIIJ = bizContentType3;
                            } else {
                                TextSwitcher textSwitcher = this.LJJJIL;
                                if (textSwitcher != null && textSwitcher.getVisibility() == 8) {
                                    LJIILJJIL(this.LJJJIL, this.LJJJJJ);
                                }
                                TextSwitcher textSwitcher2 = this.LJJJIL;
                                if (textSwitcher2 != null) {
                                    textSwitcher2.setCurrentText(bizContent.b);
                                }
                            }
                        } else {
                            BizContentType bizContentType4 = BizContentType.IMAGE;
                            if (i4 == bizContentType4.getValue()) {
                                if (jLongValue == BizStatus.NEW_ORDER.getValue()) {
                                    IImageModel iImageModel2 = bizContent.c;
                                    if (iImageModel2 != null) {
                                        ((ArrayList) this.LJJIFFI).add(iImageModel2);
                                    }
                                    this.LJJIIJ = bizContentType4;
                                }
                            } else if (i4 == BizContentType.NUMBER.getValue()) {
                                long j = bizContent.a;
                                if (j >= this.LJJJJLI) {
                                    this.LJJJJLI = j;
                                    ViewGroup viewGroup = this.LJIILJJIL;
                                    if (viewGroup != null && viewGroup.getVisibility() == 8) {
                                        LJIILJJIL(this.LJIILJJIL, this.LJJJJJ);
                                    }
                                    LJIIJJI((int) bizContent.a);
                                }
                            } else if (i4 == BizContentType.HOT_INFO.getValue() && (c2589809yf = bizContent.d) != null && (str = c2589809yf.b) != null && !StringsKt__StringsKt.isBlank(str)) {
                                long j2 = c2589809yf.a;
                                if (j2 >= this.LJJJJLI) {
                                    this.LJJJJLI = j2;
                                    TextSwitcher textSwitcher3 = this.LJJJIL;
                                    if (textSwitcher3 != null && textSwitcher3.getVisibility() == 8) {
                                        LJIILJJIL(this.LJJJIL, this.LJJJJJ);
                                    }
                                    TextSwitcher textSwitcher4 = this.LJJJIL;
                                    if (textSwitcher4 != null) {
                                        textSwitcher4.setCurrentText(c2589809yf.b);
                                    }
                                }
                            }
                        }
                    }
                    i = i2;
                }
            }
        }
    }

    public final void LJIILLIIL() {
        int childCount;
        TextView textView;
        TextView textView2;
        View currentView;
        this.LJJJJZI = -1;
        this.LJJJJLI = 0L;
        View currentView2 = null;
        this.LJJJJ = null;
        ValueAnimator valueAnimator = this.LJJIJIIJIL;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJJIJ;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.LJJJJZ = BizStatus.UNKNOW.getValue();
        this.LJJJLIIL = 11;
        int i = 0;
        this.LJJJLL = false;
        this.LJJJZ = false;
        TextSwitcher textSwitcher = this.LJJJIL;
        if (textSwitcher != null) {
            textSwitcher.setCurrentText("");
        }
        TextSwitcher textSwitcher2 = this.LJIIZILJ;
        if (textSwitcher2 != null) {
            textSwitcher2.setCurrentText("");
        }
        ViewGroup viewGroup = this.LJIIL;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        AbstractC1605600rm7.LJII();
        this.LJJJJL.clear();
        Disposable disposable = this.LJJJJJL;
        if (disposable != null) {
            disposable.dispose();
        }
        LottieAnimationView lottieAnimationView = this.LJJIIZI;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        List<TextSwitcher> list = this.LJJJJI;
        if (list != null) {
            for (TextSwitcher textSwitcher3 : list) {
                if (textSwitcher3 != null) {
                    currentView = textSwitcher3.getCurrentView();
                } else {
                    currentView = null;
                }
                if (currentView instanceof TextView) {
                    View currentView3 = textSwitcher3.getCurrentView();
                    Intrinsics.checkNotNull(currentView3, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) currentView3).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
                } else if (textSwitcher3 != null) {
                }
                textSwitcher3.setCurrentText("");
            }
        }
        TextSwitcher textSwitcher4 = this.LJJJIL;
        if (textSwitcher4 != null) {
            currentView2 = textSwitcher4.getCurrentView();
        }
        if ((currentView2 instanceof TextView) && (textView2 = (TextView) currentView2) != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f060919));
        }
        List<View> list2 = this.LJJJJIZL;
        if (list2 != null) {
            for (View view : list2) {
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(view, false);
                }
            }
        }
        List<View> list3 = this.LJJJJJ;
        if (list3 != null) {
            for (View view2 : list3) {
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(view2, false);
                }
            }
        }
        TextSwitcher textSwitcher5 = this.LJIIZILJ;
        if (textSwitcher5 != null && (childCount = textSwitcher5.getChildCount()) >= 0) {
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
        TextView textView3 = this.LJIILLIIL;
        if (textView3 != null) {
            textView3.setText("");
        }
        BizContentType bizContentType = BizContentType.UNKNOW;
        this.LJJII = bizContentType;
        this.LJJIII = bizContentType;
        this.LJJIIJ = bizContentType;
        ((ArrayList) this.LJJ).clear();
        ((ArrayList) this.LJIL).clear();
        ((ArrayList) this.LJJI).clear();
        ((ArrayList) this.LJJIFFI).clear();
    }

    @Override // X.InterfaceC1605390rlm
    public final void onInit() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        LottieAnimationView lottieAnimationView;
        ImageView imageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RelativeLayout relativeLayout;
        StrokeTextView strokeTextView;
        TextSwitcher textSwitcher;
        TextView textView2;
        IRoom room;
        TextSwitcher textSwitcher2;
        TextSwitcher textSwitcher3;
        TextSwitcher textSwitcher4;
        TextSwitcher textSwitcher5;
        TextSwitcher textSwitcher6;
        TextSwitcher textSwitcher7;
        DataCenterCommonFields dataCenterCommonFieldsMiddlewareCommon;
        View view = this.LIZJ;
        TextSwitcher textSwitcher8 = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sjf);
        } else {
            viewGroup = null;
        }
        this.LJIIJJI = viewGroup;
        View view2 = this.LIZJ;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ga6);
        } else {
            viewGroup2 = null;
        }
        this.LJIIL = viewGroup2;
        View view3 = this.LIZIZ;
        if (view3 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.akq);
        } else {
            viewGroup3 = null;
        }
        this.LJIILIIL = viewGroup3;
        View view4 = this.LIZIZ;
        if (view4 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fow);
        } else {
            viewGroup4 = null;
        }
        this.LJIILJJIL = viewGroup4;
        View view5 = this.LIZJ;
        if (view5 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zlm);
        } else {
            lottieAnimationView = null;
        }
        this.LJJIIZI = lottieAnimationView;
        View view6 = this.LIZIZ;
        if (view6 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.lqm);
        } else {
            imageView = null;
        }
        this.LJIILL = imageView;
        View view7 = this.LIZIZ;
        if (view7 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.lq3);
        } else {
            textView = null;
        }
        this.LJIILLIIL = textView;
        View view8 = this.LIZIZ;
        if (view8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.lqi);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJJIJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view9 = this.LIZJ;
        if (view9 != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.sje);
        } else {
            relativeLayout = null;
        }
        this.LJJIIJZLJL = relativeLayout;
        View view10 = this.LIZJ;
        if (view10 != null) {
            strokeTextView = (StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.omj);
        } else {
            strokeTextView = null;
        }
        this.LJJIIZ = strokeTextView;
        View view11 = this.LIZIZ;
        if (view11 != null) {
            textSwitcher = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.lqs);
        } else {
            textSwitcher = null;
        }
        this.LJIIZILJ = textSwitcher;
        View view12 = this.LIZIZ;
        if (view12 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.lqp);
        } else {
            textView2 = null;
        }
        this.LJIJJ = textView2;
        this.LJIJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.lqq);
        this.LJIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.lqr);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0rn8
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
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 1) {
                    if (!this.r.LJIIJ()) {
                        HandlerC1606230rn8 handlerC1606230rn8 = this.r.LJIJJLI;
                        if (handlerC1606230rn8 != null) {
                            handlerC1606230rn8.sendEmptyMessage(2);
                            return;
                        }
                        return;
                    }
                    HandlerC1606230rn8 handlerC1606230rn82 = this.r.LJIJJLI;
                    if (handlerC1606230rn82 != null) {
                        handlerC1606230rn82.sendEmptyMessageDelayed(1, 2000L);
                    }
                    this.r.LJIILL(false);
                    return;
                }
                if (i == 2) {
                    final RoomIndicatorHolder roomIndicatorHolder = this.r;
                    ValueAnimator valueAnimator = roomIndicatorHolder.LJJIJ;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    roomIndicatorHolder.LJJIJ = ValueAnimator.ofFloat(1.0f, 0.0f);
                    final Ref.IntRef intRef = new Ref.IntRef();
                    ValueAnimator valueAnimator2 = roomIndicatorHolder.LJJIJ;
                    if (valueAnimator2 != null) {
                        TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0rn7
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationCancel(animation);
                                RoomIndicatorHolder roomIndicatorHolder2 = roomIndicatorHolder;
                                roomIndicatorHolder2.LJJJLL = false;
                                roomIndicatorHolder2.LJFF();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation, boolean z) {
                                int width;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Ref.IntRef intRef2 = intRef;
                                ViewGroup viewGroup5 = roomIndicatorHolder.LJIIJJI;
                                if (viewGroup5 != null) {
                                    width = viewGroup5.getWidth();
                                } else {
                                    width = 0;
                                }
                                intRef2.element = width;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
                            @Override // android.animation.Animator.AnimatorListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onAnimationEnd(android.animation.Animator r7, boolean r8) {
                                /*
                                    r6 = this;
                                    java.lang.String r0 = "animation"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    r2 = 0
                                    r0.LJJJLL = r2
                                    android.widget.TextSwitcher r1 = r0.LJIIZILJ
                                    if (r1 == 0) goto L13
                                    java.lang.String r0 = ""
                                    r1.setCurrentText(r0)
                                L13:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    android.widget.RelativeLayout r1 = r0.LJJIIJZLJL
                                    r0 = 1065353216(0x3f800000, float:1.0)
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder.LJIIZILJ(r0, r1)
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    android.view.View r0 = r0.LJJIJIL
                                    if (r0 == 0) goto L25
                                    r0.setVisibility(r2)
                                L25:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    com.ss.ugc.live.sdk.message.data.IMessage r1 = r0.LJII
                                    boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.IRoomIndicatorMessage
                                    if (r0 == 0) goto Lb6
                                    com.bytedance.android.live.base.model.message.IRoomIndicatorMessage r1 = (com.bytedance.android.live.base.model.message.IRoomIndicatorMessage) r1
                                    r5 = 1
                                    if (r1 == 0) goto Lb6
                                    java.lang.Long r1 = r1.c
                                    com.bytedance.android.live.room.incentiveinfo.model.BizStatus r0 = com.bytedance.android.live.room.incentiveinfo.model.BizStatus.NEW_ORDER
                                    long r3 = r0.getValue()
                                    if (r1 == 0) goto Lb6
                                    long r1 = r1.longValue()
                                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                                    if (r0 != 0) goto Lb6
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    com.bytedance.android.live.room.incentiveinfo.model.BizContentType r0 = r0.LJJII
                                    int[] r1 = X.C1606300rnF.LIZ
                                    int r0 = r0.ordinal()
                                    r1 = r1[r0]
                                    if (r1 == r5) goto Lac
                                    r0 = 2
                                    if (r1 == r0) goto La2
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    android.widget.ImageView r1 = r0.LJIILL
                                    java.util.List<android.view.View> r0 = r0.LJJJJIZL
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder.LJIILJJIL(r1, r0)
                                L5e:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r5 = r1
                                    long r3 = r5.LJJJJLI
                                    r1 = 0
                                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                                    if (r0 <= 0) goto L9a
                                    android.view.ViewGroup r1 = r5.LJIILJJIL
                                    java.util.List<android.view.View> r0 = r5.LJJJJJ
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder.LJIILJJIL(r1, r0)
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r3 = r1
                                    long r1 = r3.LJJJJLI
                                    int r0 = (int) r1
                                    r3.LJIIJJI(r0)
                                L77:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    boolean r0 = r0.LJIIJ()
                                    if (r0 == 0) goto L85
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    r0.LJIIL()
                                L84:
                                    return
                                L85:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    r0.LJFF()
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    android.widget.RelativeLayout r0 = r0.LJJIIJZLJL
                                    if (r0 == 0) goto L84
                                    android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                                    if (r1 == 0) goto L84
                                    r0 = -2
                                    r1.width = r0
                                    return
                                L9a:
                                    android.widget.TextSwitcher r1 = r5.LJJJIL
                                    java.util.List<android.view.View> r0 = r5.LJJJJJ
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder.LJIILJJIL(r1, r0)
                                    goto L77
                                La2:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    android.widget.TextView r1 = r0.LJIILLIIL
                                    java.util.List<android.view.View> r0 = r0.LJJJJIZL
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder.LJIILJJIL(r1, r0)
                                    goto L5e
                                Lac:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    android.widget.ImageView r1 = r0.LJIILL
                                    java.util.List<android.view.View> r0 = r0.LJJJJIZL
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder.LJIILJJIL(r1, r0)
                                    goto L5e
                                Lb6:
                                    com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder r0 = r1
                                    r0.LJIIIIZZ()
                                    goto L77
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1606220rn7.onAnimationEnd(android.animation.Animator, boolean):void");
                            }
                        });
                        valueAnimator2.addUpdateListener(new AUListenerS170S0300000_32(valueAnimator2, roomIndicatorHolder, intRef, 2));
                        valueAnimator2.setDuration(200L);
                        valueAnimator2.start();
                    }
                    ValueAnimator valueAnimator3 = roomIndicatorHolder.LJJIJIIJIL;
                    if (valueAnimator3 != null) {
                        valueAnimator3.cancel();
                    }
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f")));
                    roomIndicatorHolder.LJJIJIIJIL = valueAnimatorOfObject;
                    if (valueAnimatorOfObject != null) {
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0rnK
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                RoomIndicatorHolder.LJIJ(roomIndicatorHolder.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation, boolean z) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                RoomIndicatorHolder.LJIJ(roomIndicatorHolder.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ff356f"));
                            }
                        });
                        valueAnimatorOfObject.addUpdateListener(new AUListenerS225S0200000_32(valueAnimatorOfObject, roomIndicatorHolder, 12));
                        valueAnimatorOfObject.setDuration(200L);
                    }
                    ValueAnimator valueAnimator4 = roomIndicatorHolder.LJJIJIIJIL;
                    if (valueAnimator4 == null) {
                        return;
                    }
                    valueAnimator4.start();
                    return;
                }
                if (i != 3) {
                    return;
                }
                RoomIndicatorHolder roomIndicatorHolder2 = this.r;
                if (roomIndicatorHolder2.LJJJLL) {
                    return;
                }
                roomIndicatorHolder2.LJIIL();
            }
        };
        QmiHandler.setName2(transmitHandler, "RoomIndicatorHolder_onInit");
        this.LJIJJLI = (HandlerC1606230rn8) transmitHandler;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null && (dataCenterCommonFieldsMiddlewareCommon = DataCenterMiddlewareExKt.middlewareCommon(dataCenter)) != null) {
            room = dataCenterCommonFieldsMiddlewareCommon.getRoom();
        } else {
            room = null;
        }
        this.LJJJJLL = room;
        View view13 = this.LIZIZ;
        if (view13 != null) {
            textSwitcher2 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.tqw);
        } else {
            textSwitcher2 = null;
        }
        this.LJJJI = textSwitcher2;
        View view14 = this.LIZIZ;
        if (view14 != null) {
            textSwitcher3 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id.bz__res_0x7f0a110c);
        } else {
            textSwitcher3 = null;
        }
        this.LJJIJL = textSwitcher3;
        View view15 = this.LIZIZ;
        if (view15 != null) {
            textSwitcher4 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.fsq);
        } else {
            textSwitcher4 = null;
        }
        this.LJJIJLIJ = textSwitcher4;
        View view16 = this.LIZIZ;
        if (view16 != null) {
            textSwitcher5 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view16, R.id.kwa);
        } else {
            textSwitcher5 = null;
        }
        this.LJJIL = textSwitcher5;
        View view17 = this.LIZIZ;
        if (view17 != null) {
            textSwitcher6 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view17, R.id._0g__res_0x7f0aac8c);
        } else {
            textSwitcher6 = null;
        }
        this.LJJIZ = textSwitcher6;
        View view18 = this.LIZIZ;
        if (view18 != null) {
            textSwitcher7 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id._48b_res_0x7f0aca16);
        } else {
            textSwitcher7 = null;
        }
        this.LJJJ = textSwitcher7;
        View view19 = this.LIZIZ;
        if (view19 != null) {
            textSwitcher8 = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view19, R.id.lt_);
        }
        this.LJJJIL = textSwitcher8;
        this.LJJJJI = CollectionsKt__CollectionsKt.mutableListOf(this.LJJIJL, this.LJJIJLIJ, this.LJJIL, this.LJJIZ, this.LJJJ, this.LJJJI);
        this.LJJJJIZL = CollectionsKt__CollectionsKt.mutableListOf(this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ);
        this.LJJJJJ = CollectionsKt__CollectionsKt.mutableListOf(this.LJIILJJIL, this.LJIJJ, this.LJIJI, this.LJJJIL);
        ViewGroup viewGroup5 = this.LJIILIIL;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS67S0100000_30(this, 47));
        }
        LJIILLIIL();
    }

    public final void LJIIJJI(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.LJIILJJIL;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 8 && (viewGroup = this.LJIILJJIL) != null) {
            viewGroup.setVisibility(0);
        }
        TextSwitcher textSwitcher = this.LJJJIL;
        if (textSwitcher != null && textSwitcher.getVisibility() == 0) {
            TextSwitcher textSwitcher2 = this.LJJJIL;
            if (textSwitcher2 != null) {
                textSwitcher2.setVisibility(8);
            }
            TextSwitcher textSwitcher3 = this.LJJJIL;
            if (textSwitcher3 != null) {
                textSwitcher3.setCurrentText("");
            }
        }
        if (!TextUtils.equals("+", this.LJJJJ)) {
            TextSwitcher textSwitcher4 = this.LJJJI;
            if (textSwitcher4 != null) {
                textSwitcher4.setText("+");
            }
            this.LJJJJ = "+";
        }
        LJIJJ(this.LJJIJL, i, 1);
        LJIJJ(this.LJJIJLIJ, i, 10);
        LJIJJ(this.LJJIL, i, 100);
        LJIJJ(this.LJJIZ, i, 1000);
        LJIJJ(this.LJJJ, i, 10000);
        this.LJJJJZI = i;
    }

    public final void LJIILL(boolean z) {
        BizContentType bizContentType = this.LJJIII;
        int[] iArr = C1606280rnD.LIZ;
        int i = iArr[bizContentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                ALogger.i("RoomIndicatorHolder", "first line ----- illegal new order data type");
            } else {
                LJIILJJIL(this.LJIJ, this.LJJJJIZL);
                LJIIIZ(this.LJIJ, (IImageModel) ((ArrayList) this.LJJ).remove(0));
            }
        } else {
            LJIILJJIL(this.LJIIZILJ, this.LJJJJIZL);
            String str = (String) ((ArrayList) this.LJIL).remove(0);
            if (z) {
                TextSwitcher textSwitcher = this.LJIIZILJ;
                if (textSwitcher != null) {
                    textSwitcher.setCurrentText(str);
                }
            } else {
                TextSwitcher textSwitcher2 = this.LJIIZILJ;
                if (textSwitcher2 != null) {
                    textSwitcher2.setText(str);
                }
            }
        }
        int i2 = iArr[this.LJJIIJ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                ALogger.i("RoomIndicatorHolder", "second line ----- illegal new order data type");
                return;
            }
            LJIILJJIL(this.LJIJI, this.LJJJJJ);
            LJIIIZ(this.LJIJI, (IImageModel) ((ArrayList) this.LJJIFFI).remove(0));
            return;
        }
        LJIILJJIL(this.LJIJJ, this.LJJJJJ);
        String str2 = (String) ((ArrayList) this.LJJI).remove(0);
        TextView textView = this.LJIJJ;
        if (textView == null) {
            return;
        }
        textView.setText(str2);
    }

    @Override // X.InterfaceC1605390rlm
    public final void LIZJ(C1605160rlP c1605160rlP) {
        IMessage iMessage;
        IRoomIndicatorMessage iRoomIndicatorMessage;
        Long l;
        boolean zBooleanValue;
        long value;
        long value2;
        boolean z;
        TextView textView;
        View currentView;
        long value3;
        long value4;
        Boolean bool;
        View currentView2 = null;
        if (c1605160rlP != null) {
            iMessage = c1605160rlP.LIZIZ;
        } else {
            iMessage = null;
        }
        this.LJII = iMessage;
        if (iMessage instanceof IRoomIndicatorMessage) {
            iRoomIndicatorMessage = (IRoomIndicatorMessage) iMessage;
        } else {
            iRoomIndicatorMessage = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process holder binding, status: ");
        if (iRoomIndicatorMessage != null) {
            l = iRoomIndicatorMessage.c;
        } else {
            l = null;
        }
        sb.append(l);
        sb.append(", curStatus: ");
        sb.append(this.LJJJJZ);
        sb.append(", showStatus: ");
        sb.append(this.LJJJLIIL);
        ALogger.d("RoomIndicatorHolder", StringBuilderCache.release(sb));
        if (iRoomIndicatorMessage == null) {
            return;
        }
        if (c1605160rlP != null && (bool = c1605160rlP.LIZJ) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LJFF = zBooleanValue;
        Long l2 = iRoomIndicatorMessage.c;
        BizStatus bizStatus = BizStatus.START;
        long value5 = bizStatus.getValue();
        if (l2 != null && l2.longValue() == value5 && this.LJJJJZ != bizStatus.getValue()) {
            if (this.LJJJLIIL == 11 && !this.LJJJLZIJ) {
                Long l3 = iRoomIndicatorMessage.c;
                if (l3 != null) {
                    value4 = l3.longValue();
                } else {
                    value4 = BizStatus.UNKNOW.getValue();
                }
                this.LJJJJZ = value4;
                ALogger.i("RoomIndicatorHolder", "show first start");
                this.LJJJLZIJ = true;
                ValueAnimator valueAnimator = this.LJJIJIIJIL;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.LJJIJ;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.LJJJJL.clear();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.LJJIJ = valueAnimatorOfFloat;
                if (valueAnimatorOfFloat != null) {
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rnA
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ViewGroup viewGroup = this.a.LJIIL;
                            if (viewGroup != null) {
                                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                                layoutParams.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(52);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation, boolean z2) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ViewGroup viewGroup = this.a.LJIIL;
                            if (viewGroup != null) {
                                viewGroup.setVisibility(0);
                            }
                            this.a.getClass();
                            AbstractC1605600rm7.LJII();
                            this.a.LJIIIIZZ();
                            RoomIndicatorHolder.LJIIZILJ(0.0f, this.a.LJIILIIL);
                            RoomIndicatorHolder.LJIJ(this.a.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                        }
                    });
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0200000_20(valueAnimatorOfFloat, this, 1));
                    if (!this.LJFF) {
                        valueAnimatorOfFloat.setDuration(0L);
                    } else {
                        valueAnimatorOfFloat.setDuration(500L);
                    }
                }
                ValueAnimator valueAnimator3 = this.LJJIJ;
                if (valueAnimator3 != null) {
                    valueAnimator3.start();
                }
                LJIILIIL();
                return;
            }
            if (this.LJJJJZ != BizStatus.END.getValue() || this.LJJJZ) {
                return;
            }
            Long l4 = iRoomIndicatorMessage.c;
            if (l4 != null) {
                value3 = l4.longValue();
            } else {
                value3 = BizStatus.UNKNOW.getValue();
            }
            this.LJJJJZ = value3;
            ALogger.i("RoomIndicatorHolder", "show start after end");
            LJIILIIL();
            return;
        }
        Long l5 = iRoomIndicatorMessage.c;
        BizStatus bizStatus2 = BizStatus.END;
        long value6 = bizStatus2.getValue();
        if (l5 != null && l5.longValue() == value6 && this.LJJJJZ != bizStatus2.getValue() && this.LJJJLIIL == 10) {
            Long l6 = iRoomIndicatorMessage.c;
            if (l6 != null) {
                value2 = l6.longValue();
            } else {
                value2 = BizStatus.UNKNOW.getValue();
            }
            this.LJJJJZ = value2;
            this.LJJJJLI = 0L;
            this.LJJJLL = false;
            ALogger.i("RoomIndicatorHolder", "show end");
            LJI(1);
            Disposable disposable = this.LJJJJJL;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJJJJL.clear();
            LottieAnimationView lottieAnimationView = this.LJJIIZI;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.LJJIIZI;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
            ViewGroup viewGroup = this.LJIILJJIL;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                List<TextSwitcher> list = this.LJJJJI;
                if (list != null) {
                    for (ViewAnimator viewAnimator : list) {
                        if (viewAnimator != null) {
                            currentView = viewAnimator.getCurrentView();
                        } else {
                            currentView = null;
                        }
                        if (currentView instanceof TextView) {
                            View currentView3 = viewAnimator.getCurrentView();
                            Intrinsics.checkNotNull(currentView3, "null cannot be cast to non-null type android.widget.TextView");
                            ((TextView) currentView3).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e8d));
                        }
                    }
                }
            } else {
                TextSwitcher textSwitcher = this.LJJJIL;
                if (textSwitcher != null && textSwitcher.getVisibility() == 0) {
                    TextSwitcher textSwitcher2 = this.LJJJIL;
                    if (textSwitcher2 != null) {
                        currentView2 = textSwitcher2.getCurrentView();
                    }
                    if ((currentView2 instanceof TextView) && (textView = (TextView) currentView2) != null) {
                        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e8d));
                    }
                }
            }
            CompositeDisposable compositeDisposable = this.LJJJJL;
            Observable observableJust = Observable.just(this);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Observable observableDelay = observableJust.delay(5000L, timeUnit);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableDelay.compose(new C945080aal());
            AConsumerS119S0100000_32 aConsumerS119S0100000_32 = new AConsumerS119S0100000_32(this, 70);
            AConsumerS173S0000000_2 aConsumerS173S0000000_2 = RxUtil.LIZIZ;
            compositeDisposable.add(observableCompose.subscribe(aConsumerS119S0100000_32, aConsumerS173S0000000_2));
            this.LJJJJL.add(Observable.just(this).delay(9000L, timeUnit).compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 71), aConsumerS173S0000000_2));
            return;
        }
        Long l7 = iRoomIndicatorMessage.c;
        long value7 = BizStatus.UPDATE.getValue();
        if (l7 != null && l7.longValue() == value7 && this.LJJJJZ != bizStatus2.getValue() && this.LJJJLIIL == 10) {
            Long l8 = iRoomIndicatorMessage.c;
            if (l8 != null) {
                value = l8.longValue();
            } else {
                value = BizStatus.UNKNOW.getValue();
            }
            this.LJJJJZ = value;
            if (this.LJJJLL) {
                return;
            }
            ALogger.i("RoomIndicatorHolder", "show update");
            LJIIIIZZ();
            return;
        }
        Long l9 = iRoomIndicatorMessage.c;
        BizStatus bizStatus3 = BizStatus.NEW_ORDER;
        long value8 = bizStatus3.getValue();
        if (l9 == null || l9.longValue() != value8 || this.LJJJJZ == bizStatus2.getValue() || this.LJJJLIIL != 10) {
            return;
        }
        this.LJJJJZ = bizStatus3.getValue();
        LJIIIIZZ();
        if (!LJIIJ() || this.LJJJLL) {
            return;
        }
        ALogger.i("RoomIndicatorHolder", "show new order");
        LJIIL();
    }

    public static void LJIIZILJ(float f, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LJIIZILJ(f, viewGroup.getChildAt(i));
            }
            return;
        }
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public static void LJIILJJIL(View view, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                if (Intrinsics.areEqual(view2, view)) {
                    if (view2 != null) {
                        if (view2.getVisibility() != 0) {
                            UtilityKotlinExtentionsKt.LJJIFFI(view2, true);
                        }
                    }
                }
                if (!Intrinsics.areEqual(view2, view) && view2 != null && view2.getVisibility() != 8) {
                    UtilityKotlinExtentionsKt.LJJIFFI(view2, false);
                }
            }
        }
    }

    public final void LJIIIZ(ImageView imageView, IImageModel iImageModel) {
        int iLJIIJ;
        if (iImageModel != null) {
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int iLJIIJ2 = -2;
                if (layoutParams != null) {
                    if (iImageModel.getWidth() > 0) {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getWidth());
                    } else {
                        iLJIIJ = -2;
                    }
                    layoutParams.width = iLJIIJ;
                    if (iImageModel.getHeight() > 0) {
                        iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(iImageModel.getHeight());
                    }
                    layoutParams.height = iLJIIJ2;
                }
                if (imageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                }
            }
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS906S0100000_22(imageView, 128), 68), new AConsumerS119S0100000_32((Function1) new ALambdaS888S0100000_4(imageView, 36), 68));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJ.add(disposableSubscribe);
        }
    }

    public static void LJIJ(ViewGroup viewGroup, int i, int i2) {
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

    public final void LJIJJ(TextSwitcher textSwitcher, int i, int i2) {
        if (textSwitcher != null) {
            int i3 = this.LJJJJZI;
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
    public RoomIndicatorHolder(DataCenter dataCenter, View itemView, int i, View parentView, Integer num) {
        super(dataCenter, itemView, parentView);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIIIZ = num;
        this.LJIIJ = i;
        this.LJIL = new ArrayList();
        this.LJJ = new ArrayList();
        this.LJJI = new ArrayList();
        this.LJJIFFI = new ArrayList();
        BizContentType bizContentType = BizContentType.UNKNOW;
        this.LJJII = bizContentType;
        this.LJJIII = bizContentType;
        this.LJJIIJ = bizContentType;
        this.LJJJJL = new CompositeDisposable();
        this.LJJJJZ = BizStatus.UNKNOW.getValue();
        this.LJJJJZI = -1;
        this.LJJJLIIL = 11;
    }
}
