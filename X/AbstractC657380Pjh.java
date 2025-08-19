package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.lang.reflect.Field;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Pjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC657380Pjh extends AbstractC657390Pji implements InterfaceC650950PYk {
    public static final C657420Pjl Companion = new Object() { // from class: X.0Pjl
    };
    public AsyncContext _async_context;
    public int businessVisible;
    public boolean isVHPaused;
    public boolean isVHSelected;

    public boolean com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousSurfaceAdapterView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC657390Pji, X.AbstractC657490Pjs, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousSurfaceAdapterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // X.InterfaceC650950PYk
    public void onVHPaused() {
        this.isVHPaused = true;
    }

    @Override // X.InterfaceC650950PYk
    public void onVHResume() {
        this.isVHPaused = false;
    }

    @Override // X.InterfaceC650950PYk
    public void onVHSelected() {
        this.isVHSelected = true;
    }

    @Override // X.InterfaceC650950PYk
    public void onVHUnSelected() {
        this.isVHSelected = false;
    }

    @Override // X.InterfaceC650950PYk
    public boolean isVHPaused() {
        return this.isVHPaused;
    }

    @Override // X.InterfaceC650950PYk
    public boolean isVHSelected() {
        return this.isVHSelected;
    }

    @Override // X.InterfaceC650950PYk
    public void onVHUnBind() {
        this.isVHSelected = false;
        this.isVHPaused = false;
    }

    private final void checkAbnormalSurfaceViewCaseForAndroid13() {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAbnormalSurfaceViewCaseForAndroid13: isVHSelected=");
        sb.append(this.isVHSelected);
        ALogger.i("SurfaceAdapterView", StringBuilderCache.release(sb));
        if (this.isVHSelected) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Pjj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                AbstractC657380Pjh abstractC657380Pjh = this.a;
                if (!abstractC657380Pjh.isVHSelected) {
                    abstractC657380Pjh.checkAbnormalSurfaceViewCase();
                }
            }
        }, 100L);
    }

    private final Rect getSurfaceViewPos() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Object obj;
        try {
            Class<? super Object> superclass = getClass().getSuperclass();
            if (superclass != null) {
                declaredField = superclass.getDeclaredField("mRTLastReportedPosition");
            } else {
                declaredField = null;
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            if (declaredField == null) {
                obj = null;
            } else {
                obj = declaredField.get(this);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Rect");
            return (Rect) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.glc2", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void checkAbnormalSurfaceViewCase() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Rect surfaceViewPos = getSurfaceViewPos();
        int screenWidth = DeviceUtils.getScreenWidth(getContext());
        if (surfaceViewPos != null && surfaceViewPos.centerX() < screenWidth) {
            setVisibility(8);
            if (Build.VERSION.SDK_INT < 33) {
                setVisibility(0);
            }
        }
    }

    public void setBusinessVisible(int i) {
        this.businessVisible = i;
    }

    public AbstractC657380Pjh(Context context) {
        super(context);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.surfaceDestroyed(holder);
        detachFromWindow("surfaceDestroyed");
    }

    @Override // X.InterfaceC650950PYk
    public void attachFromWindow(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(", attachFromWindow: msg=");
        sb.append(log);
        ALogger.i("SurfaceAdapterView", StringBuilderCache.release(sb));
        if (getVisibility() != 0) {
            setVisibility(0);
        }
    }

    @Override // X.InterfaceC650950PYk
    public void detachFromWindow(String log) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(log, "log");
        if (getVisibility() == 8) {
            return;
        }
        setVisibility(8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(", detachFromWindow: msg=");
        sb.append(log);
        ALogger.i("SurfaceAdapterView", StringBuilderCache.release(sb));
        checkAbnormalSurfaceViewCase();
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Pjk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                this.a.checkAbnormalSurfaceViewCase();
            }
        }, 100L);
    }

    public AbstractC657380Pjh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // X.AbstractC657490Pjs, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        super.onSurfaceCreated(gl10, eGLConfig);
        checkAbnormalSurfaceViewCaseForAndroid13();
    }

    public static boolean com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousSurfaceAdapterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbstractC657380Pjh abstractC657380Pjh, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC657380Pjh.com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousSurfaceAdapterView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC657380Pjh);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.glc2", "com_bytedance_android_live_ktv_common_canvasgl_glview_GLContinuousSurfaceAdapterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC657490Pjs, android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        super.onSurfaceChanged(gl10, i, i2);
    }
}
