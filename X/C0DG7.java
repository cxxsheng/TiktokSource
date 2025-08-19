package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

/* renamed from: X.0DG7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DG7 extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener, InterfaceC339800DDr, ByteXGenericLifecycleObserver {
    public Map<Integer, View> a;
    public C0DGD b;
    public Function1<? super C0DGD, Unit> c;
    public long d;
    public long e;

    private final int getLayout() {
        return R.layout.__res_0x7f0d0dd4;
    }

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
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0m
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
        final C0DGD c0dgd;
        ActivityCountDownTimer.Companion companion = ActivityCountDownTimer.Companion;
        ActivityCountDownTimer companion2 = companion.getInstance();
        companion2.setListenerStartNum(companion2.getListenerStartNum() - 1);
        if (companion.getInstance().getListenerStartNum() == 0 && (c0dgd = this.b) != null) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0DGK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1<? super C0DGD, Unit> function1 = this.a.c;
                    if (function1 != null) {
                        function1.invoke(c0dgd);
                    }
                }
            }, 1000L);
        }
    }

    public final void setOnActivityChangeListener(Function1<? super C0DGD, Unit> onActivityChangeListener) {
        Intrinsics.checkNotNullParameter(onActivityChangeListener, "onActivityChangeListener");
        this.c = onActivityChangeListener;
    }

    @Subscribe
    public final void onActivityCountDownStopEvent(C0DJJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        stopCountDown();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DG7(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        companion.get(context2).getView(getLayout(), this, true);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() instanceof LifecycleOwner) {
                    Object context3 = this.a.getContext();
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) context3).getLifecycle().addObserver(this.a);
                }
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.gridleview.ImmerseInFlowGirdleView", "com_bytedance_android_shopping_feed_fullproductinflow_view_gridleview_ImmerseInFlowGirdleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
}
