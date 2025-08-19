package androidx.appcompat.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ButtonBarLayout extends LinearLayout {
    public boolean a;
    public int b;

    @Override // android.view.View
    public int getMinimumHeight() {
        return Math.max(0, super.getMinimumHeight());
    }

    public void setAllowStacking(boolean z) {
        if (this.a != z) {
            this.a = z;
            if (!z && getOrientation() == 1) {
                setStacked(false);
            }
            requestLayout();
        }
    }

    private void setStacked(boolean z) {
        int i;
        int i2;
        setOrientation(z ? 1 : 0);
        if (z) {
            i = 8388613;
        } else {
            i = 80;
        }
        setGravity(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
        for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
            bringChildToFront(getChildAt(childCount));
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04011f});
        ViewCompat.saveAttributeDataForStyleable(this, context, new int[]{R.attr.__res_0x7f04011f}, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa A[EDGE_INSN: B:46:0x00aa->B:36:0x00aa BREAK  A[LOOP:0: B:24:0x0051->B:42:0x00bd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r4 = android.view.View.MeasureSpec.getSize(r6)
            boolean r0 = r5.a
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L19
            int r0 = r5.b
            if (r4 <= r0) goto L17
            int r0 = r5.getOrientation()
            if (r0 != r3) goto L17
            r5.setStacked(r2)
        L17:
            r5.b = r4
        L19:
            int r0 = r5.getOrientation()
            if (r0 == r3) goto Lc3
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r1 != r0) goto Lc3
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r0)
            r4 = 1
        L2e:
            super.onMeasure(r0, r7)
            boolean r0 = r5.a
            if (r0 == 0) goto Lc0
            int r0 = r5.getOrientation()
            if (r0 == r3) goto Lc0
            int r1 = r5.getMeasuredWidthAndState()
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 & r0
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            if (r1 != r0) goto Lc0
            r5.setStacked(r3)
        L49:
            super.onMeasure(r6, r7)
        L4c:
            int r1 = r5.getChildCount()
            r4 = 0
        L51:
            if (r4 >= r1) goto Laa
            android.view.View r0 = r5.getChildAt(r4)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lbd
            if (r4 < 0) goto Laa
            android.view.View r0 = r5.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            int r2 = r5.getPaddingTop()
            int r0 = r0.getMeasuredHeight()
            int r2 = r2 + r0
            int r0 = r1.topMargin
            int r2 = r2 + r0
            int r0 = r1.bottomMargin
            int r2 = r2 + r0
            int r0 = r5.getOrientation()
            if (r0 != r3) goto Lb7
            int r3 = r4 + 1
            int r1 = r5.getChildCount()
        L84:
            if (r3 >= r1) goto Laa
            android.view.View r0 = r5.getChildAt(r3)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lb4
            if (r3 < 0) goto Laa
            android.view.View r0 = r5.getChildAt(r3)
            int r3 = r0.getPaddingTop()
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r1 = r0.density
            r0 = 1098907648(0x41800000, float:16.0)
            float r1 = r1 * r0
            int r0 = (int) r1
            int r3 = r3 + r0
            int r2 = r2 + r3
        Laa:
            int r0 = androidx.core.view.ViewCompat.getMinimumHeight(r5)
            if (r0 == r2) goto Lb3
            r5.setMinimumHeight(r2)
        Lb3:
            return
        Lb4:
            int r3 = r3 + 1
            goto L84
        Lb7:
            int r0 = r5.getPaddingBottom()
            int r2 = r2 + r0
            goto Laa
        Lbd:
            int r4 = r4 + 1
            goto L51
        Lc0:
            if (r4 == 0) goto L4c
            goto L49
        Lc3:
            r0 = r6
            r4 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ButtonBarLayout.onMeasure(int, int):void");
    }
}
