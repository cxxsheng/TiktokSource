package com.bytedance.android.live.room.api.view;

import X.C0BOU;
import X.C0XNL;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1926407Zr;
import X.C945080aal;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SimpleIndicatorTextSwitcher2 extends TextSwitcher {
    public C0BOU a;
    public final ArrayList<C1926407Zr> b;
    public int c;
    public Disposable d;
    public int e;

    public final int getCurrentIndex() {
        return this.c;
    }

    public final int getMeasureMaxWidth() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable = this.d;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Animation inAnimation = getInAnimation();
        if (inAnimation != null) {
            inAnimation.cancel();
        }
        Animation outAnimation = getOutAnimation();
        if (outAnimation != null) {
            outAnimation.cancel();
        }
        super.onDetachedFromWindow();
    }

    public final void setCurrentIndex(int i) {
        this.c = i;
    }

    public final void setMeasureMaxWidth(int i) {
        this.e = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.api.v.SimpleIndicatorTextSwitcher2", "com_bytedance_android_live_room_api_view_SimpleIndicatorTextSwitcher2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SimpleIndicatorTextSwitcher2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new C0BOU();
        this.b = new ArrayList<>();
        this.e = -1;
        setInAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_text_in));
        setOutAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_text_out));
    }

    public final void LIZ(long j, List list, Function1 callback) {
        Object next;
        final String str;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b.clear();
        this.b.addAll(list);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int length = ((C1926407Zr) next).LIZ.length();
                do {
                    Object next2 = it.next();
                    int length2 = ((C1926407Zr) next2).LIZ.length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        }
        C1926407Zr c1926407Zr = (C1926407Zr) next;
        if (c1926407Zr == null || (str = c1926407Zr.LIZ) == null) {
            str = "";
        }
        setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0BOT
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                TextView textView = new TextView(this.LIZ.getContext());
                String str2 = str;
                SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2 = this.LIZ;
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setSingleLine();
                textView.setText(str2);
                simpleIndicatorTextSwitcher2.a.getClass();
                textView.setTextSize(1, 13.0f);
                simpleIndicatorTextSwitcher2.a.getClass();
                textView.setTextColor(-1);
                textView.setGravity(simpleIndicatorTextSwitcher2.a.LIZ);
                textView.setIncludeFontPadding(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(simpleIndicatorTextSwitcher2, 79));
                return textView;
            }
        });
        measure(0, 0);
        this.e = getMeasuredWidth();
        UtilityKotlinExtentionsKt.LJIJI(this);
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(0L, j, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableLIZIZ.compose(new C945080aal());
        Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
        if (this.b.size() == 1) {
            observableCompose = observableCompose.take(1L);
            Intrinsics.checkNotNullExpressionValue(observableCompose, "take(...)");
        }
        this.d = observableCompose.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS476S0200000_3(this, (SimpleIndicatorTextSwitcher2) callback, (Function1<? super Integer, Unit>) 11), 292), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(77), 292));
    }
}
