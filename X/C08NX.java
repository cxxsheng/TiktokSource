package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.08NX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08NX extends FrameLayout {
    public C08NY a;
    public TextView b;
    public final int c;
    public int d;
    public int e;
    public final int f;
    public boolean g;

    public void setDistributeClickListener(C08NY c08ny) {
        this.a = c08ny;
    }

    public void setDistributeCouponButtonAlpha(float f) {
        this.b.setAlpha(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.ECHostDistributeCouponStatusLayout", "com_bytedance_android_livesdk_livecommerce_view_ECHostDistributeCouponStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C08NX(Context context) {
        super(context);
        this.c = -2146035677;
        this.d = -1;
        this.e = R.drawable.__res_0x7f0819a0;
        this.f = R.drawable.__res_0x7f0818d3;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060aac);
        this.e = R.drawable.__res_0x7f0819a0;
        TextView textView = new TextView(context);
        this.b = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-1, -1));
        this.b.setTextSize(1, 13.0f);
        this.b.setGravity(17);
        addView(this.b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS42S0100000_4(this, 610));
    }

    public final void LIZ(String str, boolean z) {
        this.g = true;
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060acb));
        if (z) {
            this.b.setBackgroundResource(this.e);
        } else {
            this.b.setBackgroundResource(this.f);
        }
        this.b.setText(str);
    }
}
