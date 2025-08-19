package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.interactivityshare;

import X.C04AJ;
import X.C1588470rKU;
import X.InterfaceC1589330rLs;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemShareLayout extends RelativeLayout implements InterfaceC1589330rLs {
    public Map<Integer, View> a;
    public final RectF b;
    public final Paint c;
    public C04AJ d;

    public C04AJ getDispatchCallback() {
        return this.d;
    }

    @Override // X.InterfaceC1589330rLs
    public void setDispatchCallback(C04AJ c04aj) {
        this.d = c04aj;
    }

    public final void setTouchBackgroundColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C04AJ dispatchCallback = getDispatchCallback();
        if (dispatchCallback != null) {
            dispatchCallback.onDispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        float width2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        View viewLIZ = LIZ(R.id.text);
        if (viewLIZ != null) {
            width = viewLIZ.getWidth();
        } else {
            width = 0.0f;
        }
        View viewLIZ2 = LIZ(R.id.x1__res_0x7f0a9ceb);
        if (viewLIZ2 != null) {
            width2 = viewLIZ2.getWidth();
        } else {
            width2 = 0.0f;
        }
        this.b.set(0.0f, 0.0f, Math.max(width, width2 + UtilityKotlinExtentionsKt.LJIIIZ(16)), getHeight());
        float f = 12;
        canvas.drawRoundRect(this.b, UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L44
            r0 = 2131398066(0x7f0a8db2, float:1.8416919E38)
            android.view.View r0 = r6.LIZ(r0)
            r2 = 0
            if (r0 == 0) goto L42
            int r0 = r0.getWidth()
            float r1 = (float) r0
        L11:
            r0 = 2131401963(0x7f0a9ceb, float:1.8424823E38)
            android.view.View r0 = r6.LIZ(r0)
            if (r0 == 0) goto L1f
            int r0 = r0.getWidth()
            float r2 = (float) r0
        L1f:
            r0 = 16
            float r0 = (float) r0
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIIZ(r0)
            float r2 = r2 + r0
            float r1 = java.lang.Math.max(r1, r2)
            float r0 = r7.getX()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L44
            boolean r0 = super.onTouchEvent(r7)
        L37:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L6a
            boolean r5 = r0.booleanValue()
            goto L46
        L42:
            r1 = 0
            goto L11
        L44:
            r0 = 0
            goto L37
        L46:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L5d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L69
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L5d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L69
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L5d
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L5d
            return r5
        L5d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.int.pub.plu.interactivityshare.ItemShareLayout"
            java.lang.String r0 = "com_bytedance_android_livesdk_interactivity_publicscreen_plugin_interactivityshare_ItemShareLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L69:
            return r5
        L6a:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.plugin.interactivityshare.ItemShareLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemShareLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new RectF();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(C1588470rKU.LIZIZ);
        this.c = paint;
        setWillNotDraw(false);
    }
}
