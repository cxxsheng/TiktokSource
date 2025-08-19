package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2142208Kr extends FrameLayout {
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public int e;

    public final int getRuleId() {
        return this.e;
    }

    public final TextView getRuleStatus() {
        return this.d;
    }

    public final TextView getShowMoreText() {
        return this.c;
    }

    public final TextView getSubTitle() {
        return this.b;
    }

    public final TextView getTitle() {
        return this.a;
    }

    public final void setRuleId(int i) {
        this.e = i;
    }

    public final void setRuleStatus(TextView textView) {
        this.d = textView;
    }

    public final void setShowMoreText(TextView textView) {
        this.c = textView;
    }

    public final void setSubTitle(TextView textView) {
        this.b = textView;
    }

    public final void setTitle(TextView textView) {
        this.a = textView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.CompanionApplyItemView", "com_bytedance_android_live_broadcast_view_CompanionApplyItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2142208Kr(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3849, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uvg);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_3_res_0x7f0a9ec7);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wle);
    }
}
