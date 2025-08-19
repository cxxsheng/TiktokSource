package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HL {
    public final Map<String, String> LIZ;
    public DataCenter LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePadPcLogger$ReportData:%s", this.LIZ);
    }

    public C07HL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07HL)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C07HL) obj).LIZ}, new Object[]{this.LIZ});
    }

    public final Map<String, String> LIZ(String str) {
        String str2;
        String str3;
        String strLJII;
        String previousPage;
        Room room;
        DataCenter dataCenter = this.LIZIZ;
        C04MP c04mp = null;
        if (dataCenter != null) {
            c04mp = (C04MP) dataCenter.get("data_room_logger", (String) null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ);
        DataCenter dataCenter2 = this.LIZIZ;
        boolean z = true;
        if (dataCenter2 != null && !DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
            str2 = "landscape";
        } else {
            str2 = "portrait";
        }
        linkedHashMap.put("vs_screen_type", str2);
        DataCenter dataCenter3 = this.LIZIZ;
        if (dataCenter3 == null || DataCenterExtensionsKt.isPortrait(dataCenter3, true)) {
            z = false;
        }
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_landscape_status", str3);
        linkedHashMap.put(Scene.SCENE_SERVICE, "live");
        String str4 = "";
        if (c04mp == null || (strLJII = c04mp.LJII()) == null) {
            strLJII = "";
        }
        linkedHashMap.put("enter_from", strLJII);
        if (str == null) {
            str = "more_pannel";
        }
        linkedHashMap.put("enter_method", str);
        if (c04mp == null || (previousPage = c04mp.getPreviousPage()) == null) {
            previousPage = "";
        }
        linkedHashMap.put("previous_page", previousPage);
        linkedHashMap.put("is_support_pc", ProfileManager.VERSION);
        linkedHashMap.put("is_support_pad", ProfileManager.VERSION);
        DataCenter dataCenter4 = this.LIZIZ;
        if (dataCenter4 != null && (room = DataCenterExtensionsKt.room(dataCenter4)) != null) {
            String strValueOf = String.valueOf(room.getRoomId());
            if (strValueOf == null) {
                strValueOf = "";
            }
            linkedHashMap.put("room_id", strValueOf);
            String ownerUserIdString = room.getOwnerUserIdString();
            if (ownerUserIdString != null) {
                str4 = ownerUserIdString;
            }
            linkedHashMap.put("anchor_id", str4);
        }
        return linkedHashMap;
    }
}
