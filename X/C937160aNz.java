package X;

import android.os.Build;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.Map;

/* renamed from: X.0aNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937160aNz implements IHostLog {
    @Override // com.bytedance.android.livehostapi.platform.IHostLog
    public final void flush() {
        C19841512dO.LIZ();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostLog
    public final void logV3(String str, Map<String, String> map) {
        String str2;
        if (map != null) {
            map.put("live_os_version", String.valueOf(Build.VERSION.SDK_INT));
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("is_android_pad", str2);
        }
        if ("livesdk_live_duration".equals(str) && ((Boolean) C338801Db.LIZ.getValue()).booleanValue() && map != null && !map.containsKey("cwz_event_index")) {
            map.put("cwz_event_index", String.valueOf(C937170aO0.LIZ()));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostLog", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostLog", "logV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
