package X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0qIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549030qIs extends C1GYV {
    public final List<Map<String, Object>> LIZ;

    public C1549030qIs(List<Map<String, Object>> list) {
        this.LIZ = list;
    }

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((Map) it.next()).entrySet()) {
                C1GVX.LJII(jSONObject, (String) entry.getKey(), entry.getValue());
            }
        }
    }
}
