package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6E, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6E implements ByteXGenericLifecycleObserver {
    public boolean a;
    public Function0<Unit> b;
    public boolean c;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void afterStopRun() {
        this.a = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            afterResumeRun();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            afterStopRun();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void afterResumeRun() {
        this.a = true;
        Function0<Unit> function0 = this.b;
        if (function0 != null) {
            function0.invoke();
            this.b = null;
            this.c = true;
        }
    }

    public final void LIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.a) {
            runnable.invoke();
            this.c = true;
        } else {
            this.b = runnable;
        }
    }
}
