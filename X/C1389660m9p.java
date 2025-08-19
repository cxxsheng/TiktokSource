package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0m9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389660m9p implements ByteXGenericLifecycleObserver {
    public final boolean a = true;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onAppForegroundEvent();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onAppBackgroundEvent();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onAppBackgroundEvent() {
        this.d = true;
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onAppForegroundEvent() {
        Function0<Unit> function0;
        if ((!this.a || this.d) && (function0 = this.b) != null) {
            function0.invoke();
        }
    }

    public final void LIZ(Function0<Unit> function0, Function0<Unit> function02) {
        this.b = function0;
        this.c = function02;
        try {
            ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.lif.app48", "obs", "java/lang/RuntimeException", ProfileManager.VERSION);
            C1771850w6G.LIZJ("AppBackgroundLifecycleObserver", "observe app lifecycle failed");
        }
    }
}
