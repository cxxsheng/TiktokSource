package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0LWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548470LWg {
    public final Lifecycle LIZ;
    public final Lifecycle.State LIZIZ;
    public final C548500LWj LIZJ;
    public final C548480LWh LIZLLL;

    public final void LIZ() {
        this.LIZ.removeObserver(this.LIZLLL);
        C548500LWj c548500LWj = this.LIZJ;
        c548500LWj.LIZIZ = true;
        c548500LWj.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0LWh, androidx.lifecycle.LifecycleObserver] */
    public C548470LWg(Lifecycle lifecycle, Lifecycle.State minState, C548500LWj dispatchQueue, final Job parentJob) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minState, "minState");
        Intrinsics.checkNotNullParameter(dispatchQueue, "dispatchQueue");
        Intrinsics.checkNotNullParameter(parentJob, "parentJob");
        this.LIZ = lifecycle;
        this.LIZIZ = minState;
        this.LIZJ = dispatchQueue;
        ?? r2 = new LifecycleEventObserver() { // from class: X.0LWh
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                C548470LWg this$0 = this.a;
                Job parentJob2 = parentJob;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(parentJob2, "$parentJob");
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "<anonymous parameter 1>");
                if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    Job.DefaultImpls.cancel$default(parentJob2, (CancellationException) null, 1, (Object) null);
                    this$0.LIZ();
                    return;
                }
                if (source.getLifecycle().getCurrentState().compareTo(this$0.LIZIZ) < 0) {
                    this$0.LIZJ.LIZ = true;
                    return;
                }
                C548500LWj c548500LWj = this$0.LIZJ;
                if (!c548500LWj.LIZ) {
                    return;
                }
                if (!c548500LWj.LIZIZ) {
                    c548500LWj.LIZ = false;
                    c548500LWj.LIZ();
                } else {
                    "Cannot resume a finished dispatcher".toString();
                    throw new IllegalStateException("Cannot resume a finished dispatcher");
                }
            }
        };
        this.LIZLLL = r2;
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            Job.DefaultImpls.cancel$default(parentJob, (CancellationException) null, 1, (Object) null);
            LIZ();
        } else {
            lifecycle.addObserver(r2);
        }
    }
}
