package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0XDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class SurfaceHolderCallbackC849240XDb extends SurfaceView implements SurfaceHolder.Callback, InterfaceC1908507Su {
    public AsyncContext _async_context;
    public final ArrayList<AbsBarrageController> a;
    public AbsBarrageController b;
    public boolean c;
    public final SurfaceHolder d;
    public boolean e;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<AbsBarrageController> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIIL();
        }
    }

    public final void LIZJ() {
        SurfaceHolder surfaceHolder;
        Canvas canvasLockCanvas;
        if (this.e && (surfaceHolder = this.d) != null && (canvasLockCanvas = surfaceHolder.lockCanvas()) != null) {
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                AbsBarrageController absBarrageController = this.a.get(i);
                absBarrageController.LIZLLL(canvasLockCanvas);
                absBarrageController.LIZJ(canvasLockCanvas);
            }
            SurfaceHolder surfaceHolder2 = this.d;
            if (surfaceHolder2 != null) {
                surfaceHolder2.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    @Override // X.InterfaceC1908507Su
    public void setEnableTouch(boolean z) {
        this.c = z;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.e = false;
    }

    @Override // X.InterfaceC1908507Su
    public final void LIZ(AbsBarrageController absBarrageController) {
        if (absBarrageController != null) {
            this.a.remove(absBarrageController);
        }
    }

    @Override // X.InterfaceC1908507Su
    public final void LIZIZ(AbsBarrageController absBarrageController) {
        int size = this.a.size();
        if (absBarrageController != null) {
            this.a.add(size, absBarrageController);
        }
    }

    public SurfaceHolderCallbackC849240XDb(Context context) {
        super(context, null, 0);
        this.a = new ArrayList<>();
        this.c = true;
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        SurfaceHolder holder = getHolder();
        this.d = holder;
        if (holder != null) {
            CallbackContextCarrier.captureAndSet(this);
            holder.addCallback(this);
            holder.setFormat(-2);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Canvas canvasLockCanvas;
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.e = true;
            SurfaceHolder surfaceHolder2 = this.d;
            if (surfaceHolder2 != null && (canvasLockCanvas = surfaceHolder2.lockCanvas()) != null) {
                canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                SurfaceHolder surfaceHolder3 = this.d;
                if (surfaceHolder3 != null) {
                    surfaceHolder3.unlockCanvasAndPost(canvasLockCanvas);
                }
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 == 0) goto L52
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L2b
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 == r0) goto L22
        L13:
            boolean r3 = super.onTouchEvent(r7)
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L76
            boolean r5 = r0.booleanValue()
            goto L57
        L22:
            com.ss.ugc.live.barrage.controller.AbsBarrageController r0 = r6.b
            if (r0 == 0) goto L13
            boolean r3 = r0.LJIIJ(r7)
            goto L17
        L2b:
            com.ss.ugc.live.barrage.controller.AbsBarrageController r0 = r6.b
            if (r0 == 0) goto L13
            r1 = 0
            boolean r3 = r0.LJIIJ(r7)     // Catch: java.lang.Throwable -> L7e
            r6.b = r1
            goto L17
        L37:
            java.util.ArrayList<com.ss.ugc.live.barrage.controller.AbsBarrageController> r0 = r6.a
            java.util.Iterator r2 = r0.iterator()
        L3d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L13
            java.lang.Object r1 = r2.next()
            com.ss.ugc.live.barrage.controller.AbsBarrageController r1 = (com.ss.ugc.live.barrage.controller.AbsBarrageController) r1
            boolean r0 = r1.LJIIJ(r7)
            if (r0 == 0) goto L3d
            r6.b = r1
            goto L17
        L52:
            boolean r3 = super.onTouchEvent(r7)
            goto L17
        L57:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L69
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L75
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L69
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L75
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L69
            return r5
        L69:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.u.l.bar.v.SurfaceBarrageLayout"
            java.lang.String r0 = "com_ss_ugc_live_barrage_view_SurfaceBarrageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L75:
            return r5
        L76:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        L7e:
            r0 = move-exception
            r6.b = r1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.SurfaceHolderCallbackC849240XDb.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
