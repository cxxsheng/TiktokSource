package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cA9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005460cA9 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str) {
        if (Intrinsics.areEqual(str, "enter")) {
            return 1;
        }
        if (Intrinsics.areEqual(str, "leave")) {
            return 2;
        }
        return 0;
    }

    public static void LIZIZ(NearbySyncData syncData, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        HashMap mapLIZ = C1005540cAH.LIZ(syncData, String.valueOf(syncData.getClientCallbackTimestamp() - syncData.getPublishTimestamp()), str2);
        String str3 = ProfileManager.VERSION;
        mapLIZ.put("position", ProfileManager.VERSION);
        if (!syncData.isInNearbyTabWhenReceived()) {
            str3 = "0";
        }
        mapLIZ.put("in_nearby_tab", str3);
        C1005540cAH.LIZIZ(0, num, "poi_shop_client_tcvd_result", str, mapLIZ);
    }

    public static void LIZJ(String eventName, int i, String str, String str2, String str3, C1005470cAA c1005470cAA, NearbySyncData nearbySyncData) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (nearbySyncData == null) {
            return;
        }
        String strLIZ = null;
        HashMap mapLIZ = C1005540cAH.LIZ(nearbySyncData, String.valueOf(System.currentTimeMillis() - nearbySyncData.getClientCallbackTimestamp()), null);
        String str4 = ProfileManager.VERSION;
        mapLIZ.put("position", ProfileManager.VERSION);
        if (c1005470cAA == null || (strLIZIZ = c1005470cAA.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        mapLIZ.put("poi_id", strLIZIZ);
        if (eventName.equals("poi_shop_card_show_result")) {
            if (!nearbySyncData.isInNearbyTabWhenReceived()) {
                str4 = "0";
            }
            mapLIZ.put("in_nearby_tab", str4);
        }
        if (str2 != null && str2.length() != 0) {
            mapLIZ.put("trigger_scene", str2);
        }
        if (str3 != null && str3.length() != 0) {
            mapLIZ.put("url", str3);
        }
        if (c1005470cAA != null) {
            strLIZ = c1005470cAA.LIZ();
        }
        C1005540cAH.LIZIZ(i, Integer.valueOf(LIZ(strLIZ)), eventName, str, mapLIZ);
    }
}
