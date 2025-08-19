package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0uWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711150uWM implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ List a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            pause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            stop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((RipsServiceLogic) it.next()).onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pause() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((RipsServiceLogic) it.next()).onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((RipsServiceLogic) it.next()).onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void stop() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((RipsServiceLogic) it.next()).onStop();
        }
    }

    public C1711150uWM(List list) {
        this.a = list;
    }
}
