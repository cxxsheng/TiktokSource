package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.CouponCountDownTimer;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0DK4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DK4 extends C0DK1 implements SecKillCountDownTimer.CountDownTimerListener, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int d = 0;
    public Map<Integer, View> a;
    public volatile boolean b;
    public C0DE8 c;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            stopCountDown();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            resumeCountDown();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            pauseCountDown();
        }
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        LIZJ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pauseCountDown() {
        Lazy<CouponCountDownTimer> lazy = CouponCountDownTimer.LIZJ;
        SecKillCountDownTimer secKillCountDownTimer = C0DKP.LIZ().LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.pause();
        }
        ECLogService.INSTANCE.tag("CouponCountDownTimer").d("pauseCountDown");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resumeCountDown() {
        Lazy<CouponCountDownTimer> lazy = CouponCountDownTimer.LIZJ;
        SecKillCountDownTimer secKillCountDownTimer = C0DKP.LIZ().LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.resume();
        }
        ECLogService.INSTANCE.tag("CouponCountDownTimer").d("resumeCountDown");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopCountDown() {
        Lazy<CouponCountDownTimer> lazy = CouponCountDownTimer.LIZJ;
        C0DKP.LIZ().LIZIZ();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() instanceof LifecycleOwner) {
                    Object context = this.a.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) context).getLifecycle().removeObserver(this.a);
                }
            }
        });
        ECLogService.INSTANCE.tag("CouponDivertCouponView").d("stopCountDown");
    }

    public final void LIZJ() {
        C0DHV c0dhvLJIIIIZZ;
        C0DK3 c0dk3LIZLLL;
        ECUrlModel eCUrlModelLJI;
        if (!this.b) {
            C0DE8 c0de8 = this.c;
            if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dk3LIZLLL = c0dhvLJIIIIZZ.LIZLLL()) != null && (eCUrlModelLJI = c0dk3LIZLLL.LJI()) != null) {
                ECFrescoHelper.bindImage((GenericDraweeView) LIZIZ(R.id.gpf), eCUrlModelLJI);
            }
            LIZIZ(R.id.l___res_0x7f0a52d6).setVisibility(8);
            TextView textView = (TextView) LIZIZ(R.id._2zx_res_0x7f0abc20);
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(companion.getColor(context, R.color.__res_0x7f060b04));
            TextView textView2 = (TextView) LIZIZ(R.id._2z__res_0x7f0abc2f);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setTextColor(companion.getColor(context2, R.color.__res_0x7f060b04));
            TextView textView3 = (TextView) LIZIZ(R.id._3gl_res_0x7f0abf61);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setTextColor(companion.getColor(context3, R.color.__res_0x7f060b04));
            TextView textView4 = (TextView) LIZIZ(R.id._2zy_res_0x7f0abc21);
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView4.setTextColor(companion.getColor(context4, R.color.__res_0x7f060b04));
            LIZIZ(R.id._1_q_res_0x7f0ab785).setVisibility(0);
            this.b = true;
        }
    }

    @Subscribe
    public final void onCountDownStopEvent(C0DJJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        stopCountDown();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DK4(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d15, this, true);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj = context;
                if (obj instanceof LifecycleOwner) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) obj).getLifecycle().addObserver(this);
                }
            }
        });
    }

    public final View LIZIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0DK1, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.cou24.CouponNodeViewStyleCouponDivert", "com_bytedance_android_shopping_feed_resourcecard_view_coupon_divert_CouponNodeViewStyleCouponDivert_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        if (j > 0) {
            UICountDown.Companion companion = UICountDown.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UICountDown countDown = companion.getCountDown(context, j, false);
            ((TextView) LIZIZ(R.id._2f0_res_0x7f0ab8f9)).setText(countDown.getHourString());
            ((TextView) LIZIZ(R.id._2o3_res_0x7f0aba6b)).setText(countDown.getMinuteString());
            TextView textView = (TextView) LIZIZ(R.id._29a_res_0x7f0abd9e);
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(companion2.getString(context2, R.string.__res_0x7f1127e5, countDown.getSecondString(), countDown.getTenSecondString()));
        }
    }

    @Override // X.C0DK1
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        C0DK3 c0dk3LIZLLL;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null && (c0dk3LIZLLL = c0dhvLJIIIIZZ.LIZLLL()) != null) {
            this.c = anchorInflowFeedItem;
            C0DHV c0dhvLJIIIIZZ2 = anchorInflowFeedItem.LJIIIIZZ();
            C0DCO c0dcoLJIIJJI = null;
            if (c0dhvLJIIIIZZ2 != null) {
                c0dcoLJIIJJI = c0dhvLJIIIIZZ2.LJIIJJI();
            }
            if (c0dk3LIZLLL.LIZIZ() == 8) {
                C341470DKc c341470DKcLJIIJ = c0dk3LIZLLL.LJIIJ();
                long jLongValue = 0;
                if (c341470DKcLJIIJ != null && (lLIZ = c341470DKcLJIIJ.LIZ()) != null && lLIZ.longValue() - (System.currentTimeMillis() / 1000) <= 0) {
                    LIZJ();
                } else {
                    ECFrescoHelper.bindImage((GenericDraweeView) LIZIZ(R.id.gpf), c0dk3LIZLLL.LIZJ());
                }
                Long lLJIIIIZZ = c0dk3LIZLLL.LJIIIIZZ();
                if (lLJIIIIZZ != null) {
                    long jLongValue2 = lLJIIIIZZ.longValue();
                    TextView textView = (TextView) LIZIZ(R.id._2zx_res_0x7f0abc20);
                    if (textView != null) {
                        textView.setText(String.valueOf(jLongValue2 / 100));
                    }
                }
                String strLJFF = c0dk3LIZLLL.LJFF();
                if (strLJFF != null) {
                    ((TextView) LIZIZ(R.id._3gl_res_0x7f0abf61)).setText(strLJFF);
                }
                String strLJIIIZ = c0dk3LIZLLL.LJIIIZ();
                if (strLJIIIZ != null) {
                    ((TextView) LIZIZ(R.id._2zy_res_0x7f0abc21)).setText(strLJIIIZ);
                }
                float screenWidth = (ScreenUtils.getScreenWidth(getContext()) - (DimensUtilKt.getDp(12) * 2)) - (DimensUtilKt.getDp(10) * 2);
                float f = 331;
                float dp = ((25.0f * screenWidth) / f) + DimensUtilKt.getDp(10);
                float dp2 = ((86.0f * screenWidth) / f) + DimensUtilKt.getDp(10);
                float dp3 = ((12.0f * screenWidth) / f) + DimensUtilKt.getDp(10);
                float dp4 = ((screenWidth * 20.0f) / f) + DimensUtilKt.getDp(10);
                ViewGroup.LayoutParams layoutParams = LIZIZ(R.id.l64).getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams4.leftMargin = (int) dp;
                }
                ViewGroup.LayoutParams layoutParams2 = LIZIZ(R.id.pei).getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams3.leftMargin = (int) dp2;
                }
                ViewGroup.LayoutParams layoutParams3 = LIZIZ(R.id.l___res_0x7f0a52d6).getLayoutParams();
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams2.rightMargin = (int) dp3;
                }
                ViewGroup.LayoutParams layoutParams4 = LIZIZ(R.id._1_q_res_0x7f0ab785).getLayoutParams();
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams.rightMargin = (int) dp4;
                }
                if (c0dk3LIZLLL.LJIIJ() != null && C0DKE.LIZ(c0dk3LIZLLL.LJIIJ())) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    Long lLIZ2 = c0dk3LIZLLL.LJIIJ().LIZ();
                    if (lLIZ2 != null) {
                        jLongValue = lLIZ2.longValue();
                    }
                    EventBusWrapper.register(this);
                    Lazy<CouponCountDownTimer> lazy = CouponCountDownTimer.LIZJ;
                    C0DKP.LIZ().LIZ(jCurrentTimeMillis, jLongValue, this, TimeUnit.SECONDS.toMillis(1L) / 10);
                    ECLogService.INSTANCE.tag("CouponDivertCouponView").d("startCountDown");
                    ExtensionsKt.visible(LIZIZ(R.id.l___res_0x7f0a52d6));
                } else {
                    ExtensionsKt.gone(LIZIZ(R.id.l___res_0x7f0a52d6));
                }
                if (c0dcoLJIIJJI != null) {
                    setBackgroundResource(R.drawable.__res_0x7f0810fe);
                    setPadding(0, DimensUtilKt.getDp(8), 0, 0);
                } else {
                    setPadding(0, 0, 0, DimensUtilKt.getDp(8));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS20S0200000_7(this, anchorInflowFeedItem, 0));
            }
        }
    }
}
