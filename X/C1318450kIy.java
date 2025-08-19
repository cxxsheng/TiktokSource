package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318450kIy {
    @JvmStatic
    public static final String LIZJ(int i, int i2, String str) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    return "rule_none";
                }
                return "test";
            }
            if (i2 != 5 && i2 != 16) {
                if (Intrinsics.areEqual(str, "relax_day")) {
                    return "self_day_remind";
                }
                if (Intrinsics.areEqual(str, "relax_night")) {
                    return "self_night_remind";
                }
                return "user_none";
            }
            return "sleep_remind";
        }
        if (Intrinsics.areEqual(str, "relax_day")) {
            return "sys_day_remind";
        }
        if (Intrinsics.areEqual(str, "relax_night")) {
            return "sys_night_remind";
        }
        return "sys_none";
    }

    @JvmStatic
    public static final void LIZ(String str, Aweme aweme, String host, int i, int i2) {
        String str2;
        int rule;
        String relaxType;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(host, "host");
        boolean z = true;
        int remindType = 0;
        if (aweme != null && aweme.getAwemeType() == 7000) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", str);
                jSONObject.put("material_type", UGCMonitor.TYPE_VIDEO);
                jSONObject.put(PushMessageHelper.ERROR_TYPE, i2);
                AntiAddictionMask antiAddictionMask = aweme.getAntiAddictionMask();
                if (antiAddictionMask != null && antiAddictionMask.getRemindType() == 3) {
                    str2 = "force";
                } else {
                    str2 = "remind";
                }
                jSONObject.put("mantle_type", str2);
                AntiAddictionMask antiAddictionMask2 = aweme.getAntiAddictionMask();
                if (antiAddictionMask2 == null || antiAddictionMask2.getRemindType() != 3) {
                    z = false;
                }
                String str3 = "";
                if (z) {
                    strLIZJ = "";
                } else {
                    AntiAddictionMask antiAddictionMask3 = aweme.getAntiAddictionMask();
                    if (antiAddictionMask3 != null) {
                        rule = antiAddictionMask3.getRule();
                    } else {
                        rule = 0;
                    }
                    AntiAddictionMask antiAddictionMask4 = aweme.getAntiAddictionMask();
                    if (antiAddictionMask4 != null) {
                        remindType = antiAddictionMask4.getRemindType();
                    }
                    AntiAddictionMask antiAddictionMask5 = aweme.getAntiAddictionMask();
                    if (antiAddictionMask5 != null) {
                        relaxType = antiAddictionMask5.getRelaxType();
                    } else {
                        relaxType = null;
                    }
                    strLIZJ = LIZJ(rule, remindType, relaxType);
                }
                jSONObject.put("mantle_video_type", strLIZJ);
                jSONObject.put("host", host);
                JSONObject jSONObject2 = new JSONObject();
                String aid = aweme.getAid();
                if (aid != null) {
                    str3 = aid;
                }
                jSONObject2.put("materia_id", str3);
                ApmAgent.monitorStatusAndEvent("anti_addiction_video_load", i, jSONObject, null, jSONObject2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("status = ");
                sb.append(i);
                sb.append(" ,");
                sb.append(jSONObject2);
                sb.append(",  ");
                sb.append(jSONObject);
                StringBuilderCache.release(sb);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.ut.ant7", "antadd1vilomo", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, RemindEvent remindEvent, C1316710kGA c1316710kGA, int i, String sendVideoType, String host, String message) {
        String str2;
        int iLJIIJ;
        String str3;
        String strLIZJ;
        C1318010kIG c1318010kIG;
        C1318010kIG c1318010kIG2;
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(sendVideoType, "sendVideoType");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", str);
            jSONObject.put("send_video_type", sendVideoType);
            jSONObject.put("material_type", UGCMonitor.TYPE_VIDEO);
            boolean z = true;
            int iLJIIIZ = 0;
            if (remindEvent != null && remindEvent.LJIIIZ() == 3) {
                str2 = "force";
            } else {
                str2 = "remind";
            }
            jSONObject.put("mantle_type", str2);
            if (remindEvent == null || remindEvent.LJIIIZ() != 3) {
                z = false;
            }
            String str4 = "";
            if (z) {
                strLIZJ = "";
            } else {
                if (remindEvent != null) {
                    iLJIIJ = remindEvent.LJIIJ();
                    iLJIIIZ = remindEvent.LJIIIZ();
                } else {
                    iLJIIJ = 0;
                }
                if (c1316710kGA == null || (c1318010kIG = c1316710kGA.LJFF) == null) {
                    str3 = null;
                } else {
                    str3 = c1318010kIG.LJ;
                }
                strLIZJ = LIZJ(iLJIIJ, iLJIIIZ, str3);
            }
            jSONObject.put("mantle_video_type", strLIZJ);
            jSONObject.put("host", host);
            jSONObject.put("message", message);
            JSONObject jSONObject2 = new JSONObject();
            if (c1316710kGA != null && (c1318010kIG2 = c1316710kGA.LJFF) != null && (aweme = c1318010kIG2.LIZ) != null && (aid = aweme.getAid()) != null) {
                str4 = aid;
            }
            jSONObject2.put("materia_id", str4);
            ApmAgent.monitorStatusAndEvent("anti_addiction_video_send", i, jSONObject, null, jSONObject2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status = ");
            sb.append(i);
            sb.append(" ,");
            sb.append(jSONObject2);
            sb.append(",  ");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.ut.ant7", "antadd1visenmo", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
