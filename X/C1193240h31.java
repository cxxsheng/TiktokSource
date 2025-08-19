package X;

import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchPreloadResourceConfig;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchPreloadResourceItem;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchPreloadResourceSettings;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193240h31 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) throws Throwable {
        ECSearchPreloadResourceConfig[] eCSearchPreloadResourceConfigArr;
        List<String> schema;
        int iIntValue;
        String str2;
        PreloadType preloadType = PreloadType.LYNX;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Lazy lazy = ECSearchPreloadResourceSettings.LIZ;
        if (str != null && (eCSearchPreloadResourceConfigArr = (ECSearchPreloadResourceConfig[]) ECSearchPreloadResourceSettings.LIZ.getValue()) != null) {
            for (ECSearchPreloadResourceConfig eCSearchPreloadResourceConfig : eCSearchPreloadResourceConfigArr) {
                if (Intrinsics.areEqual(eCSearchPreloadResourceConfig.getScene(), str)) {
                    ECSearchPreloadResourceItem config = eCSearchPreloadResourceConfig.getConfig();
                    if (config != null && (schema = config.getSchema()) != null) {
                        for (String str3 : schema) {
                            Integer maxAge = config.getMaxAge();
                            if (maxAge != null) {
                                iIntValue = maxAge.intValue();
                            } else {
                                iIntValue = 150;
                            }
                            Forest forest = ForestLoader.INSTANCE.getDefault();
                            if (str == null) {
                                str2 = UGCMonitor.TYPE_PHOTO;
                            } else {
                                str2 = str;
                            }
                            TaskConfig taskConfig = new TaskConfig("");
                            taskConfig.setCustomMaxAge(Integer.valueOf(iIntValue));
                            ForestLoader.LIZLLL(forest, str3, null, str2, null, preloadType, taskConfig, true);
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }
}
