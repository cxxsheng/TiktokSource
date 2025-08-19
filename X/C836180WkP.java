package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836180WkP extends LinearLayout {
    public final TextView a;
    public final RemoteImageView b;
    public final View c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d26db;
    }

    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public final boolean getEnableClickEffect() {
        return this.g;
    }

    public final boolean getMNeedSetPadding() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final Drawable getRippleMaskDrawable() {
        float fDip2Px;
        if (this.e == 0) {
            return null;
        }
        float fDip2Px2 = 0.0f;
        if (this.d == 0) {
            fDip2Px = UIUtils.dip2Px(getContext(), 8.0f);
        } else {
            fDip2Px = 0.0f;
        }
        if (this.d == this.e - 1) {
            fDip2Px2 = UIUtils.dip2Px(getContext(), 8.0f);
        }
        RoundRectShape roundRectShape = new RoundRectShape(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px2, fDip2Px2, fDip2Px2, fDip2Px2}, null, null);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(roundRectShape);
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        return shapeDrawable;
    }

    public final void setEnableClickEffect(boolean z) {
        this.g = z;
    }

    public final void setMNeedSetPadding(boolean z) {
        this.f = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiCardFeedbackItemLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiCardFeedbackItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f) {
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 16.0f);
            setPadding(iDip2Px, iDip2Px2, 0, iDip2Px2);
        } else {
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }

    public C836180WkP(Context context, int i, int i2) {
        super(context, null, 0);
        this.f = true;
        this.g = true;
        View.inflate(getContext(), getLayoutId(), this);
        setGravity(16);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_t_res_0x7f0a852c);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 16.0f);
        setPadding(iDip2Px, iDip2Px2, 0, iDip2Px2);
        this.d = i;
        this.e = i2;
        if (this.g) {
            setClickable(true);
            setForeground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")), getBackground(), getRippleMaskDrawable()));
        }
    }
}
