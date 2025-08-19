package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.DialogStyle;
import com.ss.android.ugc.route_monitor.utils.Logger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ieh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255040ieh {
    public static DialogStyle LIZ(JSONObject jSONObject) {
        try {
            DialogStyle dialogStyle = new DialogStyle();
            String strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE);
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"title\")");
            dialogStyle.title = strOptString;
            String strOptString2 = jSONObject.optString("text");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObject.optString(\"text\")");
            dialogStyle.text = strOptString2;
            String strOptString3 = jSONObject.optString("negativeText");
            Intrinsics.checkExpressionValueIsNotNull(strOptString3, "jsonObject.optString(\"negativeText\")");
            dialogStyle.negativeText = strOptString3;
            String strOptString4 = jSONObject.optString("positiveText");
            Intrinsics.checkExpressionValueIsNotNull(strOptString4, "jsonObject.optString(\"positiveText\")");
            dialogStyle.positiveText = strOptString4;
            dialogStyle.setDialogDismissMs(jSONObject.optLong("dialogDismissMs"));
            return dialogStyle;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.DialogStyle$Companion", "parseFromJson$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
            return null;
        }
    }
}
