package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import X.C346610Dbc;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NotInterceptMoveNestedScrollView extends NestedScrollView implements NestedScrollView.OnScrollChangeListener {
    public final List<C346610Dbc> a;
    public boolean b;
    public int c;

    public final int getmScrollY() {
        return this.c;
    }

    public final void setScrollChildView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = view instanceof RecyclerView;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.NotInterceptMoveNestedScrollView", "com_bytedance_android_live_soloktv_view_NotInterceptMoveNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            float r9 = r11.getX()
            float r8 = r11.getY()
            int r0 = r11.getActionMasked()
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L6c
            java.util.List<X.0Dbc> r0 = r10.a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r7 = r0.iterator()
        L1d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r1 = r7.next()
            X.0Dbc r1 = (X.C346610Dbc) r1
            int r0 = r1.LIZ
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r10, r0)
            int r5 = r1.LIZIZ
            int r4 = r1.LIZJ
            int r0 = r6.getLeft()
            float r0 = (float) r0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1d
            int r0 = r6.getRight()
            float r0 = (float) r0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1d
            int r1 = r6.getTop()
            int r0 = r10.getPaddingTop()
            int r1 = r1 + r0
            int r1 = r1 - r5
            int r0 = r10.c
            int r1 = r1 - r0
            float r0 = (float) r1
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1d
            int r1 = r6.getBottom()
            int r0 = r10.getPaddingTop()
            int r1 = r1 + r0
            int r1 = r1 + r4
            int r0 = r10.c
            int r1 = r1 - r0
            float r0 = (float) r1
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1d
            r10.b = r3
            goto L1d
        L6c:
            int r0 = r11.getActionMasked()
            if (r0 == r3) goto L79
            int r1 = r11.getActionMasked()
            r0 = 3
            if (r1 != r0) goto L8a
        L79:
            boolean r0 = r10.b
            if (r0 == 0) goto L8a
            r10.b = r2
        L7f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lb2
            boolean r5 = r0.booleanValue()
            goto L93
        L8a:
            boolean r0 = r10.b
            if (r0 != 0) goto L7f
            boolean r2 = super.onInterceptTouchEvent(r11)
            goto L7f
        L93:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> La5
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lb1
            defpackage.v2.LIZIZ(r5, r11, r10)     // Catch: java.lang.Exception -> La5
            return r5
        La5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.sol.v.NotInterceptMoveNestedScrollView"
            java.lang.String r0 = "com_bytedance_android_live_soloktv_view_NotInterceptMoveNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb1:
            return r5
        Lb2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.view.NotInterceptMoveNestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotInterceptMoveNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        setOnScrollChangeListener(this);
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public final void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = i2;
    }
}
