package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Pjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractSurfaceHolderCallbackC657340Pjd extends SurfaceView implements SurfaceHolder.Callback, InterfaceC650950PYk {
    public AsyncContext _async_context;
    public boolean a;
    public boolean b;
    public SurfaceHolder c;
    public int d;

    @Override // X.InterfaceC650950PYk
    public final void onVHPaused() {
        this.b = true;
    }

    @Override // X.InterfaceC650950PYk
    public final void onVHResume() {
        this.b = false;
    }

    @Override // X.InterfaceC650950PYk
    public final void onVHSelected() {
        this.a = true;
    }

    @Override // X.InterfaceC650950PYk
    public final void onVHUnSelected() {
        this.a = false;
    }

    public void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public final SurfaceHolder getSurfaceHolder() {
        return this.c;
    }

    @Override // X.InterfaceC650950PYk
    public final boolean isVHPaused() {
        return this.b;
    }

    @Override // X.InterfaceC650950PYk
    public final boolean isVHSelected() {
        return this.a;
    }

    @Override // X.InterfaceC650950PYk
    public final void onVHUnBind() {
        this.a = false;
        this.b = false;
    }

    public final void LIZIZ() {
        setZOrderOnTop(true);
        getHolder().setFormat(-3);
        SurfaceHolder holder = getHolder();
        this.c = holder;
        if (holder != null) {
            CallbackContextCarrier.captureAndSet(this);
            holder.addCallback(this);
        }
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.con60", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Rect surfaceViewPos = getSurfaceViewPos();
        int screenWidth = DeviceUtils.getScreenWidth(getContext());
        if (surfaceViewPos != null && surfaceViewPos.centerX() < screenWidth) {
            setVisibility(8);
            if (Build.VERSION.SDK_INT < 33 && this.d == 0) {
                setVisibility(0);
            }
        }
    }

    public void setBusinessVisible(int i) {
        this.d = i;
    }

    public final void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.c = surfaceHolder;
    }

    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        detachFromWindow("surfaceDestroyed");
    }

    @Override // X.InterfaceC650950PYk
    public final void attachFromWindow(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(", attachFromWindow: msg=");
        sb.append(log);
        ALogger.i("SurfaceAdapterView", StringBuilderCache.release(sb));
        if (getVisibility() != 0 && this.d == 0) {
            setVisibility(0);
        }
    }

    @Override // X.InterfaceC650950PYk
    public final void detachFromWindow(String log) {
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
        LIZ();
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Pjf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                this.a.LIZ();
            }
        }, 100L);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.con60", "com_bytedance_android_live_ktv_common_view_ContinuousSurfaceAdapterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (Build.VERSION.SDK_INT >= 33 && !this.a) {
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Pje
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd = this.a;
                        if (!abstractSurfaceHolderCallbackC657340Pjd.a) {
                            abstractSurfaceHolderCallbackC657340Pjd.LIZ();
                        }
                    }
                }, 100L);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractSurfaceHolderCallbackC657340Pjd(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ();
    }
}
