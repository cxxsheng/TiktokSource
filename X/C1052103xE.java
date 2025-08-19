package X;

import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Set;

/* renamed from: X.03xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1052103xE extends ConstraintLayout {
    public final DuxButton getConfirmBtn() {
        return null;
    }

    public final LinearLayout getFilterGroupContainer() {
        return null;
    }

    public final Set<Object> getFilterGroupViewSet() {
        return null;
    }

    public final DuxButton getResetBtn() {
        return null;
    }

    public final void setMaxSelectCount(int i) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.fil55.DuxFilterPanelView", "com_bytedance_dux_filterpanel_DuxFilterPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
