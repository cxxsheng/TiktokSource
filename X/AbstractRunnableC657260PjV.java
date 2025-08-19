package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractRunnableC657260PjV extends AbstractSurfaceHolderCallbackC657340Pjd implements Runnable {
    public AsyncContext _async_context;
    public CallbackRunnable _d_p;
    public boolean e;
    public TransmitThread f;
    public Canvas g;
    public final int h;

    public abstract void LIZJ(Canvas canvas);

    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0006 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractRunnableC657260PjV.run():void");
    }

    @Override // X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.surfaceDestroyed(holder);
        this.e = false;
        TransmitThread transmitThread = this.f;
        if (transmitThread != null) {
            transmitThread.interrupt();
        }
    }

    @Override // X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.ktv2", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_KtvHwDrawBaseSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.surfaceCreated(holder);
            holder.setFormat(-3);
            this.e = true;
            TransmitThread transmitThread = new TransmitThread(this);
            this.f = transmitThread;
            ThreadMethodProxy.start(transmitThread);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractRunnableC657260PjV(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
        this.h = 1000 / ((Number) KtvSettingHelper.LJJJLL.getValue()).intValue();
        LIZIZ();
    }
}
