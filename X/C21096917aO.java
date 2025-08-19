package X;

import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21096917aO {
    public final Map<String, IDressModelWrapper> LIZ = new LinkedHashMap();
    public final Map<String, C0PWU> LIZIZ = new LinkedHashMap();
    public final Map<Integer, Map<String, C0PWU>> LIZJ = new LinkedHashMap();

    public final void LIZ(List<? extends IDressModelWrapper> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (IDressModelWrapper iDressModelWrapper : list) {
            IDressModel decoded = iDressModelWrapper.getDecoded();
            String dressId = decoded.getDressId();
            int dressType = decoded.getDressType();
            if (dressId.length() > 0) {
                this.LIZ.put(dressId, iDressModelWrapper);
                C0PWU c0pwuLIZ = C21197517qc.LIZ(decoded);
                this.LIZIZ.put(dressId, c0pwuLIZ);
                if (!this.LIZJ.containsKey(Integer.valueOf(dressType))) {
                    this.LIZJ.put(Integer.valueOf(dressType), new LinkedHashMap());
                }
                Map map = (Map) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(dressType));
                if (map != null) {
                    map.put(dressId, c0pwuLIZ);
                }
            }
        }
    }
}
