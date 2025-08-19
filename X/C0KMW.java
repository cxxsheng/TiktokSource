package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KMW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KMW {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0KMX materials = (C0KMX) it.next();
            Intrinsics.checkNotNullParameter(materials, "materials");
            String id = materials.getId();
            if (id == null) {
                id = "";
            }
            arrayList.add(new C520480KMp(id, materials.getPath(), materials.getBase64(), materials.getMediaType(), materials.getContentSource(), null, null, null, 992));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
