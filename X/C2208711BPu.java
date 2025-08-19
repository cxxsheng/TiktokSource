package X;

import com.google.common.collect.HashBiMap;
import com.ss.android.ugc.aweme.homepage.config.BottomTabsPage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208711BPu {
    public static final HashBiMap<String, String> LIZ;
    public static final HashBiMap<String, String> LIZIZ;

    static {
        HashBiMap<String, String> tabNameMap = HashBiMap.create();
        LIZ = tabNameMap;
        HashBiMap<String, String> tetrisTabNameMap = HashBiMap.create();
        LIZIZ = tetrisTabNameMap;
        Intrinsics.checkNotNullExpressionValue(tabNameMap, "tabNameMap");
        BottomTabsPage bottomTabsPage = BottomTabsPage.HOMEPAGE_HOME;
        tabNameMap.put(bottomTabsPage.getId(), "HOME");
        BottomTabsPage bottomTabsPage2 = BottomTabsPage.HOMEPAGE_NEARBY;
        tabNameMap.put(bottomTabsPage2.getId(), "NEARBY");
        BottomTabsPage bottomTabsPage3 = BottomTabsPage.HOMEPAGE_FOLLOW;
        tabNameMap.put(bottomTabsPage3.getId(), "FOLLOW");
        BottomTabsPage bottomTabsPage4 = BottomTabsPage.HOMEPAGE_FAMILIAR;
        tabNameMap.put(bottomTabsPage4.getId(), "FAMILIAR");
        BottomTabsPage bottomTabsPage5 = BottomTabsPage.HOMEPAGE_NOTIFICATION;
        tabNameMap.put(bottomTabsPage5.getId(), "NOTIFICATION");
        BottomTabsPage bottomTabsPage6 = BottomTabsPage.HOMEPAGE_PROFILE;
        tabNameMap.put(bottomTabsPage6.getId(), "USER");
        tabNameMap.put(BottomTabsPage.HOMEPAGE_PUBLISH.getId(), "PUBLISH");
        BottomTabsPage bottomTabsPage7 = BottomTabsPage.HOMEPAGE_MALL;
        tabNameMap.put(bottomTabsPage7.getId(), "MALL");
        BottomTabsPage bottomTabsPage8 = BottomTabsPage.HOMEPAGE_LUCKY_BAG;
        tabNameMap.put(bottomTabsPage8.getId(), "LUCKY_BAG");
        BottomTabsPage bottomTabsPage9 = BottomTabsPage.HOMEPAGE_THEATER;
        tabNameMap.put(bottomTabsPage9.getId(), "THEATER");
        tabNameMap.put("homepage_legou_task_page", "LEGOU_TASK_PAGE");
        BottomTabsPage bottomTabsPage10 = BottomTabsPage.HOMEPAGE_HUBBLE;
        tabNameMap.put(bottomTabsPage10.getId(), "HUBBLE");
        BottomTabsPage bottomTabsPage11 = BottomTabsPage.HOMEPAGE_AI_SEARCH;
        tabNameMap.put(bottomTabsPage11.getId(), "AI_SEARCH");
        BottomTabsPage bottomTabsPage12 = BottomTabsPage.HOMEPAGE_DUOSHAN_DISCOVERY;
        tabNameMap.put(bottomTabsPage12.getId(), "DUOSHAN_DISCOVERY");
        Intrinsics.checkNotNullExpressionValue(tetrisTabNameMap, "tetrisTabNameMap");
        tetrisTabNameMap.put(bottomTabsPage.getId(), "HOME");
        tetrisTabNameMap.put(bottomTabsPage2.getId(), "NEARBY");
        tetrisTabNameMap.put(bottomTabsPage3.getId(), "FOLLOW");
        tetrisTabNameMap.put(bottomTabsPage4.getId(), "FAMILIAR");
        tetrisTabNameMap.put(bottomTabsPage5.getId(), "NOTIFICATION");
        tetrisTabNameMap.put(bottomTabsPage6.getId(), "USER");
        tetrisTabNameMap.put(bottomTabsPage7.getId(), "MALL");
        tetrisTabNameMap.put(bottomTabsPage8.getId(), "LUCKY_BAG");
        tetrisTabNameMap.put(bottomTabsPage9.getId(), "THEATER");
        tetrisTabNameMap.put("homepage_legou_task_page", "LEGOU_TASK_PAGE");
        tetrisTabNameMap.put(bottomTabsPage10.getId(), "HUBBLE");
        tetrisTabNameMap.put(bottomTabsPage11.getId(), "AI_SEARCH");
        tetrisTabNameMap.put(bottomTabsPage12.getId(), "DUOSHAN_DISCOVERY");
    }

    public static String LIZ(boolean z) {
        String strLIZJ = LIZJ(C1BXN.LIZIZ.B7(z));
        if (strLIZJ.length() == 0) {
            return "HOME";
        }
        return strLIZJ;
    }

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        String str2 = LIZ.inverse().get(str);
        if (str2 != null) {
            return str2;
        }
        return str;
    }

    public static String LIZJ(String str) {
        if (str == null) {
            return "";
        }
        String str2 = LIZ.get(str);
        if (str2 != null) {
            return str2;
        }
        return str;
    }

    public static String LIZLLL(String str) {
        if (str == null) {
            return "";
        }
        String str2 = LIZIZ.get(str);
        if (str2 != null) {
            return str2;
        }
        return str;
    }
}
