package X;

import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadBeforeRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193210h2y {
    @JvmStatic
    public static ECAiSearchResultFragment LIZ() {
        PreloadBeforeRefreshConfig preloadBeforeRefresh;
        Set<PreloadCardConfig> preloadCardConfigs;
        PreloadType preloadType = PreloadType.LYNX;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ("ecommerce_ai_search");
        if (searchOptimizeConfigLIZ != null && (preloadBeforeRefresh = searchOptimizeConfigLIZ.getPreloadBeforeRefresh()) != null && (preloadCardConfigs = preloadBeforeRefresh.getPreloadCardConfigs()) != null) {
            Iterator<T> it = preloadCardConfigs.iterator();
            while (it.hasNext()) {
                String schema = ((PreloadCardConfig) it.next()).getSchema();
                if (schema != null) {
                    Forest forest = ForestLoader.INSTANCE.getDefault();
                    TaskConfig taskConfig = new TaskConfig("");
                    taskConfig.setCustomMaxAge(150);
                    ForestLoader.LIZLLL(forest, schema, null, "ecommerce_ai_search", null, preloadType, taskConfig, true);
                }
            }
        }
        return new ECAiSearchResultFragment();
    }
}
