package com.bytedance.android.gamecp.business.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GameDetailTitleTextView extends AppCompatTextView {
    public int a;
    public int b;
    public int c;
    public String d;

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.v.gam50", "com_bytedance_android_gamecp_business_view_GameDetailTitleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(int i) {
        String string = getText().toString();
        int i2 = this.a;
        int i3 = this.b;
        getPaint().setTextSize(i3);
        float f = i;
        if (getPaint().measureText(string) <= f) {
            return;
        }
        getPaint().setTextSize(i2);
        if (getPaint().measureText(string) >= f) {
            return;
        }
        int i4 = i2;
        while (true) {
            if (i2 > i3) {
                break;
            }
            int i5 = ((i3 - i2) >> 1) + i2;
            getPaint().setTextSize(i5);
            float fMeasureText = getPaint().measureText(string);
            if (fMeasureText > f) {
                i3 = i5 - 1;
            } else if (fMeasureText < f) {
                i2 = i5 + 1;
                i4 = i5;
            } else {
                i4 = i5;
                break;
            }
        }
        getPaint().setTextSize(i4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameDetailTitleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "omea"
            java.lang.String r2 = "c.b.a.g.bu.v.gam50"
            r7 = 1
            r6 = 0
            int r8 = android.view.View.MeasureSpec.getSize(r10)     // Catch: java.lang.Throwable -> L35
            if (r8 <= 0) goto L2a
            java.lang.CharSequence r0 = r9.getText()     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L35
            int r0 = r9.c     // Catch: java.lang.Throwable -> L35
            if (r0 != r8) goto L24
            java.lang.String r0 = r9.d     // Catch: java.lang.Throwable -> L35
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L2a
        L24:
            r9.c = r8     // Catch: java.lang.Throwable -> L35
            r9.d = r1     // Catch: java.lang.Throwable -> L35
            r1 = 1
            goto L2c
        L2a:
            r1 = 0
            goto L2f
        L2c:
            r9.LJIJJ(r8)     // Catch: java.lang.Throwable -> L38
        L2f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L38
            goto L43
        L35:
            r0 = move-exception
            r1 = 0
            goto L39
        L38:
            r0 = move-exception
        L39:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L43:
            super.onMeasure(r10, r11)
            if (r1 == 0) goto L66
            android.text.Layout r1 = r9.getLayout()     // Catch: java.lang.Throwable -> L6c
            int r0 = r1.getLineCount()     // Catch: java.lang.Throwable -> L6c
            if (r0 != r7) goto L66
            float r0 = r1.getLineWidth(r6)     // Catch: java.lang.Throwable -> L6c
            int r1 = (int) r0     // Catch: java.lang.Throwable -> L6c
            int r0 = r9.getMeasuredWidth()     // Catch: java.lang.Throwable -> L6c
            if (r1 <= 0) goto L66
            if (r1 == r0) goto L66
            int r0 = r9.getMeasuredHeight()     // Catch: java.lang.Throwable -> L6c
            r9.setMeasuredDimension(r1, r0)     // Catch: java.lang.Throwable -> L6c
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6c
            return
        L6c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.view.GameDetailTitleTextView.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailTitleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float fApplyDimension = TypedValue.applyDimension(2, 1.0f, context.getResources().getDisplayMetrics());
        this.a = (int) (16 * fApplyDimension);
        this.b = (int) (20 * fApplyDimension);
        this.c = -1;
        this.d = "";
    }
}
