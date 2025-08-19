package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.json.JSONObject;

/* renamed from: X.14UZ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UZ {
    /* JADX WARN: Type inference failed for: r0v3, types: [X.14Ua] */
    public static C20314514Ua LIZ(List list) {
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C14UT.LIZ((String) it.next()));
        }
        return new C14UY(arrayList) { // from class: X.14Ua
            public static final /* synthetic */ int LIZIZ = 0;
            public final List<C14UX> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = arrayList;
            }

            @Override // X.C14UX
            public final boolean LIZ(JSONObject jSONObject) {
                Iterator<C14UX> it2 = this.LIZ.iterator();
                while (it2.hasNext()) {
                    if (!it2.next().LIZ(jSONObject)) {
                        return false;
                    }
                }
                return true;
            }
        };
    }
}
