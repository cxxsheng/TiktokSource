package com.bytedance.android.gamecp.common.utils;

import X.C1232870i4w;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameMountMonitor {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.GAME_PROMOTE;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ErrorReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorReason[] $VALUES;
        public static final ErrorReason CONTAINER_TYPE_ERROR;
        public static final ErrorReason HANDLE_SCHEMA_ERROR;
        public static final ErrorReason REQUEST_FAILED;
        public static final ErrorReason URL_INCONSISTENCY;
        public static final ErrorReason URL_IS_NULL_OR_EMPTY;
        public final String msg;

        public static EnumEntries<ErrorReason> getEntries() {
            return $ENTRIES;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static ErrorReason[] values() {
            return (ErrorReason[]) $VALUES.clone();
        }

        static {
            ErrorReason errorReason = new ErrorReason("URL_IS_NULL_OR_EMPTY", 0, "url_is_null_or_empty");
            URL_IS_NULL_OR_EMPTY = errorReason;
            ErrorReason errorReason2 = new ErrorReason("REQUEST_FAILED", 1, "request_failed");
            REQUEST_FAILED = errorReason2;
            ErrorReason errorReason3 = new ErrorReason("CONTAINER_TYPE_ERROR", 2, "container_type_error");
            CONTAINER_TYPE_ERROR = errorReason3;
            ErrorReason errorReason4 = new ErrorReason("URL_INCONSISTENCY", 3, "url_inconsistency");
            URL_INCONSISTENCY = errorReason4;
            ErrorReason errorReason5 = new ErrorReason("HANDLE_SCHEMA_ERROR", 4, "handle_schema_error");
            HANDLE_SCHEMA_ERROR = errorReason5;
            ErrorReason[] errorReasonArr = {errorReason, errorReason2, errorReason3, errorReason4, errorReason5};
            $VALUES = errorReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorReasonArr);
        }

        public static ErrorReason valueOf(String str) {
            return (ErrorReason) Enum.valueOf(ErrorReason.class, str);
        }

        public ErrorReason(String str, int i, String str2) {
            this.msg = str2;
        }
    }

    public static void LIZ(JSONObject category, JSONObject extras) throws JSONException {
        String ownerUserId;
        Long roomId;
        String string;
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null && (string = roomId.toString()) != null && (!StringsKt__StringsKt.isBlank(string))) {
            C1232870i4w.LIZIZ(extras, "room_id", string);
        }
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ2 != null && (ownerUserId = roomLIZJ2.getOwnerUserId()) != null && (!StringsKt__StringsKt.isBlank(ownerUserId))) {
            C1232870i4w.LIZIZ(extras, "anchor_id", ownerUserId);
        }
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        if (currentUserId != null && (!StringsKt__StringsKt.isBlank(currentUserId))) {
            C1232870i4w.LIZIZ(extras, "user_id", currentUserId);
        }
        LiveTracingMonitor.LIZIZ("ttlive_gmcp_mount_track", LIZ, eventType, category, jSONObject, extras);
    }
}
