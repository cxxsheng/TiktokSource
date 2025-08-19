package com.bytedance.android.livesdk.chatroom.room.apm;

import X.AbstractC212611182c;
import X.C1423605ax;
import X.C928250a9c;
import android.content.SharedPreferences;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.room.apm.IRoomExitExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.RoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomExitExtensionMonitor extends RoomEnterExtensionMonitor implements IRoomExitExtensionMonitor {
    public final String d;

    @Override // com.bytedance.android.livesdk.chatroom.room.apm.RoomEnterExtensionMonitor
    public final String LIZ() {
        return this.d;
    }

    @Override // com.bytedance.android.live.room.apm.IRoomExitExtensionMonitor
    public final void markExitUpload4ExitMonitor() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (sharedPreferencesLIZIZ != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter_room_upload_extension");
            sb.append(this.d);
            SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb));
            if (editorRemove != null) {
                editorRemove.apply();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomExitExtensionMonitor(String sessionId) {
        super(sessionId);
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.d = sessionId;
    }

    @Override // com.bytedance.android.live.room.apm.IRoomExitExtensionMonitor
    public final JSONObject createExtraForLiveSquare(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "enter_from_merge", "live_merge");
        BaseMonitor.LJIILJJIL(jSONObject, "enter_method", "live_cover");
        String currentUserIdStr = C1423605ax.LIZIZ().getCurrentUserIdStr();
        if (currentUserIdStr == null) {
            currentUserIdStr = "0";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "user_id", currentUserIdStr);
        C928250a9c c928250a9c = RoomEnterExtensionMonitor.CREATOR;
        Date date = new Date();
        c928250a9c.getClass();
        String str2 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss:SSS", Locale.CHINA).format(date);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        BaseMonitor.LJIILJJIL(jSONObject, "real_time", str2);
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fail to get feed after click live square. Message is ");
            sb.append(str);
            BaseMonitor.LJIILJJIL(jSONObject, "err_msg", StringBuilderCache.release(sb));
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.live.room.apm.IRoomExitExtensionMonitor
    public final void markEnterUpload4ExitMonitor(String str, String str2) throws NumberFormatException {
        long j;
        long j2;
        SharedPreferences.Editor editorEdit;
        String str3;
        long j3 = 0;
        try {
            str3 = this.d;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.apm.roo14", "marenupl2eximo", "java/lang/Exception", ProfileManager.VERSION);
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exitExtensionMonitor's session is invalid: ");
            sb.append(this.d);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LIZ("live_sdk_monitor", strRelease);
        }
        if (str3 != null) {
            j = Long.parseLong(str3);
        } else {
            j = 0;
        }
        RoomEnterExtensionMonitor.RoomRecoveryData roomRecoveryData = new RoomEnterExtensionMonitor.RoomRecoveryData();
        C928250a9c c928250a9c = RoomEnterExtensionMonitor.CREATOR;
        Date date = new Date(j);
        c928250a9c.getClass();
        String str4 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss:SSS", Locale.CHINA).format(date);
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        roomRecoveryData.setTime(str4);
        if (str != null) {
            try {
                j2 = Long.parseLong(str);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.r.apm.roo14", "marenupl2eximo", "java/lang/Exception", ProfileManager.VERSION);
                LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("roomId is invalid: ");
                sb2.append(str);
                String strRelease2 = StringBuilderCache.release(sb2);
                liveTraceLoggerInst2.getClass();
                AbstractC212611182c.LIZ("enter_room_extension_", strRelease2);
            }
        } else {
            j2 = 0;
        }
        roomRecoveryData.setRoomId(j2);
        if (str2 != null) {
            try {
                j3 = Long.parseLong(str2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.r.apm.roo14", "marenupl2eximo", "java/lang/Exception", ProfileManager.VERSION);
                LiveTraceLogger liveTraceLoggerInst3 = LiveTraceLogger.inst();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("anchorId is invalid: ");
                sb3.append(str2);
                String strRelease3 = StringBuilderCache.release(sb3);
                liveTraceLoggerInst3.getClass();
                AbstractC212611182c.LIZ("enter_room_extension_", strRelease3);
            }
        }
        roomRecoveryData.setAnchorId(j3);
        String currentUserIdStr = C1423605ax.LIZIZ().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        roomRecoveryData.setUserId(currentUserIdStr);
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (sharedPreferencesLIZIZ != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null) {
            SharedPreferences.Editor editorPutString = editorEdit.putString("enter_room_upload_extension" + this.d, GsonProtectorUtils.toJson(GsonHelper.get(), roomRecoveryData));
            if (editorPutString != null) {
                editorPutString.apply();
            }
        }
    }
}
