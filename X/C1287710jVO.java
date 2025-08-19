package X;

import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287710jVO extends AbstractWindowCallbackC1907180zcX {
    public final /* synthetic */ Window b;
    public final /* synthetic */ MainThreadMonitor c;

    @Override // X.AbstractWindowCallbackC1907180zcX, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListenerRemove;
        try {
            if (Build.VERSION.SDK_INT >= 24 && (onFrameMetricsAvailableListenerRemove = this.c.LJIILLIIL.remove(this.b)) != null) {
                this.b.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListenerRemove);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor$4", "odet2fwi", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        MainThreadMonitor mainThreadMonitor = this.c;
        if (!mainThreadMonitor.LJI) {
            mainThreadMonitor.LIZIZ.LIZ(keyEvent.getEventTime());
        }
        return this.a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MainThreadMonitor mainThreadMonitor = this.c;
        if (!mainThreadMonitor.LJI) {
            mainThreadMonitor.LIZIZ.LIZ(motionEvent.getEventTime());
        }
        return this.a.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1287710jVO(MainThreadMonitor mainThreadMonitor, Window.Callback callback, Window window) {
        super(callback);
        this.c = mainThreadMonitor;
        this.b = window;
    }
}
