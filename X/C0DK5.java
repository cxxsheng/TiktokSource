package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.CouponCountDownTimer;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0DK5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DK5 extends C340860DHt implements SecKillCountDownTimer.CountDownTimerListener, ByteXGenericLifecycleObserver {
    public final ECDraweeView c;
    public final TextView d;
    public final TextView e;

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
        TextView textView = this.e;
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(companion.getString(context, R.string.__res_0x7f1127e3, new Object[0]));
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
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0g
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
        ECLogService.INSTANCE.tag("CouponDivertHeaderView").d("stopCountDown");
    }

    @Subscribe
    public final void onCountDownStopEvent(C0DJJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        stopCountDown();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C340860DHt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.cou24.HeaderNodeViewStyleCouponDivert", "com_bytedance_android_shopping_feed_resourcecard_view_coupon_divert_HeaderNodeViewStyleCouponDivert_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DK5(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d34, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkv), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kjx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS20S0200000_7(context, this, 1));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0h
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

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        if (j > 0) {
            UICountDown.Companion companion = UICountDown.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UICountDown countDown = companion.getCountDown(context, j, false);
            TextView textView = this.e;
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(companion2.getString(context2, R.string.__res_0x7f1127e4, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString(), countDown.getTenSecondString()));
        }
    }

    @Override // X.C340860DHt
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        String strLIZLLL;
        ECUrlModel eCUrlModelLIZIZ;
        C0DKC headerNode;
        C341470DKc c341470DKcLJ;
        long jLongValue;
        C341470DKc c341470DKcLJ2;
        Long lLIZ;
        C0DKB c0dkbLJFF;
        C0DKA c0dkaLIZJ;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        super.LIZ(anchorInflowFeedItem);
        TextView textView = this.d;
        C0DKC headerNode2 = getHeaderNode();
        if (headerNode2 != null && (c0dkaLIZJ = headerNode2.LIZJ()) != null) {
            strLIZLLL = c0dkaLIZJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        textView.setText(strLIZLLL);
        ECDraweeView eCDraweeView = this.c;
        C0DKC headerNode3 = getHeaderNode();
        if (headerNode3 != null && (c0dkbLJFF = headerNode3.LJFF()) != null) {
            eCUrlModelLIZIZ = c0dkbLJFF.LIZIZ();
        } else {
            eCUrlModelLIZIZ = null;
        }
        ImageHelper.LIZIZ(eCDraweeView, eCUrlModelLIZIZ, null, null, null, null, null);
        C0DKC headerNode4 = getHeaderNode();
        if (headerNode4 != null && headerNode4.LJ() != null && (headerNode = getHeaderNode()) != null && (c341470DKcLJ = headerNode.LJ()) != null && C0DKE.LIZ(c341470DKcLJ)) {
            this.e.setVisibility(0);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            C0DKC headerNode5 = getHeaderNode();
            if (headerNode5 != null && (c341470DKcLJ2 = headerNode5.LJ()) != null && (lLIZ = c341470DKcLJ2.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            EventBusWrapper.register(this);
            Lazy<CouponCountDownTimer> lazy = CouponCountDownTimer.LIZJ;
            C0DKP.LIZ().LIZ(jCurrentTimeMillis, jLongValue, this, TimeUnit.SECONDS.toMillis(1L) / 10);
            ECLogService.INSTANCE.tag("CouponDivertHeaderView").d("startCountDown");
            return;
        }
        this.e.setVisibility(4);
    }
}
