package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.12wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19960412wZ {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(ArrayList arrayList) {
        if (arrayList != null && (!arrayList.isEmpty())) {
            return (float) CollectionsKt___CollectionsKt.averageOfInt(arrayList);
        }
        return 0.0f;
    }

    public static int LIZIZ(ArrayList arrayList) {
        Integer num;
        if (arrayList != null && (!arrayList.isEmpty()) && (num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int LIZLLL(ArrayList arrayList) {
        Integer num;
        if (arrayList != null && (!arrayList.isEmpty()) && (num = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) arrayList)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int LIZJ(ArrayList arrayList) {
        if (arrayList != null && (!arrayList.isEmpty())) {
            CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
            Object obj = arrayList.get(arrayList.size() / 2);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return ((Number) obj).intValue();
        }
        return 0;
    }

    public static long LJ(ArrayList arrayList) {
        if (arrayList != null && (!arrayList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Number) it.next()).intValue()));
            }
            return CollectionsKt___CollectionsKt.sumOfLong(arrayList2);
        }
        return 0L;
    }

    public static ArrayList LJFF(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object objOpt = jSONArray.opt(i);
                if (objOpt instanceof Number) {
                    arrayList.add(Integer.valueOf(((Number) objOpt).intValue()));
                }
            }
            return arrayList;
        }
        return null;
    }
}
