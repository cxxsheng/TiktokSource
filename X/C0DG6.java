package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.CommonGirdleStructV2;
import com.bytedance.android.ec.model.response.anchorv3.CommonGirdleStructV2Slogan;
import com.bytedance.android.ec.model.response.anchorv3.CountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0DG6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DG6 extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener, InterfaceC339800DDr, ByteXGenericLifecycleObserver {
    public Map<Integer, View> a;
    public CommonGirdleStructV2 b;
    public Function1<? super CommonGirdleStructV2, Unit> c;
    public long d;
    public long e;

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resumeCountDown();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            pauseCountDown();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            stopCountDown();
        }
    }

    public final int hashCode() {
        return super.hashCode();
    }

    private final int getLayout() {
        if (C0DCA.LJIJ()) {
            return R.layout.__res_0x7f0d0dd6;
        }
        return R.layout.__res_0x7f0d0dd5;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pauseCountDown() {
        ActivityCountDownTimer.Companion.getInstance().pauseCountDown();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resumeCountDown() {
        ActivityCountDownTimer.Companion.getInstance().resumeCountDown();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopCountDown() {
        ActivityCountDownTimer.Companion.getInstance().stopCountDown();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0j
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
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        final CommonGirdleStructV2 commonGirdleStructV2;
        ActivityCountDownTimer.Companion companion = ActivityCountDownTimer.Companion;
        ActivityCountDownTimer companion2 = companion.getInstance();
        companion2.setListenerStartNum(companion2.getListenerStartNum() - 1);
        if (companion.getInstance().getListenerStartNum() == 0 && (commonGirdleStructV2 = this.b) != null) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0DGJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1<? super CommonGirdleStructV2, Unit> function1 = this.a.c;
                    if (function1 != null) {
                        function1.invoke(commonGirdleStructV2);
                    }
                }
            }, 1000L);
        }
    }

    public final void setOnActivityChangeListener(Function1<? super CommonGirdleStructV2, Unit> onActivityChangeListener) {
        Intrinsics.checkNotNullParameter(onActivityChangeListener, "onActivityChangeListener");
        this.c = onActivityChangeListener;
    }

    @Subscribe
    public final void onActivityCountDownStopEvent(C0DJJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        stopCountDown();
        EventBusWrapper.unregister(this);
    }

    public final View LIZ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.InFlowActivityLayout", "com_bytedance_android_shopping_inflow_view_InFlowActivityLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DG6(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion companion = ShoppingAsyncCacheInflater.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            companion.get(context2).getView(getLayout(), this, true);
        } else {
            ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            companion2.get(context3).getView(getLayout(), this, true);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() instanceof LifecycleOwner) {
                    Object context4 = this.a.getContext();
                    Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) context4).getLifecycle().addObserver(this.a);
                }
            }
        });
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, false);
        if (countDown.getDay() > 0) {
            LIZ(R.id.fpj).setVisibility(0);
            ((TextView) LIZ(R.id._13h_res_0x7f0ab664)).setText(countDown.getDayString());
        }
        ((TextView) LIZ(R.id._2f0_res_0x7f0ab8f9)).setText(countDown.getHourString());
        ((TextView) LIZ(R.id._2o3_res_0x7f0aba6b)).setText(countDown.getMinuteString());
        ((TextView) LIZ(R.id._29a_res_0x7f0abd9e)).setText(countDown.getSecondString());
        LIZ(R.id.pq8).setVisibility(0);
    }

    public final void LIZIZ(CommonGirdleStructV2 commonGirdleStructV2) {
        CommonGirdleStructV2Slogan slogan;
        CommonGirdleStructV2 commonGirdleStructV22;
        CommonGirdleStructV2Slogan slogan2;
        String text;
        CommonGirdleStructV2Slogan slogan3;
        CommonGirdleStructV2Slogan slogan4;
        ECUrlModel pic;
        CountDown countdown;
        ECUrlModel bgPic;
        ECUrlModel namePic;
        GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.esk);
        GenericDraweeView genericDraweeView2 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.esj);
        GenericDraweeView genericDraweeView3 = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.esl);
        this.b = commonGirdleStructV2;
        if (commonGirdleStructV2 != null && (namePic = commonGirdleStructV2.getNamePic()) != null) {
            ViewGroup.LayoutParams layoutParams = genericDraweeView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(namePic.getWidth()));
                layoutParams.height = C357840Dtj.LIZIZ(Integer.valueOf(namePic.getHeight()));
            }
            Intrinsics.checkNotNull(genericDraweeView);
            ImageHelper.LIZIZ(genericDraweeView, namePic, C0DGL.LIZ(), null, null, null, null);
        }
        CommonGirdleStructV2 commonGirdleStructV23 = this.b;
        if (commonGirdleStructV23 != null && (bgPic = commonGirdleStructV23.getBgPic()) != null) {
            Intrinsics.checkNotNull(genericDraweeView2);
            ImageHelper.LIZIZ(genericDraweeView2, bgPic, C0DGL.LIZ(), null, null, null, null);
        }
        CommonGirdleStructV2 commonGirdleStructV24 = this.b;
        CountDown countdown2 = null;
        if (commonGirdleStructV24 != null) {
            countdown2 = commonGirdleStructV24.getCountdown();
        }
        if (countdown2 != null) {
            CommonGirdleStructV2 commonGirdleStructV25 = this.b;
            if (commonGirdleStructV25 != null && (countdown = commonGirdleStructV25.getCountdown()) != null && countdown.getServerTime() < countdown.getEndTime()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pq8).setVisibility(0);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long endTime = countdown.getEndTime();
                EventBusWrapper.register(this);
                this.d = jCurrentTimeMillis;
                this.e = endTime;
                ActivityCountDownTimer.Companion.getInstance().startCountDown(this.d, this.e, this, null);
                return;
            }
            return;
        }
        CommonGirdleStructV2 commonGirdleStructV26 = this.b;
        if (commonGirdleStructV26 != null && (slogan3 = commonGirdleStructV26.getSlogan()) != null && slogan3.getPic() != null) {
            CommonGirdleStructV2 commonGirdleStructV27 = this.b;
            if (commonGirdleStructV27 == null || (slogan4 = commonGirdleStructV27.getSlogan()) == null || (pic = slogan4.getPic()) == null) {
                return;
            }
            genericDraweeView3.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = genericDraweeView3.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = C357840Dtj.LIZIZ(Integer.valueOf(pic.getWidth()));
                layoutParams2.height = C357840Dtj.LIZIZ(Integer.valueOf(pic.getHeight()));
            }
            Intrinsics.checkNotNull(genericDraweeView3);
            ImageHelper.LIZIZ(genericDraweeView3, pic, C0DGL.LIZ(), null, null, null, null);
            return;
        }
        CommonGirdleStructV2 commonGirdleStructV28 = this.b;
        if (commonGirdleStructV28 == null || (slogan = commonGirdleStructV28.getSlogan()) == null || slogan.getText() == null || (commonGirdleStructV22 = this.b) == null || (slogan2 = commonGirdleStructV22.getSlogan()) == null || (text = slogan2.getText()) == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.esm);
        textView.setVisibility(0);
        textView.setText(text);
    }
}
