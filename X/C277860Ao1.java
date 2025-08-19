package X;

import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Ao1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277860Ao1 {
    public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"source_key", "need_map", "show_type"});
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";

    public static String LIZ() {
        Map<String, String> map;
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("enter_from_merge")) == null) {
            return "";
        }
        return str;
    }

    public static String LIZIZ() {
        Map<String, String> map;
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("enter_method")) == null) {
            return "";
        }
        return str;
    }

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append('-');
        sb.append(LIZIZ());
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL(String fromType) {
        String strLJFF;
        C277840Anz c277840Anz = C277830Any.LIZ;
        String defaultEnterFrom = this.LIZLLL;
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(defaultEnterFrom, "defaultEnterFrom");
        if (C277830Any.LJIIL()) {
            Map<String, C1414905Yy> mapLIZIZ = C277830Any.LIZ.LIZIZ();
            if (mapLIZIZ.containsKey(fromType)) {
                C1414905Yy c1414905Yy = mapLIZIZ.get(fromType);
                if (c1414905Yy == null || (strLJFF = c1414905Yy.LJFF()) == null) {
                    return "";
                }
                return strLJFF;
            }
            return defaultEnterFrom;
        }
        return "follow_recommend";
    }

    public final String LJ(String fromType) {
        String strLJI;
        C277840Anz c277840Anz = C277830Any.LIZ;
        String defaultRecEnterMethod = this.LJ;
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(defaultRecEnterMethod, "defaultRecEnterMethod");
        if (C277830Any.LJIIL()) {
            Map<String, C1414905Yy> mapLIZIZ = C277830Any.LIZ.LIZIZ();
            if (mapLIZIZ.containsKey(fromType)) {
                C1414905Yy c1414905Yy = mapLIZIZ.get(fromType);
                if (c1414905Yy == null || (strLJI = c1414905Yy.LJI()) == null) {
                    return "";
                }
                return strLJI;
            }
            return defaultRecEnterMethod;
        }
        List<String> listLIZLLL = C277830Any.LIZ.LIZLLL();
        if (listLIZLLL == null || !listLIZLLL.contains(fromType)) {
            return defaultRecEnterMethod;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(fromType, "homepage_follow-live_cover", false, 2, null)) {
            return "follow_live_cover";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(fromType, "homepage_follow-live_cell", false, 2, null)) {
            return "follow_live_cell";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(fromType, "homepage_follow-video_head", false, 2, null)) {
            return "follow_video_head";
        }
        String str = "drawer_follow";
        if (!StringsKt__StringsJVMKt.startsWith$default(fromType, "drawer_follow", false, 2, null)) {
            str = "push";
            if (!StringsKt__StringsJVMKt.startsWith$default(fromType, "push", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(fromType, "inner_push", false, 2, null)) {
                return defaultRecEnterMethod;
            }
        }
        return str;
    }
}
