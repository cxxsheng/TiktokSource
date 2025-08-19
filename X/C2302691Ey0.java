package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ey0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302691Ey0 {
    public final List<C2302601Exr> LIZ = new ArrayList();
    public boolean LIZIZ = true;

    public final C2302591Exq LIZIZ() {
        List<C2302601Exr> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (C2302601Exr c2302601Exr : list) {
            if (c2302601Exr instanceof C2302591Exq) {
                arrayList.add(c2302601Exr);
            }
        }
        return (C2302591Exq) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        List<C2302601Exr> list = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof C2302611Exs) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C2302611Exs) it2.next()).LIZJ);
        }
        jSONObject.put("illegal_params", new JSONArray((Collection) arrayList2));
        C2302591Exq c2302591ExqLIZIZ = LIZIZ();
        if (c2302591ExqLIZIZ != null) {
            jSONObject.put("extra_rule", c2302591ExqLIZIZ.LIZ);
        }
    }
}
