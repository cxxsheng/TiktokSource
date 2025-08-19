package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0lag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367870lag extends RelativeLayout {
    public TextView a;
    public TextView b;
    public float c;
    public RunnableC1367880lah d;
    public final RunnableC1367890lai e;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public void setTextSize(float f) {
        this.a.setTextSize(f);
        this.b.setTextSize(f);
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
                CatcherTrace.reportThrowable(e, "c.b.cre.fi.v.w.FilterIndicator", "com_bytedance_creativex_filter_view_widget_FilterIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1367870lag(Context context) {
        super(context, null, 0);
        this.e = new RunnableC1367890lai(this);
        RelativeLayout.inflate(getContext(), R.layout.__res_0x7f0d3725, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iss);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xk8);
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.b.setVisibility(0);
        this.a.setVisibility(0);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.a;
        if (textView != null && this.b != null) {
            this.c = textView.getX() - this.b.getX();
        }
        RunnableC1367880lah runnableC1367880lah = this.d;
        if (runnableC1367880lah != null) {
            runnableC1367880lah.run();
            this.d = null;
        }
    }
}
