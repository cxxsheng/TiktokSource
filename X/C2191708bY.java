package X;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.statusview.ButtonStyle;
import defpackage.v2;

/* renamed from: X.08bY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2191708bY extends FrameLayout implements InterfaceC1327940kYH {
    public int a;

    public C2191708bY() {
        throw null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.sta92.AVIconButton", "com_ss_android_ugc_tools_view_widget_statusview_AVIconButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1327940kYH
    public final void onColorModeChange(int i) {
        if (this.a != i) {
            this.a = i;
            if (ButtonStyle.SOLID == null) {
                if (i == 0) {
                    setBackgroundResource(R.drawable.__res_0x7f085eef);
                } else {
                    setBackgroundResource(R.drawable.__res_0x7f085eee);
                }
                ResourcesCompat.getColor(getContext().getResources(), R.color.__res_0x7f061b73, null);
                throw null;
            }
            if (i == 0) {
                setBackgroundResource(R.drawable.__res_0x7f085ef1);
                ResourcesCompat.getColor(getContext().getResources(), R.color.__res_0x7f061bab, null);
                throw null;
            }
            setBackgroundResource(R.drawable.__res_0x7f085eeb);
            ResourcesCompat.getColor(getContext().getResources(), R.color.__res_0x7f061baa, null);
            throw null;
        }
    }
}
