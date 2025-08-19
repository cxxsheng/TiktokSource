package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;

/* renamed from: X.0Ord, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636820Ord {
    public static void LIZ(long j, boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("predict_type", str);
        linkedHashMap.put("duration", String.valueOf(j));
        C2359291HGy.LIZLLL().sendLog("livesdk_wormhole_slide_predict", linkedHashMap, new Object[0]);
    }
}
