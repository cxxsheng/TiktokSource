package X;

import android.net.Uri;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06gW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1712906gW {
    public static Uri LIZ(Uri uri, DataCenter dataCenter) {
        if (dataCenter == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        HashMap map = new HashMap();
        C18490075x c18490075xLIZ = C18490075x.LIZ(dataCenter);
        ILiveLogFilter iLiveLogFilterLIZIZ = c18490075xLIZ.LIZIZ(C271630Ady.class);
        if (iLiveLogFilterLIZIZ != null) {
            iLiveLogFilterLIZIZ.filter(map);
        }
        ILiveLogFilter iLiveLogFilterLIZIZ2 = c18490075xLIZ.LIZIZ(VSRoomLog.class);
        if (iLiveLogFilterLIZIZ2 != null) {
            iLiveLogFilterLIZIZ2.filter(map);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (uri.getQueryParameter((String) entry.getKey()) == null) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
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
