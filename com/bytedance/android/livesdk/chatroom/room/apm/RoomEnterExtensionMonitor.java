package com.bytedance.android.livesdk.chatroom.room.apm;

import O.O;
import X.C1621630sBy;
import X.C928250a9c;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.RoomEnterExtensionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class RoomEnterExtensionMonitor implements Parcelable, IRoomEnterExtensionMonitor {
    public static final C928250a9c CREATOR = new Parcelable.Creator<RoomEnterExtensionMonitor>() { // from class: X.0a9c
        @Override // android.os.Parcelable.Creator
        public final RoomEnterExtensionMonitor[] newArray(int i) {
            return new RoomEnterExtensionMonitor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RoomEnterExtensionMonitor createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RoomEnterExtensionMonitor(parcel.readString());
        }
    };
    public final String a;
    public SharedPreferences b;
    public volatile boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static final class RoomRecoveryData {
        public long anchorId;
        public int errorCode;
        public long roomId;
        public String userId = "0";
        public String enterFromMerge = "";
        public String enterMethod = "";
        public String time = "";
        public String errorMsg = "";
        public String logId = "";

        public final long getAnchorId() {
            return this.anchorId;
        }

        public final String getEnterFromMerge() {
            return this.enterFromMerge;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public final String getLogId() {
            return this.logId;
        }

        public final long getRoomId() {
            return this.roomId;
        }

        public final String getTime() {
            return this.time;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final void setAnchorId(long j) {
            this.anchorId = j;
        }

        public final void setEnterFromMerge(String str) {
            this.enterFromMerge = str;
        }

        public final void setEnterMethod(String str) {
            this.enterMethod = str;
        }

        public final void setErrorCode(int i) {
            this.errorCode = i;
        }

        public final void setErrorMsg(String str) {
            this.errorMsg = str;
        }

        public final void setLogId(String str) {
            this.logId = str;
        }

        public final void setRoomId(long j) {
            this.roomId = j;
        }

        public final void setTime(String str) {
            this.time = str;
        }

        public final void setUserId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.userId = str;
        }
    }

    public String LIZ() {
        return this.a;
    }

    @Override // com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor
    public final String getSid() {
        return LIZ();
    }

    public final SharedPreferences LIZIZ() {
        if (this.b == null) {
            this.b = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "live_sdk_monitor", 0);
        }
        return this.b;
    }

    @Override // com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor
    public final void clearExtraEnterRecord() {
        SharedPreferences sharedPreferencesLIZIZ;
        SharedPreferences.Editor editorEdit;
        if (this.c && (sharedPreferencesLIZIZ = LIZIZ()) != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_room_extension_");
            sb.append(LIZ());
            SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb));
            if (editorRemove != null) {
                editorRemove.apply();
            }
        }
    }

    @Override // com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor
    public final void markEnterUpload4EnterMonitor() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (sharedPreferencesLIZIZ != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_room_extension_");
            sb.append(LIZ());
            SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb));
            if (editorRemove != null) {
                editorRemove.apply();
            }
        }
        this.c = true;
    }

    @Override // com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor
    public final void recoveryMonitorUploadIfNeed() throws JSONException {
        Map<String, ?> all;
        Map map;
        String str;
        Object objFromJson;
        RoomRecoveryData roomRecoveryData;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (sharedPreferencesLIZIZ == null || (all = sharedPreferencesLIZIZ.getAll()) == null || (map = MapsKt__MapsKt.toMap(all)) == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof String) && (str = (String) value) != null && str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "enter_room_upload_extension", false, 2, null)) {
                try {
                    objFromJson = GsonHelper.get().fromJson(str, RoomRecoveryData.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.roo20", "rec25moupifnee", "java/lang/Exception", ProfileManager.VERSION);
                    objFromJson = Unit.INSTANCE;
                }
                if ((objFromJson instanceof RoomRecoveryData) && (roomRecoveryData = (RoomRecoveryData) objFromJson) != null) {
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILIIL(jSONObject, "room_id", roomRecoveryData.getRoomId());
                    BaseMonitor.LJIILJJIL(jSONObject, "user_id", roomRecoveryData.getUserId());
                    BaseMonitor.LJIILIIL(jSONObject, "anchor_id", roomRecoveryData.getAnchorId());
                    BaseMonitor.LJIILJJIL(jSONObject, "real_time", roomRecoveryData.getTime());
                    BaseMonitor.LJIIL(jSONObject, "error_code", roomRecoveryData.getErrorCode());
                    BaseMonitor.LJIILJJIL(jSONObject, "error_msg", roomRecoveryData.getErrorMsg());
                    BaseMonitor.LJIILJJIL(jSONObject, "logId", roomRecoveryData.getLogId());
                    LiveTracingMonitor.LIZIZ("ttlive_room_apm_exit_recovery", LiveTracingMonitor.EventModule.ROOM_APM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, "missing apm for leaving every room", null, null, jSONObject);
                    SharedPreferences sharedPreferencesLIZIZ2 = LIZIZ();
                    if (sharedPreferencesLIZIZ2 != null && (editorEdit = sharedPreferencesLIZIZ2.edit()) != null && (editorRemove = editorEdit.remove(str2)) != null) {
                        editorRemove.apply();
                    }
                }
            }
        }
    }

    public RoomEnterExtensionMonitor(String str) {
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(LIZ());
    }

    @Override // com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor
    public final void addInfo(int i, String str, String str2) {
        String string;
        Object objFromJson;
        RoomRecoveryData roomRecoveryData;
        String time;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (sharedPreferencesLIZIZ != null && (string = sharedPreferencesLIZIZ.getString(O.C("enter_room_extension_", LIZ()), null)) != null) {
            try {
                objFromJson = GsonHelper.get().fromJson(string, RoomRecoveryData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.roo20", "ai", "java/lang/Exception", ProfileManager.VERSION);
                objFromJson = Unit.INSTANCE;
            }
            if ((objFromJson instanceof RoomRecoveryData) && (roomRecoveryData = (RoomRecoveryData) objFromJson) != null && (time = roomRecoveryData.getTime()) != null && time.length() > 0) {
                roomRecoveryData.setErrorCode(i);
                roomRecoveryData.setErrorMsg(str);
                roomRecoveryData.setLogId(str2);
                SharedPreferences sharedPreferencesLIZIZ2 = LIZIZ();
                if (sharedPreferencesLIZIZ2 != null && (editorEdit = sharedPreferencesLIZIZ2.edit()) != null && (editorPutString = editorEdit.putString(O.C("enter_room_extension_", LIZ()), GsonProtectorUtils.toJson(GsonHelper.get(), roomRecoveryData))) != null) {
                    editorPutString.apply();
                }
            }
        }
    }
}
