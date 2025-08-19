package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.plugins.PrefetchPlugin;
import com.bytedance.pia.core.worker.Worker;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332511GBy implements C1GD2<C1982807ix, Unit> {
    public static final PiaMethod<C1982807ix, Unit> LIZ = new PiaMethod<>("pia.postWorkerMessage", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDJ
        @Override // X.C1G1G
        public final Object create() {
            return new C2332511GBy();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, C1GCX resolve, C2332751GCw reject) {
        PrefetchPlugin prefetchPlugin;
        C2332351GBi c2332351GBi;
        Worker worker;
        Worker.Status status;
        C1982807ix params = (C1982807ix) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (params.LIZ() == null) {
            reject.accept(new PiaMethod.InvalidParamsError("Parameter 'data' requested!"));
            return;
        }
        C2332381GBl c2332381GBl = bridge.LIZIZ;
        Intrinsics.checkNotNull(c2332381GBl, "null cannot be cast to non-null type com.bytedance.pia.core.runtime.PiaRuntime");
        AbstractC2332661GCn abstractC2332661GCnLJFF = ((C2332391GBm) c2332381GBl).LJFF("prefetch");
        if ((abstractC2332661GCnLJFF instanceof PrefetchPlugin) && (prefetchPlugin = (PrefetchPlugin) abstractC2332661GCnLJFF) != null && (c2332351GBi = prefetchPlugin.LIZLLL) != null && (worker = c2332351GBi.LIZIZ) != null && (status = worker.LJIJJLI) != null) {
            int i = C1GCP.LIZ[status.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        reject.accept(new PiaMethod.Error("{\"state\":\"terminate\"}"));
                        return;
                    }
                } else {
                    reject.accept(new PiaMethod.Error("{\"state\":\"fetching\"}"));
                    return;
                }
            } else {
                String strLIZ = params.LIZ();
                if (worker.LIZ()) {
                    worker.LJIILIIL.postMessage(strLIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(worker.LJII);
                    sb.append("Post message to worker (Message: ");
                    sb.append(strLIZ);
                    sb.append(")");
                    C1GBK.LJFF(StringBuilderCache.release(sb));
                }
                resolve.accept(Unit.INSTANCE);
                return;
            }
        }
        reject.accept(new PiaMethod.Error("{\"state\":\"unusable\"}"));
    }
}
