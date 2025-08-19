package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.03zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C1069103zy extends DmtTextView {
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.CompatTextView", "com_ss_android_ugc_aweme_views_CompatTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1069103zy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LJIL(context, attributeSet);
    }

    public final void LJIL(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403f4, R.attr.__res_0x7f04040e, R.attr.__res_0x7f040432, R.attr.__res_0x7f04043f});
            setCompoundDrawablesRelativeWithIntrinsicBounds(typedArrayObtainStyledAttributes.getDrawable(0), typedArrayObtainStyledAttributes.getDrawable(3), typedArrayObtainStyledAttributes.getDrawable(1), typedArrayObtainStyledAttributes.getDrawable(2));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public C1069103zy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        LJIL(context, attributeSet);
    }
}
