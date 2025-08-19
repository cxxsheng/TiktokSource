package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;

/* renamed from: X.0Pji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC657390Pji extends AbstractC657490Pjs {
    public AsyncContext _async_context;

    public boolean com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC657490Pjs
    public abstract void onGLDraw(InterfaceC656450PiC interfaceC656450PiC);

    @Override // X.AbstractC657490Pjs, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // X.AbstractC657490Pjs
    public void init() {
        super.init();
        setRenderMode(0);
    }

    public AbstractC657390Pji(Context context) {
        super(context);
    }

    public AbstractC657390Pji(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbstractC657390Pji abstractC657390Pji, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC657390Pji.com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC657390Pji);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.GLContinuousView", "com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
