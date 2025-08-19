package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.046m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C10861046m extends AbstractC10862046n {

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f1150m;
    public ImageView n;
    public TextView o;

    @Override // X.AbstractC10862046n
    public int getRightLayoutId() {
        return R.layout.__res_0x7f0d4406;
    }

    public View getRightLayout() {
        return this.f1150m;
    }

    @Override // X.AbstractC10862046n
    public TextView getTxtRight() {
        return this.o;
    }

    @Override // X.AbstractC10862046n
    public void setRightTxt(String str) {
        super.setRightTxt(str);
        this.o.setText(this.a);
    }

    @Override // X.AbstractC10862046n
    public final void LIZIZ(Context context) throws Throwable {
        super.LIZIZ(context);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.iv_right_icon);
        this.f1150m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.right_layout);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.tv_right_text);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.iv_notify_dot);
    }

    @Override // X.AbstractC10862046n, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.set.SettingItem", "com_bytedance_ies_dmt_ui_widget_setting_SettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C10861046m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // X.AbstractC10862046n
    public final void LIZ(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040590, R.attr.__res_0x7f040594, R.attr.__res_0x7f040595, R.attr.__res_0x7f040647});
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.n.setVisibility(8);
        }
        this.o.setText(this.a);
        if (C1485705ky.LIZIZ(context)) {
            i = R.drawable.__res_0x7f0873c5;
        } else {
            i = R.drawable.__res_0x7f0873c6;
        }
        Drawable drawable = getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(0, i));
        if (drawable != null) {
            this.n.setImageDrawable(drawable);
        }
        this.o.setTextColor(this.l);
        typedArrayObtainStyledAttributes.recycle();
    }

    public C10861046m(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
