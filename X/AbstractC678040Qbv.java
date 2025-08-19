package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0Qbv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC678040Qbv extends ConstraintLayout {
    public AbstractC678040Qbv() {
        this(null, null, 7, 0);
    }

    public AbstractC678040Qbv(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public abstract void D1(C1832960xgp c1832960xgp, String str, Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> function3, Function1<? super String, String> function1, Function0<String> function0);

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingView", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC678040Qbv(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public AbstractC678040Qbv(Context context, AttributeSet attributeSet, int i, int i2) {
        super((i & 1) != 0 ? null : context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
