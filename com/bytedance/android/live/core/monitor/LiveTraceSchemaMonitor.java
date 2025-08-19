package com.bytedance.android.live.core.monitor;

import com.bytedance.android.live.core.monitor.BaseMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveTraceSchemaMonitor extends BaseMonitor {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJIIZILJ(BaseMonitor.MonitorEventModule eventModule, Status status, String statusMsg, String str, String str2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status BROADCAST_MODULE_NOT_LAUNCH;
        public static final Status BROADCAST_PAGE_CREATE_FAIL;
        public static final Status ENTER_ROOM_ACTIVITY_CREATE_FAIL;
        public static final Status ENTER_ROOM_COIN_TASK_FAIL;
        public static final Status ENTER_ROOM_FRAGMENT_CREATE_FAIL;
        public static final Status ENTER_ROOM_GET_USER_INFO_FAIL;
        public static final Status ENTER_ROOM_PARAMS_INVALID;
        public static final Status ERROR_UNKNOWN;
        public static final Status HYBRID_ANNIE_LOAD_FAIL;
        public static final Status HYBRID_GET_CONTAINER_TYPE_FAIL;
        public static final Status HYBRID_LYNX_LOAD_FAIL;
        public static final Status HYBRID_URL_INVALID;
        public static final Status HYBRID_WEB_LOAD_FAIL;
        public static final Status SDK_INIT_UNFINISHED;
        public static final Status SUCCESS;
        public static final Status URI_INVALID;
        public final int value;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("SUCCESS", 0, 0);
            SUCCESS = status;
            Status status2 = new Status("SDK_INIT_UNFINISHED", 1, 1);
            SDK_INIT_UNFINISHED = status2;
            Status status3 = new Status("URI_INVALID", 2, 2);
            URI_INVALID = status3;
            Status status4 = new Status("ERROR_UNKNOWN", 3, 3);
            ERROR_UNKNOWN = status4;
            Status status5 = new Status("ENTER_ROOM_PARAMS_INVALID", 4, 11);
            ENTER_ROOM_PARAMS_INVALID = status5;
            Status status6 = new Status("ENTER_ROOM_GET_USER_INFO_FAIL", 5, 12);
            ENTER_ROOM_GET_USER_INFO_FAIL = status6;
            Status status7 = new Status("ENTER_ROOM_COIN_TASK_FAIL", 6, 13);
            ENTER_ROOM_COIN_TASK_FAIL = status7;
            Status status8 = new Status("ENTER_ROOM_ACTIVITY_CREATE_FAIL", 7, 14);
            ENTER_ROOM_ACTIVITY_CREATE_FAIL = status8;
            Status status9 = new Status("ENTER_ROOM_FRAGMENT_CREATE_FAIL", 8, 15);
            ENTER_ROOM_FRAGMENT_CREATE_FAIL = status9;
            Status status10 = new Status("BROADCAST_MODULE_NOT_LAUNCH", 9, 21);
            BROADCAST_MODULE_NOT_LAUNCH = status10;
            Status status11 = new Status("BROADCAST_PAGE_CREATE_FAIL", 10, 22);
            BROADCAST_PAGE_CREATE_FAIL = status11;
            Status status12 = new Status("HYBRID_URL_INVALID", 11, 31);
            HYBRID_URL_INVALID = status12;
            Status status13 = new Status("HYBRID_GET_CONTAINER_TYPE_FAIL", 12, 32);
            HYBRID_GET_CONTAINER_TYPE_FAIL = status13;
            Status status14 = new Status("HYBRID_ANNIE_LOAD_FAIL", 13, 33);
            HYBRID_ANNIE_LOAD_FAIL = status14;
            Status status15 = new Status("HYBRID_LYNX_LOAD_FAIL", 14, 34);
            HYBRID_LYNX_LOAD_FAIL = status15;
            Status status16 = new Status("HYBRID_WEB_LOAD_FAIL", 15, 35);
            HYBRID_WEB_LOAD_FAIL = status16;
            Status[] statusArr = {status, status2, status3, status4, status5, status6, status7, status8, status9, status10, status11, status12, status13, status14, status15, status16};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class HybridType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HybridType[] $VALUES;
        public static final HybridType ANNIE;
        public static final HybridType LYNX;
        public static final HybridType WEB;

        public static EnumEntries<HybridType> getEntries() {
            return $ENTRIES;
        }

        public static HybridType[] values() {
            return (HybridType[]) $VALUES.clone();
        }

        static {
            HybridType hybridType = new HybridType("ANNIE", 0);
            ANNIE = hybridType;
            HybridType hybridType2 = new HybridType("LYNX", 1);
            LYNX = hybridType2;
            HybridType hybridType3 = new HybridType("WEB", 2);
            WEB = hybridType3;
            HybridType[] hybridTypeArr = {hybridType, hybridType2, hybridType3};
            $VALUES = hybridTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hybridTypeArr);
        }

        public static HybridType valueOf(String str) {
            return (HybridType) Enum.valueOf(HybridType.class, str);
        }

        public HybridType(String str, int i) {
        }
    }
}
