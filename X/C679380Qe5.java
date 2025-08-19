package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qe5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679380Qe5 extends ConstraintLayout {
    public TextView a;
    public TextView b;
    public SwitchCompat c;

    public final TextView getHintTextView() {
        return this.b;
    }

    public final SwitchCompat getSwitch() {
        return this.c;
    }

    public final TextView getTitleTextView() {
        return this.a;
    }

    public final boolean D1() {
        SwitchCompat switchCompat = this.c;
        if (switchCompat != null) {
            return switchCompat.isChecked();
        }
        return false;
    }

    public final void setHintTextView(TextView textView) {
        this.b = textView;
    }

    public final void setSwitch(SwitchCompat switchCompat) {
        this.c = switchCompat;
    }

    public final void setTitleTextView(TextView textView) {
        this.a = textView;
    }

    public final void setSwitchCheck(boolean z) {
        SwitchCompat switchCompat = this.c;
        if (switchCompat != null) {
            switchCompat.setChecked(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C679380Qe5(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R.layout.__res_0x7f0d1645, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7e);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7f);
        this.c = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f7d);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.IMSwitchItemView", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_IMSwitchItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
