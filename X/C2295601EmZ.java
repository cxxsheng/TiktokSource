package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295601EmZ implements InterfaceC898860Z7x {
    public final ExecutorService LIZ;
    public final AsyncBindManager<?> LIZIZ;

    @Override // X.InterfaceC898860Z7x
    public final RecyclerView.ViewHolder LIZ(int i) {
        C2295431EmI<?> c2295431EmILIZJ;
        Future<C2295481EmN<RecyclerView.ViewHolder>> future;
        Future<C2295481EmN<RecyclerView.ViewHolder>> future2;
        C2295481EmN<RecyclerView.ViewHolder> c2295481EmN;
        AsyncBindManager<?> asyncBindManager = this.LIZIZ;
        if (asyncBindManager != null && (c2295431EmILIZJ = asyncBindManager.LJIIIIZZ.LIZJ(i)) != null && (future = c2295431EmILIZJ.LJI) != null && future.isDone() && (future2 = c2295431EmILIZJ.LJI) != null && (c2295481EmN = future2.get()) != null) {
            return c2295481EmN.LIZ;
        }
        return null;
    }

    public C2295601EmZ(ExecutorService executor, AsyncBindManager asyncBindManager) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ = executor;
        this.LIZIZ = asyncBindManager;
    }

    public final void LIZJ(int i, Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        AsyncBindManager<?> asyncBindManager = this.LIZIZ;
        if (asyncBindManager != null) {
            asyncBindManager.LJ(i, new IndividualBindConfig(false, false, false, false, null, null, null, null, null, 1022), trigger);
        }
    }

    @Override // X.InterfaceC898860Z7x
    public final C898800Z7r LIZIZ(int i, IndividualBindConfig config, Trigger trigger) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        AsyncBindManager<?> asyncBindManager = this.LIZIZ;
        if (asyncBindManager != null) {
            return asyncBindManager.LJ(i, config, trigger);
        }
        return new C898800Z7r(false, "asyncBindManager is null.");
    }
}
