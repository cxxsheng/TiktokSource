package X;

import android.text.TextUtils;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.worker.Worker;

/* renamed from: X.1GC8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GC8 implements C1GD2<C2332821GDd, Void> {
    public static final PiaMethod<C2332821GDd, Void> LIZ = new PiaMethod<>("pia.internal.worker.terminate", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDj
        @Override // X.C1G1G
        public final Object create() {
            return new C1GC8();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        Worker worker;
        C2332821GDd c2332821GDd = (C2332821GDd) obj;
        if (TextUtils.isEmpty(c2332821GDd.LIZ)) {
            c2332751GCw.accept(new PiaMethod.InvalidParamsError("Parameter 'worker' is required!"));
            return;
        }
        C2332381GBl c2332381GBl = c1gct.LIZIZ;
        Object obj2 = c2332381GBl.get(c2332821GDd.LIZ);
        if ((obj2 instanceof Worker) && (worker = (Worker) obj2) != null) {
            worker.LJII(null);
            c2332381GBl.remove(c2332821GDd.LIZ);
            c1gcx.accept(null);
            return;
        }
        c2332751GCw.accept(new PiaMethod.Error(-10004));
    }
}
