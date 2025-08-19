package X;

import com.bytedance.android.live.profile.model.CompareOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953450aoG {
    public static final /* synthetic */ int LIZ = 0;

    public static C953470aoI LIZ(List newData, Map loadedItemInfo, Function1 getType) {
        CompareOperation compareOperation;
        Intrinsics.checkNotNullParameter(newData, "newData");
        Intrinsics.checkNotNullParameter(loadedItemInfo, "loadedItemInfo");
        Intrinsics.checkNotNullParameter(getType, "getType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : newData) {
            Object objInvoke = getType.invoke(obj);
            linkedHashMap.put(objInvoke, obj);
            if (!loadedItemInfo.containsKey(objInvoke)) {
                arrayList.add(objInvoke);
            } else if (loadedItemInfo.containsKey(objInvoke)) {
                arrayList2.add(objInvoke);
            }
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object key2 = entry.getKey();
            if (arrayList.contains(key2)) {
                compareOperation = CompareOperation.Create;
            } else if (arrayList2.contains(key2)) {
                compareOperation = CompareOperation.Update;
            } else {
                compareOperation = CompareOperation.Remove;
            }
            arrayList3.add(new C953460aoH(key, value, compareOperation));
        }
        ArrayList arrayList4 = new ArrayList(loadedItemInfo.size());
        Iterator it = ((LinkedHashMap) loadedItemInfo).entrySet().iterator();
        while (it.hasNext()) {
            arrayList4.add(((Map.Entry) it.next()).getKey());
        }
        return new C953470aoI(arrayList3, CollectionsKt___CollectionsKt.minus((Iterable) arrayList4, (Iterable) CollectionsKt___CollectionsKt.toSet(arrayList2)));
    }
}
