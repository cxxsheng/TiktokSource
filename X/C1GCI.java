package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.GsonUtils;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1GCI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCI implements C1GD2<C2332961GDr, C1GDY> {
    public static final PiaMethod<C2332961GDr, C1GDY> LIZ = new PiaMethod<>("pia.internal.tracing.get", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDm
        @Override // X.C1G1G
        public final Object create() {
            return new C1GCI();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        C1GCJ c1gcj = c1gct.LIZIZ.LJIIZILJ;
        boolean z = ((C2332961GDr) obj).LIZ;
        c1gcj.getClass();
        final JsonArray asJsonArray = GsonProtectorUtils.toJsonTree(GsonUtils.LIZIZ(), c1gcj.LIZ).getAsJsonArray();
        if (z) {
            ((CopyOnWriteArrayList) c1gcj.LIZ).clear();
        }
        c1gcx.accept(new Object(asJsonArray) { // from class: X.1GDY

            @SerializedName("tracing")
            public final JsonArray LIZ;

            {
                this.LIZ = asJsonArray;
            }
        });
    }
}
