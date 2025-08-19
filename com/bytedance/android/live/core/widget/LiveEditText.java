package com.bytedance.android.live.core.widget;

import X.C0XNL;
import X.InterfaceC1322470kPS;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes22.dex */
public class LiveEditText extends AppCompatEditText {
    public static InterfaceC1322470kPS a;
    public static boolean b;

    public static void setEnableHostTypeface(boolean z) {
        b = z;
    }

    public static void setFontManager(InterfaceC1322470kPS interfaceC1322470kPS) {
        a = interfaceC1322470kPS;
    }

    public LiveEditText(Context context) {
        this(context, null);
    }

    public final void LIZ(AttributeSet attributeSet) {
        Typeface hostTypeface;
        if (!b || attributeSet == null) {
            return;
        }
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "textStyle", 0);
        InterfaceC1322470kPS interfaceC1322470kPS = a;
        if (interfaceC1322470kPS != null && (hostTypeface = interfaceC1322470kPS.getHostTypeface(attributeIntValue)) != null) {
            setTypeface(hostTypeface);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.LiveEditText", "com_bytedance_android_live_core_widget_LiveEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LIZ(attributeSet);
    }

    public LiveEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
