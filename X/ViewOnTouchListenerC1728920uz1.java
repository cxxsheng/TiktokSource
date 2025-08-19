package X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ViewOnTouchListenerC1728920uz1 implements View.OnTouchListener {
    public final View a;
    public final Handler b;
    public final RunnableC1728930uz2 c;
    public final int d;
    public boolean e;
    public final RunnableC1728940uz3 f;
    public float g;
    public float h;
    public final float i;
    public boolean j;
    public InterfaceC1718350uhy k;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0uz3] */
    public ViewOnTouchListenerC1728920uz1(View touchView) {
        Intrinsics.checkNotNullParameter(touchView, "touchView");
        this.a = touchView;
        Context context = touchView.getContext();
        Handler handler = touchView.getHandler();
        if (handler == null) {
            handler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(handler, "LongTouchScrollDeliver_<init>");
        }
        this.b = handler;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(touchView, this);
        this.c = new RunnableC1728930uz2(this);
        this.d = 300;
        this.f = new Runnable() { // from class: X.0uz3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.performLongClick();
                this.a.e = true;
            }
        };
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            int r0 = r8.d
            r3 = 0
            if (r0 <= 0) goto L4d
            r2 = 0
            if (r10 == 0) goto Ld0
            float r7 = r10.getX()
            float r6 = r10.getY()
            int r0 = r10.getAction()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r4 = 1
            if (r5 == 0) goto L3c
            int r0 = r5.intValue()
            if (r0 != 0) goto L4e
            r8.j = r4
            android.os.Handler r7 = r8.b
            X.0uz2 r6 = r8.c
            int r0 = r8.d
            long r0 = (long) r0
            r4 = 16
            long r0 = r0 - r4
            r7.postDelayed(r6, r0)
            android.os.Handler r5 = r8.b
            X.0uz3 r4 = r8.f
            int r0 = r8.d
            long r0 = (long) r0
            r5.postDelayed(r4, r0)
            r8.e = r3
        L3c:
            if (r10 == 0) goto Ld0
            float r0 = r10.getX()
        L42:
            r8.g = r0
            if (r10 == 0) goto L4a
            float r2 = r10.getY()
        L4a:
            r8.h = r2
            r3 = 1
        L4d:
            return r3
        L4e:
            int r1 = r5.intValue()
            r0 = 2
            if (r1 != r0) goto L8b
            boolean r0 = r8.e
            if (r0 == 0) goto L6a
            android.view.View r0 = r8.a
            android.view.ViewParent r0 = r0.getParent()
            r0.requestDisallowInterceptTouchEvent(r4)
            X.0uhy r0 = r8.k
            if (r0 == 0) goto L3c
            r0.onLongTouchEvent(r10)
            goto L3c
        L6a:
            float r0 = r8.g
            float r7 = r7 - r0
            float r1 = r8.i
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L7a
            float r0 = r8.h
            float r6 = r6 - r0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L3c
        L7a:
            android.os.Handler r1 = r8.b
            X.0uz2 r0 = r8.c
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            android.os.Handler r1 = r8.b
            X.0uz3 r0 = r8.f
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            r8.e = r3
            goto L3c
        L8b:
            int r0 = r5.intValue()
            if (r0 != r4) goto Lb5
            r8.j = r3
            android.os.Handler r1 = r8.b
            X.0uz2 r0 = r8.c
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            android.os.Handler r1 = r8.b
            X.0uz3 r0 = r8.f
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            boolean r0 = r8.e
            if (r0 == 0) goto Laf
            r8.e = r3
            X.0uhy r0 = r8.k
            if (r0 == 0) goto L3c
            r0.onLongTouchEvent(r10)
            goto L3c
        Laf:
            X.0uz2 r0 = r8.c
            r0.run()
            goto L3c
        Lb5:
            int r1 = r5.intValue()
            r0 = 3
            if (r1 != r0) goto L3c
            r8.j = r3
            android.os.Handler r1 = r8.b
            X.0uz2 r0 = r8.c
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            android.os.Handler r1 = r8.b
            X.0uz3 r0 = r8.f
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
            r8.e = r3
            goto L3c
        Ld0:
            r0 = 0
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1728920uz1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
