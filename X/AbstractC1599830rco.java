package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.ComboInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1599830rco extends ConstraintLayout {
    public InterfaceC1599910rcw a;

    public abstract void D1(C1599860rcr c1599860rcr);

    public void E1(CombinedText nextCombo, C1604330rk4 onComboListener) {
        Intrinsics.checkNotNullParameter(nextCombo, "nextCombo");
        Intrinsics.checkNotNullParameter(onComboListener, "onComboListener");
    }

    public boolean H1(C1604370rk8 onComboListener) {
        Intrinsics.checkNotNullParameter(onComboListener, "onComboListener");
        return false;
    }

    public abstract void I1(int i, int i2);

    public ComboInfo getComboInfo() {
        return null;
    }

    public abstract void setTextSize(float f);

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.enterAnim.BaseWindScreenAnimEnterTrayView", "com_bytedance_android_livesdk_interactivity_common_enterAnim_BaseWindScreenAnimEnterTrayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1599830rco(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
