package X;

import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1ES7, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES7 extends View {
    public PopupWindow a;
    public Paint b;
    public Paint c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final int g;
    public C1ES8 h;
    public C1ES9 i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4811m;
    public final int n;

    public final void LIZ() {
        PopupWindow popupWindow = this.a;
        if (popupWindow != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                C1ES9 c1es9 = this.i;
                if (c1es9 != null) {
                    c1es9.LIZ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.SelectCursorView", "dis", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void setChangeListener(C1ES9 c1es9) {
        this.i = c1es9;
    }

    public void setOutArea(boolean z) {
        this.f4811m = z;
    }

    public void setTouchMoveListener(C1ES8 c1es8) {
        this.h = c1es8;
    }

    public void setIsStartCursor(boolean z) {
        this.e = z;
        this.f = z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f4811m) {
            return;
        }
        int i = this.n;
        canvas.drawCircle(i + r1, i + r1, this.g, this.b);
        if (this.e) {
            int i2 = this.n;
            int i3 = this.g;
            canvas.drawRect(i2 + i3, i2, (i3 * 2) + i2, i2 + i3, this.c);
        } else {
            int i4 = this.n;
            int i5 = this.g;
            canvas.drawRect(i4, i4, i4 + i5, i4 + i5, this.c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.1ES8 r0 = r6.h
            r5 = 1
            if (r0 == 0) goto L23
            float r0 = r7.getRawX()
            int r4 = (int) r0
            int r0 = r6.k
            int r4 = r4 + r0
            float r0 = r7.getRawY()
            int r3 = (int) r0
            int r0 = r6.l
            int r3 = r3 - r0
            int r1 = r7.getAction()
            r2 = 2
            if (r1 == 0) goto L3d
            if (r1 == r5) goto L30
            if (r1 == r2) goto L28
            r0 = 3
            if (r1 == r0) goto L30
        L23:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto L8b
            goto L6c
        L28:
            X.1ES8 r1 = r6.h
            boolean r0 = r6.f
            r1.LIZ(r4, r3, r0, r5)
            goto L23
        L30:
            r2 = 0
            r6.d = r2
            boolean r1 = r6.f
            r6.e = r1
            X.1ES8 r0 = r6.h
            r0.LIZ(r4, r3, r1, r2)
            goto L23
        L3d:
            r6.d = r5
            boolean r0 = r6.e
            if (r0 == 0) goto L61
            int r1 = r6.getWidth()
            float r0 = r7.getX()
            int r0 = (int) r0
            int r1 = r1 - r0
            int r0 = r6.n
            int r1 = r1 - r0
            r6.k = r1
        L52:
            float r0 = r7.getY()
            int r1 = (int) r0
            int r0 = r6.n
            int r1 = r1 - r0
            int r0 = r6.j
            int r0 = r0 / r2
            int r1 = r1 + r0
            r6.l = r1
            goto L23
        L61:
            int r1 = r6.n
            float r0 = r7.getX()
            int r0 = (int) r0
            int r1 = r1 - r0
            r6.k = r1
            goto L52
        L6c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8a
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L7e
            return r5
        L7e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.tex71.com3.sel.SelectCursorView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_common_textview_component_selector_SelectCursorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8a:
            return r5
        L8b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1ES7.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public C1ES7(Context context, int i) {
        super(context);
        int i2 = (int) ((8.0f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        this.g = i2;
        this.f4811m = false;
        int i3 = (int) ((12.0f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        this.n = i3;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(i);
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setColor(i);
        PopupWindow popupWindow = new PopupWindow(this);
        this.a = popupWindow;
        popupWindow.setClippingEnabled(false);
        int i4 = (i2 * 2) + (i3 * 2);
        this.a.setWidth(i4);
        this.a.setHeight(i4);
        this.a.setFocusable(false);
        this.a.setOutsideTouchable(true);
        this.a.setTouchInterceptor(new ATListenerS653S0100000_49(this, 14));
    }
}
