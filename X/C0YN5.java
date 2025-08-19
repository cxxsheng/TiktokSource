package X;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import com.ss.android.ugc.aweme.discover.model.PictureConfig;
import com.ss.android.ugc.aweme.discover.model.PictureSize;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0YN5, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YN5 extends LinearLayout {
    public SmartImageView a;
    public int b;
    public DmtTextView c;
    public C04EH d;
    public DmtTextView e;
    public float f;
    public final int g;
    public final int h;
    public final int i;
    public int j;
    public final int k;

    public final int getMColorPrimary() {
        return this.k;
    }

    public final float getMDefaultTextSize() {
        return this.f;
    }

    public final int getMDefaultTextTopAndBottomMargin() {
        return this.j;
    }

    public final C04EH getMDividerView() {
        return this.d;
    }

    public final DmtTextView getMPrimaryInfoTextView() {
        return this.c;
    }

    public final DmtTextView getMSubInfoTextView() {
        return this.e;
    }

    public void LJI() {
        setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0854cc));
    }

    public final void setMDefaultTextSize(float f) {
        this.f = f;
    }

    public final void setMDefaultTextTopAndBottomMargin(int i) {
        this.j = i;
    }

    public final void setMDividerView(C04EH c04eh) {
        this.d = c04eh;
    }

    public final void setMPrimaryInfoTextView(DmtTextView dmtTextView) {
        this.c = dmtTextView;
    }

    public final void setMSubInfoTextView(DmtTextView dmtTextView) {
        this.e = dmtTextView;
    }

    public final void setLeftAndRightPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0YN5(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setLineHeight(int i) {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            TextViewCompat.setLineHeight(dmtTextView, i);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            TextViewCompat.setLineHeight(dmtTextView2, i);
        }
    }

    public final void setSubInfoTextSize(float f) {
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(0, f);
        }
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(0, f);
        }
    }

    public int LIZLLL(Coupon couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponInfo.getTextColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea106", "gpri5itecol", "java/lang/Exception", ProfileManager.VERSION);
            return this.k;
        }
    }

    public int LJ(Coupon couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponInfo.getTextColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea106", "gsubitecol", "java/lang/Exception", ProfileManager.VERSION);
            return this.k;
        }
    }

    public void LIZ(Coupon couponInfo) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponInfo.getBorderColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea106", "gborcol", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.k;
        }
        Drawable background = getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    public void LIZIZ(Coupon couponInfo) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        if (C0YNB.LIZ(couponInfo)) {
            C04EH c04eh = this.d;
            if (c04eh != null) {
                c04eh.setVisibility(0);
            }
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponInfo.getBorderColor());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea106", "gborcol", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.k;
            }
            C04EH c04eh2 = this.d;
            if (c04eh2 != null) {
                c04eh2.setDividerLineColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                return;
            }
            return;
        }
        C04EH c04eh3 = this.d;
        if (c04eh3 != null) {
            c04eh3.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea106", "com_ss_android_ugc_aweme_widget_SearchCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJFF(Context context) {
        if (context == null) {
            return;
        }
        this.c = new DmtTextView(context);
        this.d = new C04EH(context);
        this.e = new DmtTextView(context);
        this.a = new SmartImageView(context);
        setOrientation(0);
        int i = this.i;
        setPadding(i, 0, i, 0);
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(this.k);
            dmtTextView.setTextSize(0, this.f);
            dmtTextView.setGravity(17);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(this.k);
            dmtTextView2.setTextSize(0, this.f);
            dmtTextView2.setGravity(17);
        }
        LJI();
        C04EH c04eh = this.d;
        if (c04eh != null) {
            c04eh.setOrientation(1);
            c04eh.setDashThickness(C901003Xh.LIZ(0.5f));
            c04eh.setDividerLineColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156));
            float fLIZ = (int) C901003Xh.LIZ(1.0f);
            c04eh.a.setPathEffect(new DashPathEffect(new float[]{fLIZ, fLIZ}, 0.0f));
        }
        View view = this.a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        addView(view, layoutParams);
        View view2 = this.c;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        int i2 = this.j;
        layoutParams2.topMargin = i2;
        layoutParams2.bottomMargin = i2;
        addView(view2, layoutParams2);
        View view3 = this.d;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(this.g, -1);
        int i3 = this.h;
        layoutParams3.leftMargin = i3;
        layoutParams3.rightMargin = i3;
        addView(view3, layoutParams3);
        View view4 = this.e;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        int i4 = this.j;
        layoutParams4.topMargin = i4;
        layoutParams4.bottomMargin = i4;
        addView(view4, layoutParams4);
    }

    public void setCouponInfo(Coupon couponInfo) {
        boolean z;
        GradientDrawable gradientDrawable;
        boolean z2;
        PictureConfig icon;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        String firstTag = couponInfo.getFirstTag();
        if (firstTag != null && firstTag.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && ((icon = couponInfo.getIcon()) == null || icon.getUrl() == null)) {
            return;
        }
        String firstTag2 = couponInfo.getFirstTag();
        if (firstTag2 != null && firstTag2.length() != 0) {
            LIZ(couponInfo);
        } else {
            this.b = 0;
            LIZJ(couponInfo, 0);
            Drawable background = getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
            }
        }
        String firstTag3 = couponInfo.getFirstTag();
        String secondTag = couponInfo.getSecondTag();
        if (firstTag3 != null && firstTag3.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            DmtTextView dmtTextView = this.c;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            int iLIZLLL = LIZLLL(couponInfo);
            DmtTextView dmtTextView2 = this.c;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
                dmtTextView2.setText(firstTag3);
                dmtTextView2.setTextColor(iLIZLLL);
            }
        }
        LIZJ(couponInfo, this.b);
        LIZIZ(couponInfo);
        int iLJ = LJ(couponInfo);
        if (secondTag != null && secondTag.length() != 0) {
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
                dmtTextView3.setText(secondTag);
                dmtTextView3.setTextColor(iLJ);
                return;
            }
            return;
        }
        DmtTextView dmtTextView4 = this.e;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YN5(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = (int) C901003Xh.LIZ(2.0f);
        this.f = C938603ev.LIZ(10);
        this.g = (int) C938603ev.LIZ(1);
        this.h = (int) C938603ev.LIZ(3);
        this.i = (int) C938603ev.LIZ(3);
        this.j = (int) C938603ev.LIZ(1);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        LJFF(context);
    }

    public final void LIZJ(Coupon coupon, int i) {
        int iLIZ;
        int iLIZ2;
        PictureSize size;
        Integer height;
        PictureSize size2;
        Integer width;
        if (coupon.getIcon() != null) {
            PictureConfig icon = coupon.getIcon();
            Intrinsics.checkNotNull(icon);
            if (icon.getUrl() != null) {
                SmartImageView smartImageView = this.a;
                if (smartImageView != null) {
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    PictureConfig icon2 = coupon.getIcon();
                    if (icon2 != null && (size2 = icon2.getSize()) != null && (width = size2.getWidth()) != null) {
                        iLIZ = (int) C938603ev.LIZ(width.intValue());
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams.width = iLIZ;
                    PictureConfig icon3 = coupon.getIcon();
                    if (icon3 != null && (size = icon3.getSize()) != null && (height = size.getHeight()) != null) {
                        iLIZ2 = (int) C938603ev.LIZ(height.intValue());
                    } else {
                        iLIZ2 = 0;
                    }
                    layoutParams.height = iLIZ2;
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        layoutParams2.gravity = 16;
                        layoutParams2.setMargins(0, 0, i, 0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    PictureConfig icon4 = coupon.getIcon();
                    Intrinsics.checkNotNull(icon4);
                    smartImageView.setImageURI(icon4.getUrl());
                    smartImageView.setVisibility(0);
                    return;
                }
                return;
            }
        }
        SmartImageView smartImageView2 = this.a;
        if (smartImageView2 == null) {
            return;
        }
        smartImageView2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YN5(Context context, int i, int i2) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = (int) C901003Xh.LIZ(2.0f);
        this.f = C938603ev.LIZ(10);
        this.g = (int) C938603ev.LIZ(1);
        this.h = (int) C938603ev.LIZ(3);
        this.i = (int) C938603ev.LIZ(3);
        this.j = (int) C938603ev.LIZ(1);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
        this.j = i;
        LJFF(context);
    }
}
