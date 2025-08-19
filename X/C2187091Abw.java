package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Abw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187091Abw implements InterfaceC2186971Abk {
    public static final C2187091Abw LIZ = new C2187091Abw();

    public static void LIZJ(boolean z, boolean z2) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_success", obj);
        if (!z2) {
            str = "0";
        }
        jSONObject.put("is_first", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("virtual_avatar_character_submit_response", jSONObject, "com.bytedance.ies.ui_for_d.utils.TerminalMonitorUitls", "com.bytedance.ies.ui_for_d.utils.TerminalMonitorUitls", "monitorSubmitResponseRate", "(ZZ)V", "0");
    }

    @Override // X.InterfaceC2186971Abk
    public final void LIZ(ExceptionResult exceptionResult, String reqMsg) throws JSONException {
        Integer numValueOf;
        String string;
        Intrinsics.checkNotNullParameter(reqMsg, "reqMsg");
        JSONObject jSONObject = new JSONObject();
        if (exceptionResult == null || (string = exceptionResult.getMsg()) == null) {
            StringBuilder sb = new StringBuilder("errorCode = ");
            if (exceptionResult != null) {
                numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            string = sb.toString();
        }
        jSONObject.put("error", string);
        jSONObject.put("reqMsg", reqMsg);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("fetch_loki_error", jSONObject, "com.bytedance.ies.ui_for_d.utils.TerminalMonitorUitls", "com.bytedance.ies.ui_for_d.utils.TerminalMonitorUitls", "fetchLokieError", "(Lcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(long r4, long r6, java.lang.String r8, boolean r9) throws org.json.JSONException {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r2 = "clonex_launch_duration"
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            int r1 = r8.hashCode()
            r0 = -1481559108(0xffffffffa7b133bc, float:-4.918346E-15)
            if (r1 == r0) goto L56
            r0 = -1466349041(0xffffffffa8994a0f, float:-1.701853E-14)
            if (r1 == r0) goto L4b
            r0 = 1315871823(0x4e6e9c4f, float:1.00080531E9)
            if (r1 != r0) goto L61
            java.lang.String r0 = "clonex_opt_res_duet"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L61
            java.lang.String r1 = "duet"
        L29:
            java.lang.String r0 = "enter_from"
            r3.put(r0, r1)
            java.lang.String r0 = "resource_prepare_duration"
            r3.put(r0, r4)
            java.lang.String r0 = "total_duration"
            r3.put(r0, r6)
            java.lang.String r0 = "open_optimize"
            r3.put(r0, r9)
            java.lang.String r4 = "com.bytedance.ies.ui_for_d.utils.TerminalMonitorUitls"
            java.lang.String r5 = "com.bytedance.ies.ui_for_d.utils.TerminalMonitorUitls"
            java.lang.String r6 = "monitorPreload"
            java.lang.String r7 = "(JJLjava/lang/String;Z)V"
            java.lang.String r8 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r2, r3, r4, r5, r6, r7, r8)
            return
        L4b:
            java.lang.String r0 = "clonex_opt_res_personal"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L61
            java.lang.String r1 = "creation"
            goto L29
        L56:
            java.lang.String r0 = "clonex_opt_res_sjb"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L61
            java.lang.String r1 = "sjb"
            goto L29
        L61:
            java.lang.String r1 = ""
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2187091Abw.LIZIZ(long, long, java.lang.String, boolean):void");
    }
}
