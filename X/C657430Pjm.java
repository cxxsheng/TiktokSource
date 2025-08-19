package X;

import android.content.Context;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657430Pjm extends AbstractSurfaceHolderCallbackC657340Pjd {
    public AsyncContext _async_context;
    public InterfaceC657450Pjo e;
    public final TransmitHandler f;
    public final RunnableC657440Pjn g;

    @Override // X.InterfaceC650950PYk
    public final String name() {
        return "SmoothEnterSurfaceView";
    }

    public final void setBusinessVisibale(boolean z) {
    }

    public final InterfaceC657450Pjo getSmoothEnterCallback() {
        return this.e;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.postDelayed(this.g, 300L);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC657450Pjo interfaceC657450Pjo = this.e;
        if (interfaceC657450Pjo != null) {
            interfaceC657450Pjo.LIZIZ();
        }
        super.onDetachedFromWindow();
    }

    public final void setSmoothEnterCallback(InterfaceC657450Pjo interfaceC657450Pjo) {
        this.e = interfaceC657450Pjo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Pjn] */
    public C657430Pjm(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SmoothEnterSurfaceView_<init>_mHandler");
        this.f = transmitHandler;
        this.g = new Runnable() { // from class: X.0Pjn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC657450Pjo smoothEnterCallback = this.a.getSmoothEnterCallback();
                if (smoothEnterCallback != null) {
                    smoothEnterCallback.LIZ();
                }
            }
        };
    }

    @Override // X.AbstractSurfaceHolderCallbackC657340Pjd, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.mv.SmoothEnterSurfaceView", "com_bytedance_android_livesdk_ktvimpl_mv_SmoothEnterSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
