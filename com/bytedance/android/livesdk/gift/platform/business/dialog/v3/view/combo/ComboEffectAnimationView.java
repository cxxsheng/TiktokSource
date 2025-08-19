package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo;

import X.C0XNL;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ComboEffectAnimationView extends FrameLayout {
    public int a;
    public Disposable b;

    public final int getCombo() {
        return this.a;
    }

    public final Disposable getDisposable() {
        return this.b;
    }

    public final void setCombo(int i) {
        this.a = i;
    }

    public final void setDisposable(Disposable disposable) {
        this.b = disposable;
    }

    public final void LIZ(int i) {
        this.a = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 1315) {
                    LIZIZ(1000L);
                    return;
                }
                return;
            }
            LIZIZ(2000L);
            return;
        }
        Disposable disposable = this.b;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.com123.ComboEffectAnimationView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_combo_ComboEffectAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(long j) {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.b = ObservableCompat.LIZ(0L, j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 229), 101), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(115), 101), new Action() { // from class: X.0ZSZ
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboEffectAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
