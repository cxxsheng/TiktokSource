package com.bytedance.android.ec.yata.event.common;

import X.C0E6Y;
import X.C363380E6j;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.expr.IYataExprFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;

/* loaded from: classes53.dex */
public final class GetNodesByExprExprFunction implements IYataExprFunction {
    public final IYaTaInstance LIZ;

    public GetNodesByExprExprFunction(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.common.expr.IYataExprFunction
    public final Object execute(List<? extends Object> list) {
        ArrayList arrayList;
        Map mapEmptyMap;
        if (list != null && !list.isEmpty()) {
            Object objFirst = CollectionsKt___CollectionsKt.first(list);
            if (!(objFirst instanceof Map)) {
                objFirst = null;
            }
            Map map = (Map) objFirst;
            if (map != null) {
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    } else {
                        if (i != 0) {
                        }
                        i = i2;
                    }
                    arrayList2.add(obj);
                    i = i2;
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(it.next()));
                }
            } else {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(String.valueOf(it2.next()));
                }
            }
            if (arrayList.isEmpty()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = ((ArrayList) this.LIZ.LJIJI(AFLambdaS359S0000000_7.get$arr$(37))).iterator();
            while (it3.hasNext()) {
                C0E6Y c0e6y = (C0E6Y) it3.next();
                Map<String, Object> mapLJIILLIIL = c0e6y.LJIILLIIL();
                IYaTaInstance iYaTaInstance = this.LIZ;
                if (map != null) {
                    mapEmptyMap = map;
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                if (mapLJIILLIIL == null) {
                    mapLJIILLIIL = MapsKt__MapsKt.emptyMap();
                }
                if (YataExprHelper.LIZIZ(iYaTaInstance, arrayList, MapsKt__MapsKt.plus(mapEmptyMap, mapLJIILLIIL)).LIZJ) {
                    arrayList3.add(C363380E6j.LIZ(c0e6y));
                }
            }
            return arrayList3;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
