package X;

import Y.ACallableS31S0201000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gV3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172180gV3 implements LifecycleEventObserver {
    public volatile int a;
    public final /* synthetic */ FragmentActivity b;

    public C1172180gV3(FragmentActivity fragmentActivity) {
        this.b = fragmentActivity;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_PAUSE) {
            this.a++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" pause, clear permission cache");
            CachalotALog.LJ("LocationPermissionPerfOpt", StringBuilderCache.release(sb));
            C1178600gfP.LIZJ = null;
            C1178600gfP.LIZLLL = null;
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            Task.callInBackground(new ACallableS31S0201000_26(this.a, this, this.b, 3));
        } else {
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            C1178600gfP.LIZIZ.remove(this.b);
            this.b.getLifecycle().removeObserver(this);
        }
    }
}
