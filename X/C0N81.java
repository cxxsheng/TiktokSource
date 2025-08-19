package X;

import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabName;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model.MallCategoryTabMaskGuide;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategoryTabAnimationKeva;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0N81, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N81 {
    public static final List<MallCategoryTab> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new MallCategoryTab("mall_category_tab.comp.tab_type", ProfileManager.VERSION, "0", null, "recommend", "首页", "", 1, null, null, null, 4, null, "b250658", null, null, null, null, true));
    public static final String LIZIZ = CategoryTabName.HOME.getValue();
    public static List<String> LIZJ;
    public static C0N82 LIZLLL;

    public static String LJ() {
        List<String> listLIZ;
        if (C01YT.LIZIZ) {
            listLIZ = C01YT.LIZ();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C01YT.LIZIZ(linkedHashMap);
            ConcurrentHashMap<String, Long> concurrentHashMap = C01YT.LIZ;
            concurrentHashMap.clear();
            concurrentHashMap.putAll(linkedHashMap);
            C01YT.LIZIZ = true;
            listLIZ = C01YT.LIZ();
        }
        MallCategoryTabMaskGuide.GuideMaskModel guideMaskModel = new MallCategoryTabMaskGuide.GuideMaskModel(null, null);
        guideMaskModel.setMaskTabs(listLIZ);
        return FormatExtensionKtKt.toJSONString(new MallCategoryTabMaskGuide(new MallCategoryTabMaskGuide.GuideMaskModel(null, listLIZ), guideMaskModel));
    }

    public static String LIZIZ() {
        Map mapLIZ = CategoryTabAnimationKeva.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
            Object key = entry.getKey();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("tab_id", entry.getKey());
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            pairArr[1] = TuplesKt.to("showed_times", arrayList);
            linkedHashMap.put(key, MapsKt__MapsKt.mapOf(pairArr));
        }
        return FormatExtensionKtKt.toJSONString(linkedHashMap);
    }

    public static String LIZJ() {
        Map<? extends String, ? extends List<String>> linkedHashMap;
        if (C01YQ.LIZIZ) {
            linkedHashMap = C01YQ.LIZ;
        } else {
            linkedHashMap = new LinkedHashMap<>();
            C01YQ.LIZ(linkedHashMap);
            ConcurrentHashMap<String, List<String>> concurrentHashMap = C01YQ.LIZ;
            concurrentHashMap.clear();
            concurrentHashMap.putAll(linkedHashMap);
            C01YQ.LIZIZ = true;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<? extends String, ? extends List<String>> entry : linkedHashMap.entrySet()) {
            String key = entry.getKey();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("tab_id", entry.getKey());
            List<String> value = entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            pairArr[1] = TuplesKt.to("showed_times", arrayList);
            linkedHashMap2.put(key, MapsKt__MapsKt.mapOf(pairArr));
        }
        return FormatExtensionKtKt.toJSONString(linkedHashMap2);
    }

    public static C0N82 LIZLLL(String str) {
        List listListOf;
        String[] stringArray;
        List<String> list = LIZJ;
        if (list == null) {
            C0N82 c0n82 = LIZLLL;
            if (c0n82 != null) {
                return c0n82;
            }
            try {
                Keva keva = C01YR.LIZ;
                Keva keva2 = C01YR.LIZ;
                if (keva2 == null || (stringArray = keva2.getStringArray("tab_list", null)) == null || (listListOf = ArraysKt___ArraysKt.toMutableList(stringArray)) == null) {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(LIZIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.mo.mal48", "gtabcon", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(LIZIZ);
            }
            return LIZ(str, listListOf);
        }
        C0N82 c0n82LIZ = LIZ(str, list);
        LIZJ = null;
        return c0n82LIZ;
    }

    public static C0N82 LIZ(String str, List list) {
        C0N6B c0n6bLJ;
        MallCategoryTab mallCategoryTabJe;
        if ((str == null || str.length() == 0) && ((c0n6bLJ = C585360Mqp.LJ()) == null || (mallCategoryTabJe = c0n6bLJ.je()) == null || (str = mallCategoryTabJe.getName()) == null)) {
            str = LIZIZ;
        }
        Pair[] pairArr = new Pair[3];
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str2.length() != 0) {
                arrayList.add(str2);
            }
        }
        pairArr[0] = TuplesKt.to("tab_list", arrayList);
        pairArr[1] = TuplesKt.to("current_tab", str);
        if (C3134013h.LIZIZ == null) {
            try {
                C3134013h.LIZIZ = (Map) ABManager.getInstance().getValueSafely(true, "mall_industry_multi_tab_ab_config", 31744, Map.class, C3134013h.LIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ab.mal23", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Result.m1866constructorimpl(ResultKt.createFailure(e));
            }
        }
        Map<String, ? extends Object> mapEmptyMap = C3134013h.LIZIZ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        pairArr[2] = TuplesKt.to("tab_ab_result", mapEmptyMap);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C0N82 c0n82 = new C0N82(FormatExtensionKtKt.toJSONString(mapMapOf), mapMapOf);
        LIZLLL = c0n82;
        return c0n82;
    }
}
