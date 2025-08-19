package X;

import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.pia.core.worker.Worker;
import com.google.gson.JsonElement;

/* renamed from: X.1GBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332521GBz implements C1GD2<C1GDB, Void> {
    public static final PiaMethod<C1GDB, Void> LIZ = new PiaMethod<>("pia.internal.worker.postMessage", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDh
        @Override // X.C1G1G
        public final Object create() {
            return new C2332521GBz();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        Worker worker;
        C1GDB c1gdb = (C1GDB) obj;
        JsonElement jsonElement = c1gdb.LIZIZ;
        if (jsonElement != null && jsonElement.isJsonObject()) {
            C2332381GBl c2332381GBl = c1gct.LIZIZ;
            Object obj2 = c2332381GBl.get(c1gdb.LIZ);
            if ((obj2 instanceof Worker) && (worker = (Worker) obj2) != null && worker.LIZ()) {
                worker.LJFF.sendWorkerMessage(WorkerUtils.LIZIZ(c1gdb.LIZIZ.getAsJsonObject()));
                c1gcx.accept(null);
                return;
            } else {
                c2332751GCw.accept(new PiaMethod.Error(-10004));
                c2332381GBl.remove(c1gdb.LIZ);
                return;
            }
        }
        c2332751GCw.accept(new PiaMethod.InvalidParamsError("Parameter 'message' is required!"));
    }
}
