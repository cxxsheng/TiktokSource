package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NS2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NS2 {
    public static final /* synthetic */ int LIZ = 0;

    public static C598120NRf LIZIZ(ECStoreParam storeParam, C598100NRd c598100NRd) {
        List<C598120NRf> listEmptyList;
        boolean z;
        C598120NRf c598120NRf;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        if (c598100NRd == null || (listEmptyList = c598100NRd.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Pair pairLIZ = LIZ(storeParam, c598100NRd);
        int size = listEmptyList.size();
        int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
        if (iIntValue >= 0 && iIntValue < size) {
            z = true;
        } else {
            z = false;
        }
        C598120NRf c598120NRf2 = null;
        if (z && (c598120NRf2 = listEmptyList.get(((Number) pairLIZ.getFirst()).intValue())) != null) {
            List<C598120NRf> listEmptyList2 = c598120NRf2.LIZIZ;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            int size2 = listEmptyList2.size();
            int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
            if (iIntValue2 >= 0 && iIntValue2 < size2 && (c598120NRf = listEmptyList2.get(((Number) pairLIZ.getSecond()).intValue())) != null) {
                return c598120NRf;
            }
        }
        return c598120NRf2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x00c7, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam r10, X.C598100NRd r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NS2.LIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam, X.0NRd):kotlin.Pair");
    }

    public static boolean LIZJ(List tabList, Pair tabLocation, Function1 condition) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(tabLocation, "tabLocation");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (tabList.isEmpty()) {
            return false;
        }
        int size = tabList.size();
        int iIntValue = ((Number) tabLocation.getFirst()).intValue();
        if (iIntValue < 0 || iIntValue >= size) {
            return false;
        }
        C598120NRf c598120NRf = (C598120NRf) tabList.get(((Number) tabLocation.getFirst()).intValue());
        List<C598120NRf> list = c598120NRf.LIZIZ;
        if (list != null) {
            int size2 = list.size();
            int iIntValue2 = ((Number) tabLocation.getSecond()).intValue();
            if (iIntValue2 < 0 || iIntValue2 >= size2) {
                return false;
            }
            return ((Boolean) condition.invoke(list.get(((Number) tabLocation.getSecond()).intValue()))).booleanValue();
        }
        return ((Boolean) condition.invoke(c598120NRf)).booleanValue();
    }
}
