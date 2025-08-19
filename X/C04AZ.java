package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04AZ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AZ extends ConstraintLayout {
    public final TextView a;
    public final View b;
    public final View c;
    public boolean d;
    public final View e;
    public final View f;

    public final boolean getSelectedStatus() {
        return this.d;
    }

    public final void setDotVisibility(boolean z) {
        View view = this.b;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, z);
        }
    }

    public final void setTabName(int i) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(i));
        }
    }

    public final void D1(boolean z) {
        int i;
        TextView textView = this.a;
        if (textView != null) {
            if (z) {
                i = R.color.__res_0x7f061edf;
            } else {
                i = R.color.__res_0x7f061ee0;
            }
            textView.setTextColor(C1621630sBy.LJ(i));
        }
        View view = this.c;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, z);
        }
        this.d = z;
    }

    public final void setTabName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(name);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ava3.lens.LensTabItemView", "com_bytedance_android_live_effect_avadjust_lens_LensTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04AZ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3af1, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_name);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.indicator);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cb8);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dsz);
    }
}
