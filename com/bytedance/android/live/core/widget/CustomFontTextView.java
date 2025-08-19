package com.bytedance.android.live.core.widget;

import X.C0XNL;
import X.InterfaceC1322470kPS;
import Y.AConsumerS115S0100000_28;
import Y.AConsumerS186S0000000_28;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.Disposable;

/* loaded from: classes22.dex */
public class CustomFontTextView extends LiveTextView {
    public static final /* synthetic */ int d = 0;
    public Disposable c;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            InterfaceC1322470kPS interfaceC1322470kPS = LiveTextView.a;
            if (interfaceC1322470kPS != null) {
                this.c = interfaceC1322470kPS.get().subscribe(new AConsumerS115S0100000_28(this, 5), new AConsumerS186S0000000_28(1));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.w.cus33", "hfon", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("font_text_view", th);
        }
    }

    @Override // com.bytedance.android.live.core.widget.LiveTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.cus33", "com_bytedance_android_live_core_widget_CustomFontTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CustomFontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
