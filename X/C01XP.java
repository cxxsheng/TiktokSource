package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01XP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XP {
    public final List<Pair<List<String>, List<String>>> LIZ;
    public final Map<String, Object> LIZIZ;
    public final List<Map<String, String>> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01XP) {
            return CheckNpe.checkEqual(((C01XP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IncrementalSource:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01XP(Map<String, ? extends Object> map, List<? extends Map<String, String>> list) {
        List listEmptyList;
        this.LIZIZ = map;
        this.LIZJ = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            String str = (String) map2.get("source_path");
            List listEmptyList2 = (str == null || (listEmptyList2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null)) == null) ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList2;
            String str2 = (String) map2.get("target_path");
            if (str2 == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(TuplesKt.to(listEmptyList2, listEmptyList));
        }
        this.LIZ = arrayList;
    }
}
