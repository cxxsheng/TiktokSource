package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_optimize_settings")
/* renamed from: X.0Yvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894310Yvy {

    @Group(isDefault = true, value = "空配置")
    public static final Map<String, Object> LIZ;
    public static final Map<String, Object> LIZIZ;
    public static final HashMap<String, SearchOptimizeConfig> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    static {
        HashMap map = new HashMap();
        LIZ = map;
        ?? r0 = (Map) ABManager.getInstance().getValueSafely(true, "search_optimize_settings", 31744, Map.class, map);
        if (r0 != 0) {
            map = r0;
        }
        LIZIZ = map;
        LIZJ = new HashMap<>();
    }

    public static SearchOptimizeConfig LIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        try {
            HashMap<String, SearchOptimizeConfig> map = LIZJ;
            if (map.containsKey(pageName)) {
                return map.get(pageName);
            }
            Object obj = LIZIZ.get(pageName);
            if (obj == null) {
                return null;
            }
            ISearchDynamicHost.LIZ.getClass();
            SearchOptimizeConfig searchOptimizeConfig = (SearchOptimizeConfig) C893980YvR.LIZ().getGson().fromJson(GsonUtil.toJson(obj), SearchOptimizeConfig.class);
            map.put(pageName, searchOptimizeConfig);
            return searchOptimizeConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.opt.sea252", "gcon", "java/lang/Exception", ProfileManager.VERSION);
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
}
