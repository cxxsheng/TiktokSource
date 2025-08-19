package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.paid.PaidPrivilegeItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ZM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06ZM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DataCenter dataCenter) {
        Long l;
        long jLongValue = -1;
        if (dataCenter != null && (l = (Long) dataCenter.get("video_start_play_ts", (String) (-1L))) != null) {
            jLongValue = l.longValue();
        }
        long jCurrentTimeMillis = 0;
        if (jLongValue > 0) {
            jCurrentTimeMillis = (System.currentTimeMillis() - jLongValue) / 1000;
        }
        LIZIZ(dataCenter, "livesdk_vs_right_video_play_time", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis))));
        if (dataCenter != null) {
            dataCenter.lambda$put$1("video_start_play_ts", -1L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(DataCenter dataCenter, String eventName, Map map) {
        Map<String, String> linkedHashMap;
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        PaidPrivilegeItem paidPrivilegeItem = null;
        if (dataCenter != null) {
            paidPrivilegeItem = (PaidPrivilegeItem) dataCenter.get("paid_privilege_item", (String) null);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (paidPrivilegeItem == null || (linkedHashMap = paidPrivilegeItem.getExtraLogMap()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap2.putAll(linkedHashMap);
        if (map == null) {
            map = new LinkedHashMap();
        }
        linkedHashMap2.putAll(map);
        String str2 = "";
        if (dataCenter != null && (obj = dataCenter.get("current_playing_video_id", "")) != 0) {
            str2 = obj;
        }
        linkedHashMap2.put("special_video_id", str2);
        if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        linkedHashMap2.put("screen_type", str);
        C2359291HGy.LIZLLL().sendLog(eventName, linkedHashMap2, new Object[0]);
    }
}
