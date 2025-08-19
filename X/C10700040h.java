package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10700040h extends LinearLayout {
    public C0BPH<C1068903zw> a;

    public final C0BPH<C1068903zw> getCouponRecycler() {
        return this.a;
    }

    public final void setCouponRecycler(C0BPH<C1068903zw> c0bph) {
        this.a = c0bph;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10700040h(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.pro14.recreason.cou.ProductCardCoupon", "com_bytedance_android_shopping_inflow_cardui_product_recreason_coupon_ProductCardCoupon_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0075 A[PHI: r1
      0x0075: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:28:0x006e, B:16:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            r11 = this;
            super.onMeasure(r12, r13)
            int r7 = android.view.View.MeasureSpec.getSize(r12)
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r11)
            java.util.Iterator r10 = r0.iterator()
            r6 = 0
            r5 = 0
            r9 = 0
            r4 = 0
        L13:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r3 = r10.next()
            int r8 = r9 + 1
            if (r9 >= 0) goto L24
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L24:
            android.view.View r3 = (android.view.View) r3
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r6)
            r0 = 16
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = X.C357840Dtj.LIZIZ(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            r3.measure(r2, r0)
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            boolean r0 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L77
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
        L47:
            if (r9 != 0) goto L65
            int r1 = r3.getMeasuredWidth()
            if (r2 == 0) goto L63
            int r0 = r2.leftMargin
        L51:
            int r1 = r1 + r0
            if (r2 == 0) goto L75
            int r0 = r2.rightMargin
        L56:
            int r1 = r1 + r0
            int r4 = r4 + r1
            if (r4 <= r7) goto L61
            r0 = 8
            r3.setVisibility(r0)
        L5f:
            r9 = r8
            goto L13
        L61:
            r5 = r4
            goto L5f
        L63:
            r0 = 0
            goto L51
        L65:
            int r1 = r3.getMeasuredWidth()
            if (r2 == 0) goto L73
            int r0 = r2.leftMargin
        L6d:
            int r1 = r1 + r0
            if (r2 == 0) goto L75
            int r0 = r2.rightMargin
            goto L56
        L73:
            r0 = 0
            goto L6d
        L75:
            r0 = 0
            goto L56
        L77:
            r2 = 0
            goto L47
        L79:
            int r0 = r11.getMeasuredHeight()
            r11.setMeasuredDimension(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10700040h.onMeasure(int, int):void");
    }
}
