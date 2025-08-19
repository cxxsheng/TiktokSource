package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.skylight.biz.highunread.SkyLightHighValueUnreadDataUtil;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.141k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202401141k {
    public static final /* synthetic */ int LIZ = 0;

    public static C141Z LIZ(Context context, List sectionList, List roomList, C141S c141s) {
        boolean z;
        boolean z2;
        List<Integer> list;
        List<Integer> listEmptyList;
        int days;
        int size;
        int size2;
        C141R<Object> c141rLIZJ;
        Integer num;
        C141S c141s2;
        C141R<Object> c141rLIZLLL;
        List list2;
        int size3;
        C141R<Object> c141rLIZJ2;
        C141R<Object> c141rLIZJ3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionList, "sectionList");
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = sectionList.iterator();
        while (it.hasNext()) {
            SecType secType = (SecType) it.next();
            linkedHashMap.put(secType, new ArrayList());
            if (c141s != null && (c141rLIZJ3 = c141s.LIZJ(secType)) != null && linkedHashMap2.get(c141rLIZJ3) == null) {
                linkedHashMap2.put(c141rLIZJ3, new ArrayList());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it2 = roomList.iterator();
        while (it2.hasNext()) {
            C141Y c141y = (C141Y) it2.next();
            Lazy<List<SecType>> lazy = SecType.LIZLLL;
            List list3 = (List) linkedHashMap.get(C202404141n.LIZ(c141y.LIZ, c141y));
            if (list3 != null) {
                list3.add(c141y);
            }
        }
        Iterator it3 = sectionList.iterator();
        int i = 0;
        while (it3.hasNext()) {
            SecType secType2 = (SecType) it3.next();
            if (!Intrinsics.areEqual(C202407141q.LJFF, secType2) && (list2 = (List) linkedHashMap.get(secType2)) != null && (size3 = list2.size()) > 0 && list2 != null) {
                C202406141p c202406141p = new C202406141p(secType2, list2, arrayList.size(), i);
                linkedHashMap3.put(c202406141p.LIZ, c202406141p);
                arrayList.addAll(list2);
                i += size3;
                if (c141s != null) {
                    c141rLIZJ2 = c141s.LIZJ(secType2);
                } else {
                    c141rLIZJ2 = null;
                }
                List list4 = (List) linkedHashMap2.get(c141rLIZJ2);
                if (list4 != null) {
                    list4.addAll(list2);
                }
            }
        }
        C202402141l c202402141l = new C202402141l(linkedHashMap, context, linkedHashMap3, arrayList, i, c141s, linkedHashMap2);
        int i2 = c202402141l.LJ;
        List<C141Y> listEmptyList2 = c202402141l.LIZ.get(C202407141q.LJFF);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList2.size() > 0) {
            List<C967480bAt> list5 = SkyLightHighValueUnreadDataUtil.LIZ;
            Context context2 = c202402141l.LIZIZ;
            Intrinsics.checkNotNullParameter(context2, "context");
            C967480bAt c967480bAt = SkyLightHighValueUnreadDataUtil.LIZIZ;
            if (c967480bAt != null) {
                list = c967480bAt.LIZLLL;
            } else {
                Keva keva = C202409141s.LIZ;
                if (keva.getInt("key_skylight_unread_show_without_click_days", 0) - (DateUtils.LJI(keva.getLong("key_skylight_unread_last_show_time", 0L), System.currentTimeMillis()) ? 1 : 0) >= 3) {
                    z = true;
                } else {
                    z = false;
                }
                long j = keva.getLong("key_skylight_live_click_time", 0L);
                if (j > 0 && (days = (int) TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - j)) >= 0 && days < 7) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = C202410141t.LIZLLL;
                Iterator it4 = ((ArrayList) SkyLightHighValueUnreadDataUtil.LIZ).iterator();
                while (it4.hasNext()) {
                    C967480bAt c967480bAt2 = (C967480bAt) it4.next();
                    Boolean bool = c967480bAt2.LIZIZ;
                    if (bool == null || Intrinsics.areEqual(bool, Boolean.valueOf(z2))) {
                        Boolean bool2 = c967480bAt2.LIZJ;
                        if (bool2 == null || Intrinsics.areEqual(bool2, Boolean.valueOf(z))) {
                            Integer num2 = c967480bAt2.LIZ;
                            if (num2 == null || num2.intValue() == i3) {
                                SkyLightHighValueUnreadDataUtil.LIZIZ = c967480bAt2;
                                if (c967480bAt2.LJ != null) {
                                    int iCoerceIn = RangesKt___RangesKt.coerceIn(ScreenUtils.getScreenWidth(context2) / ((int) UIUtils.dip2Px(context2, 80.0f)), 3, 10);
                                    Function1<? super Integer, ? extends List<Integer>> function1 = c967480bAt2.LJ;
                                    if (function1 == null || (listEmptyList = function1.invoke(Integer.valueOf(iCoerceIn - 1))) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    c967480bAt2.LIZLLL = listEmptyList;
                                }
                                C967480bAt c967480bAt3 = SkyLightHighValueUnreadDataUtil.LIZIZ;
                                if (c967480bAt3 != null) {
                                    list = c967480bAt3.LIZLLL;
                                } else {
                                    list = null;
                                }
                            }
                        }
                    }
                }
                list = null;
            }
            int size4 = listEmptyList2.size();
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            int iMin = Math.min(size4, size);
            ArrayList arrayList2 = new ArrayList();
            C202406141p c202406141p2 = c202402141l.LIZJ.get(C202405141o.LJFF);
            if ((!C202410141t.LJFF || c202406141p2 == null) && (!C202410141t.LJI || !C2397141Ilx.LIZIZ.LJJLIIJ().LIZLLL())) {
                if (c202406141p2 != null) {
                    size2 = c202406141p2.LIZJ;
                    i2 = c202406141p2.LIZLLL;
                } else {
                    size2 = c202402141l.LIZLLL.size();
                }
                for (int i4 = 0; i4 < iMin; i4++) {
                    C141Y c141y2 = listEmptyList2.get(i4);
                    if (list != null && (num = list.get(i4)) != null) {
                        arrayList2.add(c141y2);
                        if (c202402141l.LIZLLL.size() < num.intValue() && (c141s2 = c202402141l.LJFF) != null && (c141rLIZLLL = c141s2.LIZLLL()) != null && c141rLIZLLL.hasMore()) {
                            break;
                        }
                        c202402141l.LIZLLL.add(Math.min(c202402141l.LIZLLL.size(), num.intValue()), c141y2);
                    }
                }
                int size5 = arrayList2.size();
                C141S c141s3 = c202402141l.LJFF;
                if (c141s3 != null) {
                    c141rLIZJ = c141s3.LIZJ(C202407141q.LJFF);
                } else {
                    c141rLIZJ = null;
                }
                List<C141Y> list6 = c202402141l.LJI.get(c141rLIZJ);
                if (list6 != null) {
                    list6.addAll(arrayList2);
                }
                if (size5 > 0) {
                    C202406141p c202406141p3 = new C202406141p(C202407141q.LJFF, arrayList2, size2, i2);
                    c202402141l.LIZJ.put(c202406141p3.LIZ, c202406141p3);
                }
            }
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            ((C141R) entry.getKey()).LJIIL((List) entry.getValue());
        }
        return new C141Z(roomList, linkedHashMap3, arrayList);
    }
}
