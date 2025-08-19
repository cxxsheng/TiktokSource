package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.Coupon;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YN6, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YN6 extends C0YN5 {
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2593m;
    public final int n;
    public final C0YN9 o;

    @Override // X.C0YN5
    public final void LJI() {
    }

    @Override // X.C0YN5
    public final void LIZ(Coupon couponInfo) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        C0YN9 c0yn9 = this.o;
        c0yn9.getClass();
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponInfo.getFirstTagBackgroundColorStart());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea418", "bibacol", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = c0yn9.LJI;
        }
        c0yn9.LIZLLL = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea301", "com_ss_android_ugc_aweme_widget_SearchRecommendPriceCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YN6(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2593m = (int) C901003Xh.LIZ(4.0f);
        this.n = (int) C901003Xh.LIZ(2.0f);
        this.o = new C0YN9(this);
        setWillNotDraw(false);
    }

    @Override // X.C0YN5
    public final void LJFF(Context context) {
        if (context == null) {
            return;
        }
        setOrientation(0);
        SmartImageView smartImageView = new SmartImageView(context);
        this.l = smartImageView;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        addView(smartImageView, layoutParams);
        setMPrimaryInfoTextView(new DmtTextView(getContext()));
        DmtTextView mPrimaryInfoTextView = getMPrimaryInfoTextView();
        if (mPrimaryInfoTextView != null) {
            mPrimaryInfoTextView.setTextColor(getMColorPrimary());
            mPrimaryInfoTextView.setTextSize(0, getMDefaultTextSize());
            mPrimaryInfoTextView.setGravity(17);
        }
        DmtTextView mPrimaryInfoTextView2 = getMPrimaryInfoTextView();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        layoutParams2.topMargin = getMDefaultTextTopAndBottomMargin();
        layoutParams2.bottomMargin = getMDefaultTextTopAndBottomMargin();
        addView(mPrimaryInfoTextView2, layoutParams2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C0YN9 c0yn9 = this.o;
        c0yn9.getClass();
        int measuredWidth = c0yn9.LIZ.getMeasuredWidth();
        int measuredHeight = c0yn9.LIZ.getMeasuredHeight();
        c0yn9.LIZJ = RangesKt___RangesKt.coerceAtMost(c0yn9.LIZIZ, RangesKt___RangesKt.coerceAtMost(measuredWidth, measuredHeight) / 2.0f);
        RectF rectF = c0yn9.LJFF;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = measuredWidth;
        rectF.bottom = measuredHeight;
        canvas.save();
        canvas.clipRect(c0yn9.LJFF);
        c0yn9.LJ.setColor(c0yn9.LIZLLL);
        c0yn9.LJ.setStyle(Paint.Style.FILL_AND_STROKE);
        RectF rectF2 = c0yn9.LJFF;
        float f = c0yn9.LIZJ;
        canvas.drawRoundRect(rectF2, f, f, c0yn9.LJ);
        canvas.restore();
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    @Override // X.C0YN5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCouponInfo(com.ss.android.ugc.aweme.discover.model.Coupon r9) {
        /*
            r8 = this;
            java.lang.String r0 = "couponInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r8.f2593m
            r7 = 0
            r8.setPadding(r0, r7, r0, r7)
            r8.LIZ(r9)
            com.ss.android.ugc.aweme.discover.model.PictureConfig r0 = r9.getIcon()
            r6 = 8
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.discover.model.PictureConfig r0 = r9.getIcon()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L92
            com.bytedance.lighten.loader.SmartImageView r2 = r8.l
            if (r2 == 0) goto L89
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            com.ss.android.ugc.aweme.discover.model.PictureConfig r0 = r9.getIcon()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.discover.model.PictureSize r0 = r0.getSize()
            if (r0 == 0) goto L90
            java.lang.Integer r0 = r0.getWidth()
            if (r0 == 0) goto L90
            int r0 = r0.intValue()
            float r0 = X.C938603ev.LIZ(r0)
            int r0 = (int) r0
        L46:
            r3.width = r0
            com.ss.android.ugc.aweme.discover.model.PictureConfig r0 = r9.getIcon()
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.discover.model.PictureSize r0 = r0.getSize()
            if (r0 == 0) goto L8e
            java.lang.Integer r0 = r0.getHeight()
            if (r0 == 0) goto L8e
            int r0 = r0.intValue()
            float r0 = X.C938603ev.LIZ(r0)
            int r0 = (int) r0
        L63:
            r3.height = r0
            boolean r0 = r3 instanceof android.widget.LinearLayout.LayoutParams
            if (r0 == 0) goto L75
            r1 = r3
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r0 = 16
            r1.gravity = r0
            int r0 = r8.n
            r1.setMargins(r7, r7, r0, r7)
        L75:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r3)
            com.ss.android.ugc.aweme.discover.model.PictureConfig r0 = r9.getIcon()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getUrl()
            r2.setImageURI(r0)
            r2.setVisibility(r7)
        L89:
            java.lang.String r5 = r9.getFirstTag()
            goto L9a
        L8e:
            r0 = 0
            goto L63
        L90:
            r0 = 0
            goto L46
        L92:
            com.bytedance.lighten.loader.SmartImageView r0 = r8.l
            if (r0 == 0) goto L89
            r0.setVisibility(r6)
            goto L89
        L9a:
            java.lang.String r0 = r9.getFirstTagTextColor()     // Catch: java.lang.Exception -> La3
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Exception -> La3
            goto Lb3
        La3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.w.sea301"
            java.lang.String r0 = "gtecol"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            int r1 = r8.getMColorPrimary()
        Lb3:
            if (r5 == 0) goto Lcb
            int r0 = r5.length()
            if (r0 == 0) goto Lcb
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r8.getMPrimaryInfoTextView()
            if (r0 == 0) goto Lca
            r0.setVisibility(r7)
            r0.setText(r5)
            r0.setTextColor(r1)
        Lca:
            return
        Lcb:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r8.getMPrimaryInfoTextView()
            if (r0 == 0) goto Lca
            r0.setVisibility(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YN6.setCouponInfo(com.ss.android.ugc.aweme.discover.model.Coupon):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YN6(Context context, int i) {
        super(context, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2593m = (int) C901003Xh.LIZ(4.0f);
        this.n = (int) C901003Xh.LIZ(2.0f);
        this.o = new C0YN9(this);
        setWillNotDraw(false);
    }
}
