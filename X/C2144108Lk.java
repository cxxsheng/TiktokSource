package X;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.08Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2144108Lk extends FrameLayout implements IColorChangeListener {
    public int a;

    public C2144108Lk() {
        throw null;
    }

    public String getTextString() {
        return "";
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DmtIconButton", "com_bytedance_ies_dmt_ui_widget_DmtIconButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        if (this.a != i) {
            this.a = i;
            if (ButtonStyle.SOLID == null) {
                if (i == 0) {
                    setBackgroundResource(R.drawable.__res_0x7f0873ad);
                } else {
                    setBackgroundResource(R.drawable.__res_0x7f080181);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06241f);
                throw null;
            }
            if (i == 0) {
                setBackgroundResource(R.drawable.__res_0x7f0873ac);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06246f);
                throw null;
            }
            setBackgroundResource(R.drawable.__res_0x7f080180);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0600b1);
            throw null;
        }
    }
}
