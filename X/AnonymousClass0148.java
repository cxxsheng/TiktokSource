package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;

@ABKey("ecom_pitaya_match_event")
/* renamed from: X.0148, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0148 {

    @Group(isDefault = true, value = "接入算法包")
    public static final Map<String, String> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("aweme_ecom_homepage_liveroom_refresh", "ecom_homepage_liveroom_refresh_pitaya_upload");
        linkedHashMap.put("aweme_ecom_search_refresh", "update_pitaya_upload_info");
        LIZ = linkedHashMap;
    }
}
