package X;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C898003Wd {
    public static final boolean LIZIZ(PoiStruct poiStruct, List list) {
        String str;
        if (poiStruct == null || list == null) {
            return false;
        }
        for (Object obj : list) {
            PoiStruct poiStruct2 = (PoiStruct) obj;
            if (poiStruct2 != null && (str = poiStruct2.poiId) != null && str.equals(poiStruct.poiId)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static final List LIZ(PoiStruct poiStruct, List list) {
        Object next;
        String str;
        if (poiStruct == null || (list != null && list.isEmpty())) {
            return list;
        }
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PoiStruct poiStruct2 = (PoiStruct) it.next();
            if (poiStruct2 != null) {
                poiStruct2.setSelect(false);
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                PoiStruct poiStruct3 = (PoiStruct) next;
                if (poiStruct3 != null && (str = poiStruct3.poiId) != null && str.equals(poiStruct.poiId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PoiStruct poiStruct4 = (PoiStruct) next;
        if (poiStruct4 != null) {
            poiStruct4.setSelect(true);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.remove(poiStruct4);
            mutableList.add(0, poiStruct4);
            return mutableList;
        }
        poiStruct.setSelect(true);
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList2.add(0, poiStruct);
        return mutableList2;
    }
}
