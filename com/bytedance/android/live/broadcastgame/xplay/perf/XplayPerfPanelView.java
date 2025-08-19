package com.bytedance.android.live.broadcastgame.xplay.perf;

import X.C0XNL;
import X.C1637570sbg;
import X.C904040ZRv;
import X.C945080aal;
import Y.AConsumerS109S0100000_22;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class XplayPerfPanelView extends FrameLayout {
    public static final C904040ZRv j = new C904040ZRv(0);
    public Disposable a;
    public Disposable b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public int i;

    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setPerformancePanelVisible(false);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.per1.XplayPerfPanelView", "com_bytedance_android_live_broadcastgame_xplay_perf_XplayPerfPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPerformancePanelVisible(boolean z) {
        if (z && getVisibility() == 0) {
            return;
        }
        int i = 0;
        if (z) {
            setVisibility(0);
            Observable<Long> observableInterval = Observable.interval(0L, 5L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.a = observableInterval.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 77), 4));
            return;
        }
        this.i = 0;
        do {
            i++;
        } while (i < 6);
        setVisibility(8);
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        Disposable disposable2 = this.b;
        if (disposable2 == null) {
            return;
        }
        disposable2.dispose();
    }

    public static String LIZ(XplayPerfPanelView xplayPerfPanelView, float f, int i) {
        xplayPerfPanelView.getClass();
        float f2 = f / i;
        return String.valueOf(((int) ((f2 * r1) + 0.5f)) / ((float) Math.pow(10.0f, 2)));
    }
}
