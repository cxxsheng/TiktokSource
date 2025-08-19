package X;

import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.google.gson.JsonObject;

/* renamed from: X.1GCC, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCC implements C1GD2<C1GDU, Void> {
    public static final PiaMethod<C1GDU, Void> LIZ = new PiaMethod<>("pia.internal.cache.updateManifest", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDk
        @Override // X.C1G1G
        public final Object create() {
            return new C1GCC();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        JsonObject jsonObject = ((C1GDU) obj).LIZ;
        if (jsonObject == null) {
            c2332751GCw.accept(new PiaMethod.InvalidParamsError("'manifest' must bu not null!"));
        } else {
            c1gct.LIZIZ.LJIILL.LIZIZ("manifest", jsonObject);
            c1gcx.accept(null);
        }
    }
}
