package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCachalotExperiment;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SceneConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("search_anniex_enable_scene_settings")
/* renamed from: X.0YwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894520YwJ {

    @Group(isDefault = true, value = "空配置")
    public static final Map<String, Object> LIZ;
    public static final Map<String, Object> LIZIZ;
    public static final HashMap<String, SceneConfig> LIZJ;
    public static final Map<String, String> LIZLLL;
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    static {
        HashMap map = new HashMap();
        LIZ = map;
        ?? r0 = (Map) ABManager.getInstance().getValueSafely(true, "search_anniex_enable_scene_settings", 31744, Map.class, map);
        if (r0 != 0) {
            map = r0;
        }
        LIZIZ = map;
        LIZJ = new HashMap<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enable_lynx_predecode", ProfileManager.VERSION);
        linkedHashMap.put("ignore_wait_reused_request", ProfileManager.VERSION);
        LIZLLL = linkedHashMap;
        LJ = new ConcurrentHashMap<>();
    }

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        return StringsKt__StringsJVMKt.replace$default(str, "&use_anniex=true", "", false, 4, (Object) null);
    }

    public static boolean LIZLLL(String str) {
        if (Intrinsics.areEqual(str, "general_search")) {
            return SearchMixCachalotExperiment.LIZ();
        }
        if (Intrinsics.areEqual(str, "experience")) {
            return C015J.LIZ();
        }
        return true;
    }

    public static boolean LJ(String str) {
        SceneConfig sceneConfigLIZ;
        List<String> list = C894530YwK.LIZ;
        if ((C230200nx.LIZ && str != null && !C894530YwK.LIZIZ.contains(str)) || ((sceneConfigLIZ = LIZ(str)) != null && sceneConfigLIZ.getEnable() && LIZLLL(str))) {
            return true;
        }
        return false;
    }

    public static SceneConfig LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            HashMap<String, SceneConfig> map = LIZJ;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            Object obj = LIZIZ.get(str);
            if (obj == null) {
                return null;
            }
            ISearchDynamicHost.LIZ.getClass();
            SceneConfig sceneConfig = (SceneConfig) C893980YvR.LIZ().getGson().fromJson(GsonUtil.toJson(obj), SceneConfig.class);
            map.put(str, sceneConfig);
            return sceneConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.ex.ann43", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            ISearchDynamicHost.LIZ.getClass();
            ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
            if (iSearchDynamicHostLIZIZ != null) {
                iSearchDynamicHostLIZIZ.LJIIIIZZ(e);
            }
            ISearchDynamicHost iSearchDynamicHostLIZIZ2 = C893980YvR.LIZIZ();
            if (iSearchDynamicHostLIZIZ2 != null) {
                iSearchDynamicHostLIZIZ2.LIZLLL(e);
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r5, java.lang.String r6) {
        /*
            java.util.List<java.lang.String> r0 = X.C894530YwK.LIZ
            boolean r0 = X.C230200nx.LIZ
            r4 = 1
            if (r0 == 0) goto L11
            if (r5 == 0) goto L11
            java.util.List<java.lang.String> r0 = X.C894530YwK.LIZIZ
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto L49
        L11:
            r3 = 0
            if (r5 == 0) goto L2f
            int r1 = r5.hashCode()
            r0 = -1347576423(0xffffffffafad9d99, float:-3.1580497E-10)
            if (r1 == r0) goto L53
            r0 = -454275518(0xffffffffe4ec4e42, float:-3.4872565E22)
            if (r1 == r0) goto L4a
            r0 = 131266579(0x7d2f813, float:3.1743093E-34)
            if (r1 != r0) goto L2f
            java.lang.String r0 = "general_abstract_text"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L49
        L2f:
            if (r6 == 0) goto L5c
            if (r5 == 0) goto L5c
            com.ss.android.ugc.aweme.search.dynamic.experiment.SceneConfig r0 = LIZ(r5)
            if (r0 == 0) goto L5c
            java.lang.String r2 = "&use_anniex=true"
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r6, r2, r3, r1, r0)
            if (r0 == 0) goto L5c
            boolean r0 = LIZLLL(r5)
            if (r0 == 0) goto L5c
        L49:
            return r4
        L4a:
            java.lang.String r0 = "general_abstract_graphic"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2f
            return r4
        L53:
            java.lang.String r0 = "general_abstract"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L49
            goto L2f
        L5c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C894520YwJ.LIZJ(java.lang.String, java.lang.String):boolean");
    }
}
