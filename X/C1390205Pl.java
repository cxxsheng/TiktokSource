package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1390205Pl extends FrameLayout {
    public Long a;
    public Long b;
    public Integer c;
    public Integer d;
    public final View e;

    public final Long getMDeductAmount() {
        return this.b;
    }

    public final Integer getMGiftLimit() {
        return this.d;
    }

    public final Long getMRebateAmount() {
        return this.a;
    }

    public final Integer getMRebateLimit() {
        return this.c;
    }

    public final View getView() {
        long jLongValue;
        Long l = this.a;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vke).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vke)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119288, String.valueOf(this.a)));
        }
        Long l2 = this.b;
        if (l2 != null && l2.longValue() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vkf).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vkf)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119287, String.valueOf(this.b), LiveCoinConfigUtils.INSTANCE.getCurrency()));
        }
        View rebateToastView = this.e;
        Intrinsics.checkNotNullExpressionValue(rebateToastView, "rebateToastView");
        return rebateToastView;
    }

    public final View getView2() {
        Long l = this.a;
        if (l != null && l.longValue() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vke).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vke)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119288, String.valueOf(this.a)));
            Long l2 = this.a;
            Integer num = this.d;
            Integer num2 = this.c;
            if (l2 != null && num != null && num2 != null) {
                int iIntValue = num2.intValue();
                int iIntValue2 = num.intValue();
                long jLongValue = l2.longValue();
                if (iIntValue2 > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vkf).setVisibility(0);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.vkf)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119287, String.valueOf((jLongValue / iIntValue2) * iIntValue), LiveCoinConfigUtils.INSTANCE.getCurrency()));
                }
            }
        }
        View rebateToastView = this.e;
        Intrinsics.checkNotNullExpressionValue(rebateToastView, "rebateToastView");
        return rebateToastView;
    }

    public final void setMDeductAmount(Long l) {
        this.b = l;
    }

    public final void setMGiftLimit(Integer num) {
        this.d = num;
    }

    public final void setMRebateAmount(Long l) {
        this.a = l;
    }

    public final void setMRebateLimit(Integer num) {
        this.c = num;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.v.RechargeRebateToastView", "com_bytedance_android_live_recharge_view_RechargeRebateToastView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1390205Pl(Long l, Long l2, Integer num, Integer num2, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 0L;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d40ab, (ViewGroup) null);
        this.a = l;
        this.b = l2;
        this.c = num;
        this.d = num2;
    }
}
