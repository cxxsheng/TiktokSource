package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import java.util.HashMap;

/* renamed from: X.0aRG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939190aRG {
    public static boolean LIZ() {
        HashMap map;
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (map = (HashMap) liveService.getLiveSettingValue("live_room_backend_business_switch", new HashMap())) != null) {
            Object obj = map.get("life_pack");
            if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }
}
