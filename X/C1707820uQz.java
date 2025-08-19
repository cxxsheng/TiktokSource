package X;

import android.text.TextUtils;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0uQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707820uQz {
    public static final ILiveOuterService LIZ;
    public static final InterfaceC928620aAD LIZIZ;

    static {
        InterfaceC928620aAD formatTraceMonitor;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        LIZ = iLiveOuterServiceLLLLLLIL;
        IFormatSDKService formatSDKService = iLiveOuterServiceLLLLLLIL.getLive().getFormatSDKService();
        if (formatSDKService != null) {
            formatTraceMonitor = formatSDKService.getFormatTraceMonitor();
        } else {
            formatTraceMonitor = null;
        }
        LIZIZ = formatTraceMonitor;
    }

    public static C1711350uWg LIZJ() {
        C1711350uWg.E.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("FormatRoomContext");
        if (!(c1627510sLSLJFF instanceof C1711350uWg)) {
            c1627510sLSLJFF = null;
        }
        return (C1711350uWg) c1627510sLSLJFF;
    }

    public static FormatRoom LIZIZ() {
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        C1711350uWg.E.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("FormatRoomContext");
        if (!(c1627510sLSLJFF instanceof C1711350uWg)) {
            c1627510sLSLJFF = null;
        }
        C1711350uWg c1711350uWg = (C1711350uWg) c1627510sLSLJFF;
        if (c1711350uWg == null || (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) == null) {
            return null;
        }
        return interfaceC1162704ZyKl1.getValue();
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        String bizRoomId;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value5;
        String str;
        InterfaceC1162204Zt<String> interfaceC1162204ZtPl1;
        String value6;
        InterfaceC1702306eo<String> interfaceC1702306eoHl1;
        String value7;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtLl1;
        String value8;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        try {
            C1711350uWg c1711350uWgLIZJ = LIZJ();
            String str2 = "";
            if (c1711350uWgLIZJ == null || (interfaceC1702306eoFl1 = c1711350uWgLIZJ.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
                value = "";
            }
            jSONObject.put("enter_from", value);
            C1711350uWg c1711350uWgLIZJ2 = LIZJ();
            if (c1711350uWgLIZJ2 == null || (interfaceC1702306eoGl1 = c1711350uWgLIZJ2.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
                value2 = "";
            }
            jSONObject.put("enter_method", value2);
            C1711350uWg c1711350uWgLIZJ3 = LIZJ();
            if (c1711350uWgLIZJ3 == null || (interfaceC1162204ZtZk1 = c1711350uWgLIZJ3.Zk1()) == null || (value3 = interfaceC1162204ZtZk1.getValue()) == null) {
                value3 = "";
            }
            jSONObject.put("action_type", value3);
            C1711350uWg c1711350uWgLIZJ4 = LIZJ();
            if (c1711350uWgLIZJ4 != null && (interfaceC1162204ZtLl1 = c1711350uWgLIZJ4.ll1()) != null && (value8 = interfaceC1162204ZtLl1.getValue()) != null) {
                str2 = value8;
            }
            JSONObject jSONObject2 = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject2.optString(next);
                if (StringExtKt.isNotNullOrEmpty(next) && StringExtKt.isNotNullOrEmpty(strOptString)) {
                    jSONObject.put(next, strOptString);
                }
            }
            C1711350uWg c1711350uWgLIZJ5 = LIZJ();
            if (c1711350uWgLIZJ5 == null || (interfaceC1702306eoAl1 = c1711350uWgLIZJ5.al1()) == null || (value4 = interfaceC1702306eoAl1.getValue()) == null) {
                value4 = "0";
            }
            jSONObject.put("format_digital_human_id", value4);
            C1711350uWg c1711350uWgLIZJ6 = LIZJ();
            if (c1711350uWgLIZJ6 != null && (interfaceC1702306eoHl1 = c1711350uWgLIZJ6.hl1()) != null && (value7 = interfaceC1702306eoHl1.getValue()) != null && !TextUtils.isEmpty(value7)) {
                jSONObject.put("group_id", value7);
            }
            C1711350uWg c1711350uWgLIZJ7 = LIZJ();
            if (c1711350uWgLIZJ7 != null && (interfaceC1162204ZtPl1 = c1711350uWgLIZJ7.pl1()) != null && (value6 = interfaceC1162204ZtPl1.getValue()) != null && !TextUtils.isEmpty(value6)) {
                jSONObject.put("search_result_id", value6);
            }
            C1711350uWg c1711350uWgLIZJ8 = LIZJ();
            if (c1711350uWgLIZJ8 != null && (interfaceC1162704ZyDl1 = c1711350uWgLIZJ8.dl1()) != null && (value5 = interfaceC1162704ZyDl1.getValue()) != null && (str = value5.get("session_id")) != null && !TextUtils.isEmpty(str)) {
                jSONObject.put("chat_id", str);
            }
            FormatRoom formatRoomLIZIZ = LIZIZ();
            if (formatRoomLIZIZ != null && (bizRoomId = formatRoomLIZIZ.getBizRoomId()) != null && !TextUtils.isEmpty(bizRoomId)) {
                jSONObject.put("biz_room_id", bizRoomId);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.for6", "fil1compint7tra1", "org/json/JSONException", ProfileManager.VERSION);
            IMLog.e("FormatLogger", "parse schema log_extra error");
        }
    }

    public static void LJ(FormatMonitorData event, Throwable th) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = new JSONObject();
            Pair pairLJIIIIZZ = LJIIIIZZ(th, jSONObject);
            LJFF(event, new C1707830uR0(((Number) pairLJIIIIZZ.getFirst()).intValue(), (String) pairLJIIIIZZ.getSecond(), jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.for.ut.for6", "moexc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static void LJI(FormatMonitorData event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("logid", str);
            LJII(event, new C1707830uR0((String) null, jSONObject, 6));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ut.for6", "monor", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZLLL(FormatMonitorData event, JSONObject extra) throws JSONException {
        String string;
        FormatRoom.FormatUser formatInfo;
        String string2;
        Owner owner;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZ(extra);
        InterfaceC928620aAD interfaceC928620aAD = LIZIZ;
        if (interfaceC928620aAD != null) {
            String eventName = event.getEventName();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            FormatRoom formatRoomLIZIZ = LIZIZ();
            String str = "";
            if (formatRoomLIZIZ == null || (owner = formatRoomLIZIZ.getOwner()) == null || (string = Long.valueOf(owner.getUserId()).toString()) == null) {
                string = "";
            }
            FormatRoom formatRoomLIZIZ2 = LIZIZ();
            if (formatRoomLIZIZ2 != null && (formatInfo = formatRoomLIZIZ2.getFormatInfo()) != null && (string2 = Long.valueOf(formatInfo.getFormatId()).toString()) != null) {
                str = string2;
            }
            interfaceC928620aAD.LIZ(eventName, 0, "", jSONObject, jSONObject2, extra, string, str);
        }
    }

    public static void LJFF(FormatMonitorData event, C1707830uR0 traceData) throws JSONException {
        String string;
        FormatRoom.FormatUser formatInfo;
        String string2;
        Owner owner;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(traceData, "traceData");
        LIZ(traceData.LIZ);
        InterfaceC928620aAD interfaceC928620aAD = LIZIZ;
        if (interfaceC928620aAD != null) {
            String eventName = event.getEventName();
            int i = traceData.LIZIZ;
            String str = traceData.LIZJ;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = traceData.LIZ;
            FormatRoom formatRoomLIZIZ = LIZIZ();
            String str2 = "";
            if (formatRoomLIZIZ == null || (owner = formatRoomLIZIZ.getOwner()) == null || (string = Long.valueOf(owner.getUserId()).toString()) == null) {
                string = "";
            }
            FormatRoom formatRoomLIZIZ2 = LIZIZ();
            if (formatRoomLIZIZ2 != null && (formatInfo = formatRoomLIZIZ2.getFormatInfo()) != null && (string2 = Long.valueOf(formatInfo.getFormatId()).toString()) != null) {
                str2 = string2;
            }
            interfaceC928620aAD.LIZ(eventName, i, str, jSONObject, jSONObject2, jSONObject3, string, str2);
        }
    }

    public static void LJII(FormatMonitorData event, C1707830uR0 traceData) throws JSONException {
        String string;
        FormatRoom.FormatUser formatInfo;
        String string2;
        Owner owner;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(traceData, "traceData");
        LIZ(traceData.LIZ);
        InterfaceC928620aAD interfaceC928620aAD = LIZIZ;
        if (interfaceC928620aAD != null) {
            String eventName = event.getEventName();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = traceData.LIZ;
            FormatRoom formatRoomLIZIZ = LIZIZ();
            String str = "";
            if (formatRoomLIZIZ == null || (owner = formatRoomLIZIZ.getOwner()) == null || (string = Long.valueOf(owner.getUserId()).toString()) == null) {
                string = "";
            }
            FormatRoom formatRoomLIZIZ2 = LIZIZ();
            if (formatRoomLIZIZ2 != null && (formatInfo = formatRoomLIZIZ2.getFormatInfo()) != null && (string2 = Long.valueOf(formatInfo.getFormatId()).toString()) != null) {
                str = string2;
            }
            interfaceC928620aAD.LIZ(eventName, 0, "", jSONObject, jSONObject2, jSONObject3, string, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJIIIIZZ(java.lang.Throwable r7, org.json.JSONObject r8) {
        /*
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r3 = ""
            r6 = -1
            r0 = 0
            if (r7 == 0) goto L51
            boolean r1 = r7 instanceof com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L45
            java.lang.String r2 = "detail_url"
            r1 = r7
            com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException r1 = (com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException) r1     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r1.getUrl()     // Catch: java.lang.Throwable -> L55
            r8.put(r2, r1)     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "logid"
            r1 = r7
            com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException r1 = (com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException) r1     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r1.getLogId()     // Catch: java.lang.Throwable -> L55
            r8.put(r2, r1)     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "prompt"
            r1 = r7
            com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException r1 = (com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException) r1     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r1.getPrompt()     // Catch: java.lang.Throwable -> L55
            r8.put(r2, r1)     // Catch: java.lang.Throwable -> L55
            r1 = r7
            com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException r1 = (com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException) r1     // Catch: java.lang.Throwable -> L55
            int r6 = r1.getErrorCode()     // Catch: java.lang.Throwable -> L55
            com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException r7 = (com.ss.android.ugc.aweme.im.format.base.network.CustomApiServerException) r7     // Catch: java.lang.Throwable -> L55
            java.lang.String r5 = r7.getErrorMsg()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L51
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4f
            goto L4d
        L45:
            java.lang.String r5 = r7.getMessage()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L51
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4f
        L4d:
            r3 = r5
            goto L51
        L4f:
            r4 = move-exception
            goto L57
        L51:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L55
            goto L6a
        L55:
            r4 = move-exception
            r5 = r3
        L57:
            java.lang.String r3 = "c.s.a.u.aw.i.for.ut.for6"
            java.lang.String r2 = "pexci"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            r3 = r5
        L6a:
            int r0 = r3.length()
            if (r0 != 0) goto L72
            java.lang.String r3 = "未知错误"
        L72:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.<init>(r0, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1707820uQz.LJIIIIZZ(java.lang.Throwable, org.json.JSONObject):kotlin.Pair");
    }
}
