package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04A0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04A0 extends RelativeLayout {
    public Map<Integer, View> a;

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        LIZ(R.id._0n2_res_0x7f0aad9a).setBackgroundColor(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sol.v.TitleBarLayout", "com_ss_android_ugc_aweme_live_soloktv_view_TitleBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04A0(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2240, this, true);
        View viewLIZ = LIZ(R.id.back_btn);
        viewLIZ.setEnabled(false);
        viewLIZ.setVisibility(8);
        View viewLIZ2 = LIZ(R.id.x1q);
        viewLIZ2.setEnabled(false);
        viewLIZ2.setVisibility(8);
        View viewLIZ3 = LIZ(R.id.ibs);
        viewLIZ3.setEnabled(false);
        viewLIZ3.setVisibility(8);
        View viewLIZ4 = LIZ(R.id.muf);
        viewLIZ4.setEnabled(false);
        viewLIZ4.setVisibility(8);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        LIZ(R.id._0n2_res_0x7f0aad9a).setAlpha(f);
        ((DmtTextView) LIZ(R.id.title)).setAlpha(f * f * f);
        if (LIZ(R.id.muf).isEnabled()) {
            LIZ(R.id.muf).setAlpha(1 - f);
            if (LIZ(R.id.muf).getAlpha() < 1.0E-6f) {
                ((ImageView) LIZ(R.id.muf)).setVisibility(8);
            } else {
                ((ImageView) LIZ(R.id.muf)).setVisibility(0);
            }
        }
    }
}
