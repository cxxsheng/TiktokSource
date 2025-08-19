package com.bytedance.android.livesdk.chatroom.widget;

import X.C0XNL;
import X.C1829106zG;
import X.C1829906zO;
import X.C2359291HGy;
import X.CountDownTimerC1829206zH;
import X.CountDownTimerC1829306zI;
import X.InterfaceC1830106zQ;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes34.dex */
public class CountDownView extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public Animation a;
    public TextView b;
    public TextView c;
    public InterfaceC1830106zQ d;
    public int e;
    public boolean f;
    public Disposable g;

    public final void LIZIZ() {
        if (C1829906zO.LIZ.getValue().booleanValue()) {
            LIZJ(false);
            return;
        }
        CountDownTimerC1829306zI countDownTimerC1829306zI = new CountDownTimerC1829306zI(this, this.e);
        CallbackContextCarrier.captureAndSet(countDownTimerC1829306zI);
        countDownTimerC1829306zI.start();
    }

    public final void LIZLLL() {
        if (C1829906zO.LIZ.getValue().booleanValue()) {
            LIZJ(true);
            return;
        }
        CountDownTimerC1829206zH countDownTimerC1829206zH = new CountDownTimerC1829206zH(this, this.e, Long.valueOf(System.currentTimeMillis()));
        LIZ("livesdk_live_room_countdown_loading_duration", String.valueOf(System.currentTimeMillis() - LivePluginProperties.CURRENT_PREVIEW_START_LIVE_BUTTON_CLICK_TIME.LIZ().longValue()));
        CallbackContextCarrier.captureAndSet(countDownTimerC1829206zH);
        countDownTimerC1829206zH.start();
    }

    public void setCountDownListener(InterfaceC1830106zQ interfaceC1830106zQ) {
        this.d = interfaceC1830106zQ;
    }

    public void setNeedAccessibility(boolean z) {
        this.f = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.CountDownView", "com_bytedance_android_livesdk_chatroom_widget_CountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z) {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        setFocusableInTouchMode(true);
        LiveAccessibilityHelper.LJIILIIL(this);
        final long j = this.e / 1000;
        Observable.interval(0L, 1000L, TimeUnit.MILLISECONDS).take(j - 1).map(new Function() { // from class: X.06zP
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return Long.valueOf((j - ((Long) obj).longValue()) - 1);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C1829106zG(this, j, this, z, lValueOf));
        if (z) {
            LIZ("livesdk_live_room_countdown_loading_duration", String.valueOf(System.currentTimeMillis() - LivePluginProperties.CURRENT_PREVIEW_START_LIVE_BUTTON_CLICK_TIME.LIZ().longValue()));
        }
    }

    public void setSubText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.c == null) {
            TextView textView = new TextView(getContext());
            this.c = textView;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061e17));
            this.c.setTextSize(1, 15.0f);
            this.c.setGravity(17);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
            addView(this.c, layoutParams);
        }
        this.c.setVisibility(0);
        this.c.setText(str);
    }

    public static void LIZ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("duration", str2);
        C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
    }

    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04044a}, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getInteger(0, ReportExperiment.REPORT_RANDOM_MAX);
        typedArrayObtainStyledAttributes.recycle();
        Context context2 = getContext();
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061e17));
        this.b.setTextSize(1, 60.0f);
        this.b.setGravity(17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.b, layoutParams);
        setFocusable(true);
        setClickable(true);
        this.a = AnimationUtils.loadAnimation(context2, R.anim.ttlive_count_down);
    }
}
