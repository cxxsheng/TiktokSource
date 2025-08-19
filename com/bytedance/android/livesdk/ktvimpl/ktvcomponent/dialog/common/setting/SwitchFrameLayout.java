package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.Switch;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SwitchFrameLayout extends FrameLayout {
    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        List<CharSequence> text;
        CompoundButton compoundButton;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        boolean zIsChecked = false;
        View childAt = getChildAt(0);
        if ((childAt instanceof Switch) && (compoundButton = (CompoundButton) childAt) != null) {
            zIsChecked = compoundButton.isChecked();
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e0b);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119e0a);
        if (!zIsChecked) {
            strLJJIII = strLJJIII2;
        }
        if (accessibilityEvent != null && (text = accessibilityEvent.getText()) != null) {
            text.add(strLJJIII);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.set.SwitchFrameLayout", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_setting_SwitchFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
