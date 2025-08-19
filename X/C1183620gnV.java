package X;

import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183620gnV {
    public static final Map<String, PoiClassFilterOptionStruct> LIZ = new LinkedHashMap();
    public static final FilterOption LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static Map<String, Object> LJ;
    public static boolean LJFF;

    public static boolean LIZ() {
        return !LIZ.isEmpty();
    }

    public static void LIZIZ() {
        ((LinkedHashMap) LIZ).clear();
        LIZIZ.reset();
        LJ = null;
    }

    static {
        FilterOption filterOption = new FilterOption("0", "0", "");
        LIZIZ = filterOption;
        LIZJ = "sort_type";
        LIZLLL = "content_type";
        filterOption.clear();
    }

    public static void LIZJ() {
        String str;
        PoiOptionStruct poiOptionStruct;
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) entry.getValue();
            String str2 = "";
            if (Intrinsics.areEqual(entry.getKey(), LIZJ)) {
                FilterOption filterOption = LIZIZ;
                String str3 = poiClassFilterOptionStruct.name;
                if (str3 != null) {
                    str2 = str3;
                }
                String option = filterOption.getOption(str2);
                List<PoiOptionStruct> list = poiClassFilterOptionStruct.optionStructList;
                if (list != null && (poiOptionStruct = list.get(poiClassFilterOptionStruct.defaultIndex)) != null) {
                    str = poiOptionStruct.value;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(option, str)) {
                    filterOption.setFilterSearch(true);
                    return;
                }
            } else if (Intrinsics.areEqual(entry.getKey(), LIZLLL)) {
                FilterOption filterOption2 = LIZIZ;
                String str4 = poiClassFilterOptionStruct.name;
                if (str4 != null) {
                    str2 = str4;
                }
                if (!Intrinsics.areEqual(filterOption2.getOption(str2), "0")) {
                    filterOption2.setFilterSearch(true);
                    return;
                }
            } else {
                continue;
            }
        }
        LIZIZ.setFilterSearch(false);
    }

    public static void LJ() {
        LIZIZ.clear();
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), LIZJ)) {
                List<PoiOptionStruct> list = ((PoiClassFilterOptionStruct) entry.getValue()).optionStructList;
                if (list != null) {
                    for (PoiOptionStruct poiOptionStruct : list) {
                        if (poiOptionStruct.isSelected) {
                            FilterOption filterOption = LIZIZ;
                            String str = ((PoiClassFilterOptionStruct) entry.getValue()).name;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = poiOptionStruct.value;
                            if (str2 == null) {
                                str2 = "";
                            }
                            filterOption.putOption(str, str2);
                        }
                    }
                }
            } else if (Intrinsics.areEqual(entry.getKey(), LIZLLL)) {
                FilterOption filterOption2 = LIZIZ;
                String str3 = ((PoiClassFilterOptionStruct) entry.getValue()).name;
                if (str3 == null) {
                    str3 = "";
                }
                filterOption2.putOption(str3, "0");
                List<PoiOptionStruct> list2 = ((PoiClassFilterOptionStruct) entry.getValue()).optionStructList;
                if (list2 != null) {
                    for (PoiOptionStruct poiOptionStruct2 : list2) {
                        if (poiOptionStruct2.isSelected) {
                            FilterOption filterOption3 = LIZIZ;
                            String str4 = ((PoiClassFilterOptionStruct) entry.getValue()).name;
                            if (str4 == null) {
                                str4 = "";
                            }
                            String str5 = poiOptionStruct2.value;
                            if (str5 == null) {
                                str5 = "";
                            }
                            filterOption3.putOption(str4, str5);
                        }
                    }
                }
            }
        }
    }

    public static void LIZLLL(List settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        ((LinkedHashMap) LIZ).clear();
        Iterator it = settings.iterator();
        while (it.hasNext()) {
            PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) it.next();
            String str = poiClassFilterOptionStruct.name;
            if (str != null) {
                LIZ.put(str, poiClassFilterOptionStruct);
            }
        }
        LJ();
        LIZJ();
    }

    public static void LJFF(String filterName, List list) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        if (list == null) {
            return;
        }
        PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) ((LinkedHashMap) LIZ).get(filterName);
        if (poiClassFilterOptionStruct != null) {
            poiClassFilterOptionStruct.optionStructList = list;
        }
        LJ();
    }
}
