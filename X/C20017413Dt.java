package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.video.simplayer.IBitrateFilter;
import com.ss.android.ugc.aweme.video.simplayer.IBitrateFilterKt;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.ExtCacheRootPathConfigExp;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20017413Dt {
    public static int LIZIZ(ExCacheDir exCacheDir) {
        ExtCacheRootPathConfigExp extCacheRootPathConfigExp;
        Map<String, Integer> config;
        if (exCacheDir != null && !TextUtils.isEmpty(exCacheDir.getCacheDir()) && (extCacheRootPathConfigExp = PlayerSettingCenter.INSTANCE.getExtCacheRootPathConfigExp()) != null && (config = extCacheRootPathConfigExp.getConfig()) != null && config.containsKey(exCacheDir.getCacheDir()) && 1 == config.get(exCacheDir.getCacheDir()).intValue()) {
            return 1;
        }
        return 0;
    }

    public static List LIZ(String str, List list) {
        IBitrateFilter iBitrateFilter;
        if (list != null && !list.isEmpty()) {
            IBitrateFilter.Companion.getClass();
            if (!PlayerSettingCenter.getEnableClientBitrateFilter() || (iBitrateFilter = (IBitrateFilter) InjectedConfigManager.getConfig(IBitrateFilter.class)) == null) {
                iBitrateFilter = (IBitrateFilter) IBitrateFilterKt.LIZ.getValue();
                if (iBitrateFilter == null) {
                    return null;
                }
            }
            return iBitrateFilter.filter(list, str);
        }
        return null;
    }
}
