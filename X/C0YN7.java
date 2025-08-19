package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YN7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YN7 extends C0YN5 {

    /* renamed from: m, reason: collision with root package name */
    public static final int f2594m;
    public final C0YN8 l;

    @Override // X.C0YN5
    public final void LJI() {
    }

    static {
        new C0YNA();
        f2594m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55");
    }

    @Override // X.C0YN5
    public final int LIZLLL(Coupon couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        return C0YNA.LIZ(couponInfo.getFirstTagTextColor(), "resolve primary info color failed: ");
    }

    @Override // X.C0YN5
    public final int LJ(Coupon couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        return C0YNA.LIZ(couponInfo.getSecondTagTextColor(), "resolve subInfo color failed: ");
    }

    @Override // X.C0YN5
    public void setCouponInfo(Coupon couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        super.setCouponInfo(couponInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YN7(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new C0YN8(this, getMDividerView());
        setWillNotDraw(false);
    }

    @Override // X.C0YN5
    public final void LIZIZ(Coupon couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        C04EH mDividerView = getMDividerView();
        if (mDividerView == null) {
            return;
        }
        if (C0YNB.LIZ(couponInfo)) {
            String lineDivider = couponInfo.getLineDivider();
            if (lineDivider != null && lineDivider.length() != 0) {
                mDividerView.setVisibility(0);
                mDividerView.setDividerLineColor(C0YNA.LIZ(couponInfo.getLineDividerColor(), "resolve divider color failed: "));
                return;
            } else {
                mDividerView.setVisibility(4);
                return;
            }
        }
        mDividerView.setVisibility(8);
    }

    @Override // X.C0YN5, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchSeparateCouponView", "com_ss_android_ugc_aweme_widget_SearchSeparateCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0YN5
    public final void LIZ(Coupon couponInfo) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        C0YN8 c0yn8 = this.l;
        c0yn8.getClass();
        c0yn8.LJ = C0YNB.LIZ(couponInfo);
        String firstTagBorderColor = couponInfo.getFirstTagBorderColor();
        boolean z4 = false;
        if (firstTagBorderColor != null && firstTagBorderColor.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        c0yn8.LJFF = !z;
        String secondTagBorderColor = couponInfo.getSecondTagBorderColor();
        if (secondTagBorderColor != null && secondTagBorderColor.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        c0yn8.LJI = !z2;
        c0yn8.LJII = C0YNA.LIZ(couponInfo.getFirstTagBorderColor(), "resolve firstTagBorderColor failed: ");
        c0yn8.LJIIIIZZ = C0YNA.LIZ(couponInfo.getSecondTagBorderColor(), "resolve firstTagBorderColor failed: ");
        String firstTagBackgroundColorStart = couponInfo.getFirstTagBackgroundColorStart();
        if (firstTagBackgroundColorStart != null && firstTagBackgroundColorStart.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0yn8.LJIIIZ = !z3;
        String secondTagBackgroundColorStart = couponInfo.getSecondTagBackgroundColorStart();
        if (secondTagBackgroundColorStart == null || secondTagBackgroundColorStart.length() == 0) {
            z4 = true;
        }
        c0yn8.LJIIJ = !z4;
        c0yn8.LJIIJJI = C0YNA.LIZ(couponInfo.getFirstTagBackgroundColorStart(), "resolve firstTagBackgroundColorStart failed: ");
        c0yn8.LJIIL = C0YNA.LIZ(couponInfo.getSecondTagBackgroundColorStart(), "resolve secondTagBackgroundColorStart failed: ");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        Paint.Style style;
        Paint.Style style2;
        View view;
        float fCoerceAtLeast;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C0YN8 c0yn8 = this.l;
        c0yn8.getClass();
        int measuredWidth = c0yn8.LIZ.getMeasuredWidth();
        int measuredHeight = c0yn8.LIZ.getMeasuredHeight();
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(c0yn8.LIZLLL, RangesKt___RangesKt.coerceAtMost(measuredWidth, measuredHeight) / 2.0f);
        c0yn8.LJIILJJIL = fCoerceAtMost;
        float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(c0yn8.LIZJ, fCoerceAtMost);
        float f = c0yn8.LIZJ / 2;
        if (c0yn8.LJ && (view = c0yn8.LIZIZ) != null) {
            c0yn8.LJIIZILJ = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(fCoerceAtLeast2, view.getX()), measuredWidth - fCoerceAtLeast2);
            if (c0yn8.LIZIZ.getVisibility() == 0) {
                fCoerceAtLeast = c0yn8.LJIIZILJ + RangesKt___RangesKt.coerceAtLeast(c0yn8.LIZIZ.getMeasuredWidth(), 0);
            } else {
                fCoerceAtLeast = c0yn8.LJIIZILJ;
            }
            c0yn8.LJIJ = fCoerceAtLeast;
        } else {
            c0yn8.LJIIZILJ = fCoerceAtLeast2;
            c0yn8.LJIJ = fCoerceAtLeast2;
        }
        RectF rectF = c0yn8.LJIJI;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        float f2 = c0yn8.LJIIZILJ;
        rectF.right = f2;
        float f3 = measuredHeight;
        rectF.bottom = f3;
        RectF rectF2 = c0yn8.LJIJJLI;
        float f4 = f + 0.0f;
        rectF2.left = f4;
        rectF2.top = f4;
        float f5 = f2 + fCoerceAtLeast2;
        rectF2.right = f5;
        float f6 = f3 - f;
        rectF2.bottom = f6;
        if (c0yn8.LJFF) {
            RectF rectF3 = c0yn8.LJJ;
            float f7 = f4 + f;
            rectF3.left = f7;
            rectF3.top = f7;
            rectF3.right = f5 - f;
            rectF3.bottom = f6 - f;
            c0yn8.LJIILL = RangesKt___RangesKt.coerceAtLeast(0.0f, c0yn8.LJIILJJIL - f);
        } else {
            RectF rectF4 = c0yn8.LJJ;
            rectF4.left = f4;
            rectF4.top = f4;
            rectF4.right = f5;
            rectF4.bottom = f6;
            c0yn8.LJIILL = c0yn8.LJIILJJIL;
        }
        RectF rectF5 = c0yn8.LJIJJ;
        float f8 = c0yn8.LJIJ;
        rectF5.left = f8;
        rectF5.top = 0.0f;
        float f9 = measuredWidth;
        rectF5.right = f9;
        rectF5.bottom = f3;
        RectF rectF6 = c0yn8.LJIL;
        float f10 = f8 - fCoerceAtLeast2;
        rectF6.left = f10;
        rectF6.top = f4;
        float f11 = f9 - f;
        rectF6.right = f11;
        rectF6.bottom = f6;
        if (c0yn8.LJI) {
            RectF rectF7 = c0yn8.LJJI;
            rectF7.left = f10 + f;
            rectF7.top = f4 + f;
            rectF7.right = f11 - f;
            rectF7.bottom = f6 - f;
            c0yn8.LJIILLIIL = RangesKt___RangesKt.coerceAtLeast(0.0f, c0yn8.LJIILJJIL - f);
        } else {
            RectF rectF8 = c0yn8.LJJI;
            rectF8.left = f10;
            rectF8.top = f4;
            rectF8.right = f11;
            rectF8.bottom = f6;
            c0yn8.LJIILLIIL = c0yn8.LJIILJJIL;
        }
        if (c0yn8.LJ) {
            i = c0yn8.LJII;
            i3 = c0yn8.LJIIIIZZ;
            i2 = c0yn8.LJIIJJI;
            i4 = c0yn8.LJIIL;
        } else {
            i = c0yn8.LJII;
            i2 = c0yn8.LJIIJJI;
            i3 = i;
            i4 = i2;
        }
        canvas.save();
        canvas.clipRect(c0yn8.LJIJI);
        if (c0yn8.LJFF) {
            c0yn8.LJIILIIL.setStyle(Paint.Style.STROKE);
            c0yn8.LJIILIIL.setColor(i);
            RectF rectF9 = c0yn8.LJIJJLI;
            float f12 = c0yn8.LJIILJJIL;
            canvas.drawRoundRect(rectF9, f12, f12, c0yn8.LJIILIIL);
        }
        if (c0yn8.LJIIIZ) {
            c0yn8.LJIILIIL.setColor(i2);
            Paint paint = c0yn8.LJIILIIL;
            if (c0yn8.LJFF) {
                style2 = Paint.Style.FILL;
            } else {
                style2 = Paint.Style.FILL_AND_STROKE;
            }
            paint.setStyle(style2);
            RectF rectF10 = c0yn8.LJJ;
            float f13 = c0yn8.LJIILL;
            canvas.drawRoundRect(rectF10, f13, f13, c0yn8.LJIILIIL);
        }
        canvas.restore();
        canvas.save();
        canvas.clipRect(c0yn8.LJIJJ);
        if (c0yn8.LJI) {
            c0yn8.LJIILIIL.setColor(i3);
            c0yn8.LJIILIIL.setStyle(Paint.Style.STROKE);
            RectF rectF11 = c0yn8.LJIL;
            float f14 = c0yn8.LJIILJJIL;
            canvas.drawRoundRect(rectF11, f14, f14, c0yn8.LJIILIIL);
        }
        if (c0yn8.LJIIJ) {
            c0yn8.LJIILIIL.setColor(i4);
            Paint paint2 = c0yn8.LJIILIIL;
            if (c0yn8.LJI) {
                style = Paint.Style.FILL;
            } else {
                style = Paint.Style.FILL_AND_STROKE;
            }
            paint2.setStyle(style);
            RectF rectF12 = c0yn8.LJJI;
            float f15 = c0yn8.LJIILLIIL;
            canvas.drawRoundRect(rectF12, f15, f15, c0yn8.LJIILIIL);
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YN7(Context context, int i) {
        super(context, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new C0YN8(this, getMDividerView());
        setWillNotDraw(false);
    }
}
