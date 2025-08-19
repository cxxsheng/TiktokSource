package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04Nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1130004Nj {
    @JvmStatic
    public static final void LIZ(DataCenter dataCenter, String str) {
        boolean zIsSearchScreenshotBubbleMobOpen;
        Boolean bool;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            zIsSearchScreenshotBubbleMobOpen = iHostBusiness.isSearchScreenshotBubbleMobOpen();
        } else {
            zIsSearchScreenshotBubbleMobOpen = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("begin_time", String.valueOf(System.currentTimeMillis()));
        if (zIsSearchScreenshotBubbleMobOpen && dataCenter != null && (bool = (Boolean) dataCenter.get("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
            linkedHashMap.put("screenshot_source", "live");
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("bubble_identifier_key", str);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_screenshot", linkedHashMap, Room.class, C274780Aj3.class);
    }
}
