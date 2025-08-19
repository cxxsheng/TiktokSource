package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04DR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04DR extends LinearLayout {
    public TextView a;
    public TextView b;
    public ImageView c;
    public View d;

    public final void setPaddingHorizontal(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setPadding(i, textView.getPaddingTop(), i, textView.getPaddingBottom());
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setPadding(i, textView2.getPaddingTop(), i, textView2.getPaddingBottom());
        }
    }

    public final void setPaddingVertical(int i) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setPadding(textView.getPaddingLeft(), i, textView.getPaddingRight(), i);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setPadding(textView2.getPaddingLeft(), i, textView2.getPaddingRight(), i);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.w.ECCouponView", "com_ss_android_ugc_aweme_commerce_sdk_widget_ECCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04DR(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewByAsyncInflater = C1027220cjF.LIZIZ().getViewByAsyncInflater(context, R.layout.__res_0x7f0d0731, this, true);
        viewByAsyncInflater = viewByAsyncInflater == null ? C618600O7z.LIZ(context, R.layout.__res_0x7f0d0731, this, true) : viewByAsyncInflater;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewByAsyncInflater, R.id.drm);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewByAsyncInflater, R.id.drc);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewByAsyncInflater, R.id.dql);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewByAsyncInflater, R.id.drj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewByAsyncInflater, R.id.dpu);
    }
}
