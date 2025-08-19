package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo;

import X.C0XNL;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboBottomAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class ComboBottomAnimationView extends FrameLayout {
    public Map<Integer, View> a;
    public Disposable b;
    public boolean c;
    public boolean d;
    public boolean e;
    public float f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.com123.ComboBottomAnimationView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_combo_ComboBottomAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(long j) {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        this.b = ObservableCompat.LIZ(0L, j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 228), 100), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(114), 100), new Action() { // from class: X.0ZSc
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    public final void LIZIZ(int i) {
        final View viewLIZ;
        if (i < 188) {
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            this.c = false;
            this.d = false;
            this.e = false;
            ViewGroup viewGroup = (ViewGroup) LIZ(R.id.d81);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            View viewLIZ2 = LIZ(R.id.d80);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(4);
            }
            View viewLIZ3 = LIZ(R.id.d80);
            if (viewLIZ3 != null) {
                viewLIZ3.setTranslationY(0.0f);
                return;
            }
            return;
        }
        if (i < 521) {
            if (!this.e && (viewLIZ = LIZ(R.id.d80)) != null) {
                TimonTransmit.android_view_View_post(viewLIZ, new Runnable() { // from class: X.0ZSa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ComboBottomAnimationView comboBottomAnimationView = this.a;
                        comboBottomAnimationView.e = true;
                        comboBottomAnimationView.f = viewLIZ.getHeight();
                        viewLIZ.setTranslationY(this.a.f);
                        viewLIZ.setVisibility(0);
                    }
                });
            }
            float f = this.f;
            float f2 = f - (((i - 188) / 332) * f);
            View viewLIZ4 = LIZ(R.id.d80);
            if (viewLIZ4 != null) {
                viewLIZ4.setTranslationY(f2);
            }
        }
        if (!this.c) {
            if (i >= 520) {
                this.c = true;
                LIZJ(PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        if (this.d || i < 1314) {
            return;
        }
        this.d = true;
        LIZJ(2000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboBottomAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d380c, this);
    }
}
