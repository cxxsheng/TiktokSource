package X;

import Y.AUListenerS215S0200000_14;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.BigCardTitleView$playLottie$1$sub$1;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS127S0110000_14;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0N5J, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5J extends RelativeLayout {
    public final SimpleDraweeView a;
    public boolean b;
    public final AppCompatTextView c;
    public final SimpleDraweeView d;
    public final LottieAnimationView e;
    public C0N5K f;
    public ChannelVO g;
    public C590830Mze h;
    public C0N5N i;
    public BigCardTitleView$playLottie$1$sub$1 j;

    public final void LJ() {
        if (this.b) {
            C5643021u.LIZIZ(new ALambdaS190S1100000_14(this, "popup", 20));
        }
    }

    public final String getClickStorageKey() {
        String componentId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel_activity_animation_");
        ChannelVO channelVO = this.g;
        String str = null;
        if (channelVO != null) {
            componentId = channelVO.getComponentId();
        } else {
            componentId = null;
        }
        sb.append(componentId);
        sb.append('_');
        C590830Mze c590830Mze = this.h;
        if (c590830Mze != null) {
            str = c590830Mze.d;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0N4J c0n4jLIZJ = ECHybrid.INSTANCE.LIZJ();
        long j = 0;
        if (c0n4jLIZJ != null) {
            j = c0n4jLIZJ.getLong(getClickStorageKey(), 0L);
        }
        boolean z = false;
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jCurrentTimeMillis);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j);
            if (calendar.get(1) == calendar2.get(1)) {
                if (calendar.get(6) == calendar2.get(6)) {
                    z = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.uti.UtilsKt", "isSameDay", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        return !z;
    }

    public final void LIZJ(int i) {
        String str;
        if (this.f != null) {
            if (i >= 0) {
                str = "product";
            } else {
                str = "icon";
            }
            C5643021u.LIZIZ(new ALambdaS190S1100000_14(this, str, 20));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.ite3.big13", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_itemview_BigCardTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N5J(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.a = simpleDraweeView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setVisibility(8);
        appCompatTextView.setTextAlignment(4);
        appCompatTextView.setGravity(17);
        this.c = appCompatTextView;
        SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(context);
        simpleDraweeView2.setVisibility(8);
        this.d = simpleDraweeView2;
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        lottieAnimationView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(lottieAnimationView, "com.bytedance.android.shopping.mall.homepage.card.headercard.channel.itemview.BigCardTitleView.<init>()");
        lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0N5F
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C591990N3q.LIZIZ, "BigCardTitleView onAnimationRepeat");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C591990N3q.LIZIZ, "BigCardTitleView onAnimationStart");
                C0N5J c0n5j = this.a;
                c0n5j.getClass();
                ECHybridExtensionsKt.LIZIZ(new ALambdaS127S0110000_14(true, c0n5j, 2));
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                ECMallFeed eCMallFeed;
                InterfaceC586110Ms2 interfaceC586110Ms2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0N5J c0n5j = this.a;
                c0n5j.getClass();
                ECHybridExtensionsKt.LIZIZ(new ALambdaS127S0110000_14(false, c0n5j, 2));
                C590830Mze c590830Mze = this.a.h;
                if (c590830Mze != null && (eCMallFeed = c590830Mze.b) != null && (interfaceC586110Ms2 = eCMallFeed.LIZIZ) != null) {
                    interfaceC586110Ms2.fT("channelTitleLottieHidden", null);
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C591990N3q.LIZIZ, "BigCardTitleView onAnimationCancel");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ECMallFeed eCMallFeed;
                InterfaceC586110Ms2 interfaceC586110Ms2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0N5J c0n5j = this.a;
                c0n5j.getClass();
                ECHybridExtensionsKt.LIZIZ(new ALambdaS127S0110000_14(false, c0n5j, 2));
                C590830Mze c590830Mze = this.a.h;
                if (c590830Mze != null && (eCMallFeed = c590830Mze.b) != null && (interfaceC586110Ms2 = eCMallFeed.LIZIZ) != null) {
                    interfaceC586110Ms2.fT("channelTitleLottieHidden", null);
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C591990N3q.LIZIZ, "BigCardTitleView onAnimationEnd");
            }
        });
        lottieAnimationView.addAnimatorUpdateListener(new AUListenerS215S0200000_14(lottieAnimationView, this, 1));
        this.e = lottieAnimationView;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ECDensityUtil.LIZJ(36, context2, true), ECDensityUtil.LIZJ(36, getContext(), true));
        layoutParams.addRule(10);
        layoutParams.topMargin = ECDensityUtil.LIZJ(9, getContext(), true);
        layoutParams.addRule(14);
        addView(lottieAnimationView, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ECDensityUtil.LIZJ(64, getContext(), true), ECDensityUtil.LIZJ(40, getContext(), true));
        layoutParams2.addRule(3, lottieAnimationView.getId());
        layoutParams2.addRule(14);
        addView(simpleDraweeView2, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(8, lottieAnimationView.getId());
        layoutParams3.addRule(6, lottieAnimationView.getId());
        layoutParams3.addRule(5, lottieAnimationView.getId());
        layoutParams3.addRule(7, lottieAnimationView.getId());
        addView(appCompatTextView, layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(ECDensityUtil.LIZJ(64, getContext(), true), ECDensityUtil.LIZJ(80, getContext(), true));
        layoutParams4.addRule(13);
        addView(simpleDraweeView, layoutParams4);
    }

    public final void LIZLLL(Boolean bool, boolean z, boolean z2) {
        if (z && Intrinsics.areEqual(bool, Boolean.FALSE) && z2 && this.f != null) {
            C5643021u.LIZIZ(new ALambdaS845S0100000_14(this, 289));
        }
    }

    public final void LIZ(ChannelVO channelVO, C590830Mze cardContext, C0N5N action) {
        String titleImgUrl;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.g = channelVO;
        this.h = cardContext;
        this.i = action;
        C0N5K couponAnimation = null;
        this.f = null;
        if (channelVO != null) {
            titleImgUrl = channelVO.getTitleImgUrl();
        } else {
            titleImgUrl = null;
        }
        ECHybridExtensionsKt.LIZIZ(new ALambdaS127S0110000_14(false, this, 2));
        if (titleImgUrl != null && titleImgUrl.length() != 0) {
            C585190MqY.LIZJ(this.a, titleImgUrl, cardContext.k);
        }
        if (channelVO != null) {
            couponAnimation = channelVO.getCouponAnimation();
        }
        if (!cardContext.h && couponAnimation != null) {
            String str = couponAnimation.LIZLLL;
            if (str.length() > 0) {
                try {
                    if (LIZIZ()) {
                        this.e.setVisibility(0);
                        this.d.setVisibility(0);
                        this.c.setVisibility(4);
                        this.f = couponAnimation;
                        String str2 = couponAnimation.LJ;
                        C590830Mze c590830Mze = this.h;
                        if (str2.length() > 0 && c590830Mze != null) {
                            C585190MqY.LIZJ(this.d, str2, c590830Mze.k);
                        }
                        LJFF(this.c, String.valueOf(couponAnimation.LIZ), couponAnimation.LIZIZ);
                        LottieAnimationView lottieAnimationView = this.e;
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.setImageAssetsFolder("mall/animation/channel");
                        lottieAnimationView.setAnimationFromUrl(str);
                        int i = (int) couponAnimation.LJFF.LIZ;
                        if (i > 1) {
                            lottieAnimationView.setRepeatCount(i - 1);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.ite3.big13", "bicou1ani", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    if (!HybridAppInfoService.INSTANCE.isLocalTest()) {
                        ECHybridExtensionsKt.LIZIZ(new ALambdaS127S0110000_14(false, this, 2));
                        return;
                    }
                    throw new RuntimeException("BigCardTitleView#bindCouponAnimation", e);
                }
            }
        }
    }

    public final void LJFF(AppCompatTextView appCompatTextView, String str, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Typeface fontSync;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (str.length() == 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, spannableStringBuilder.length(), 17);
        if (str.length() >= 3) {
            spannableStringBuilder.append((CharSequence) "\n");
        }
        spannableStringBuilder.append((CharSequence) "元");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), 0, spannableStringBuilder.length(), 17);
        if (i > 1) {
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                Context context = getContext();
                eCDensityUtil.getClass();
                marginLayoutParams2.leftMargin = ECDensityUtil.LIZJ(2, context, true);
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.leftMargin = 0;
            }
        }
        appCompatTextView.setText(spannableStringBuilder);
        IECFontService iECFontServiceLIZ = ECHybrid.INSTANCE.LIZ();
        if (iECFontServiceLIZ != null && (fontSync = iECFontServiceLIZ.getFontSync("DouyinNumberABC", 400, false)) != null) {
            appCompatTextView.setTypeface(fontSync);
        }
    }
}
