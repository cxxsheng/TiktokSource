package X;

import android.net.Uri;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1708006fj {
    public static Uri LIZ(Uri uri, DataCenter dataCenter) {
        if (dataCenter == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Episode episode = (Episode) dataCenter.get("data_vs_episode_data", (String) null);
        if (episode != null && episode.isReplay()) {
            HashMap map = new HashMap();
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(ReplayEpisodeLog.class);
            ILiveLogFilter iLiveLogFilterLIZJ2 = C1721806hx.LIZ(dataCenter).LIZJ(C18354070r.class);
            if (iLiveLogFilterLIZJ != null) {
                iLiveLogFilterLIZJ.filter(map);
            }
            if (iLiveLogFilterLIZJ2 != null) {
                iLiveLogFilterLIZJ2.filter(map);
            }
            for (Map.Entry entry : map.entrySet()) {
                if (uri.getQueryParameter((String) entry.getKey()) == null) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (uri.getQueryParameter("is_vs") == null) {
            builderBuildUpon.appendQueryParameter("is_vs", ProfileManager.VERSION);
        }
        if (uri.getQueryParameter("vs_screen_type") == null) {
            if (((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
                builderBuildUpon.appendQueryParameter("vs_screen_type", "portrait");
                builderBuildUpon.appendQueryParameter("is_hor", "0");
            } else {
                builderBuildUpon.appendQueryParameter("vs_screen_type", "landscape");
                builderBuildUpon.appendQueryParameter("is_hor", ProfileManager.VERSION);
            }
        }
        return builderBuildUpon.build();
    }
}
