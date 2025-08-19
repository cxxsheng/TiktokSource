package X;

import android.util.Log;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.11hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19610911hI {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.GAME_PROMOTE;

    public static void LIZIZ(int i, JSONObject jSONObject) {
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LIZ(i, jSONObject, null, null, eventType);
    }

    public static void LIZLLL(String tag, Exception exception) {
        String currentUserId;
        String ownerUserId;
        Long roomId;
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(exception, "exception");
        JSONObject jSONObject = new JSONObject();
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null && (string = roomId.toString()) != null && (!StringsKt__StringsKt.isBlank(string))) {
            C1232870i4w.LIZIZ(jSONObject, "room_id", string);
        }
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ2 != null && (ownerUserId = roomLIZJ2.getOwnerUserId()) != null && (!StringsKt__StringsKt.isBlank(ownerUserId))) {
            C1232870i4w.LIZIZ(jSONObject, "anchor_id", ownerUserId);
        }
        InterfaceC19642211mL interfaceC19642211mLUser = HostProxy.getHostService().getUserService().user();
        if (interfaceC19642211mLUser != null && (currentUserId = interfaceC19642211mLUser.getCurrentUserId()) != null && (!StringsKt__StringsKt.isBlank(currentUserId))) {
            C1232870i4w.LIZIZ(jSONObject, "user_id", currentUserId);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("tag", tag);
        jSONObject2.putOpt("class", Reflection.getOrCreateKotlinClass(exception.getClass()).getSimpleName());
        jSONObject2.putOpt("cause", exception.getCause());
        LiveTracingMonitor.EventModule eventModule = LIZ;
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.putOpt("message", exception.getMessage());
        jSONObject.putOpt("stack", Log.getStackTraceString(exception));
        LiveTracingMonitor.LIZIZ("ttlive_cooperation_partner_exception", eventModule, eventType, jSONObject2, jSONObject3, jSONObject);
    }

    public static void LIZJ(int i, JSONObject jSONObject, JSONObject jSONObject2) {
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LIZ(i, jSONObject, null, jSONObject2, eventType);
    }

    public static void LIZ(int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, LiveTracingMonitor.EventType eventType) {
        String currentUserId;
        String ownerUserId;
        Long roomId;
        String string;
        JSONObject jSONObject4 = jSONObject3;
        JSONObject jSONObject5 = jSONObject2;
        JSONObject jSONObject6 = jSONObject;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (jSONObject6 == null) {
            jSONObject6 = new JSONObject();
        }
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        C1232870i4w.LIZ(jSONObject6, "status", i);
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null && (string = roomId.toString()) != null && (!StringsKt__StringsKt.isBlank(string))) {
            C1232870i4w.LIZIZ(jSONObject4, "room_id", string);
        }
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ2 != null && (ownerUserId = roomLIZJ2.getOwnerUserId()) != null && (!StringsKt__StringsKt.isBlank(ownerUserId))) {
            C1232870i4w.LIZIZ(jSONObject4, "anchor_id", ownerUserId);
        }
        InterfaceC19642211mL interfaceC19642211mLUser = HostProxy.getHostService().getUserService().user();
        if (interfaceC19642211mLUser != null && (currentUserId = interfaceC19642211mLUser.getCurrentUserId()) != null && (!StringsKt__StringsKt.isBlank(currentUserId))) {
            C1232870i4w.LIZIZ(jSONObject4, "user_id", currentUserId);
        }
        LiveTracingMonitor.LIZIZ("ttlive_cooperation_partner_track", LIZ, eventType, jSONObject6, jSONObject5, jSONObject4);
    }
}
