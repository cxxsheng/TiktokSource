package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0WQ3, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0WQ3 extends FrameLayout {
    public View a;
    public TextView b;
    public TextView c;
    public C0WQ2 d;

    public abstract TextView LIZ(View view);

    public abstract TextView LIZIZ(View view);

    public TextView getBindCouponTextView() {
        return this.b;
    }

    public void setBindCouponClickListener(C0WQ2 c0wq2) {
        this.d = c0wq2;
    }

    public void setBindNotice(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.v.ECHostNoCouponLayout", "com_bytedance_android_livesdk_livecommerce_view_ECHostNoCouponLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C0WQ3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ScrollView scrollView = new ScrollView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollView, new FrameLayout.LayoutParams(-1, -1));
        scrollView.setFillViewport(true);
        addView(scrollView);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d0e02, scrollView);
        this.a = viewInflate;
        this.b = LIZIZ(viewInflate);
        this.c = LIZ(this.a);
        TextView textView = this.b;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS57S0100000_20(this, 203));
        }
    }
}
