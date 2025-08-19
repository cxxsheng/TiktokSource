package X;

import android.text.TextUtils;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import java.util.List;

/* renamed from: X.1GCB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCB implements C1GD2<C21686719nK, Void> {
    public static final PiaMethod<C21686719nK, Void> LIZ = new PiaMethod<>("pia.internal.tracing.set", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDn
        @Override // X.C1G1G
        public final Object create() {
            return new C1GCB();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        Long l;
        C2332381GBl c2332381GBl = c1gct.LIZIZ;
        List<C21686619nJ> list = ((C21686719nK) obj).LIZ;
        if (list != null) {
            for (C21686619nJ c21686619nJ : list) {
                if (!TextUtils.isEmpty(c21686619nJ.LIZ) && (l = c21686619nJ.LIZIZ) != null) {
                    c2332381GBl.LJIJ.LIZ(l.longValue(), c21686619nJ.LIZ);
                }
            }
        }
        c1gcx.accept(null);
    }
}
