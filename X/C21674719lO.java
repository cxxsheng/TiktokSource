package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21674719lO {
    public static C21674819lP LIZ(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("pid");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"pid\")");
            String strOptString2 = jSONObject.optString("pName");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"pName\")");
            String strOptString3 = jSONObject.optString("sdkPageId");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(\"sdkPageId\")");
            return new C21674819lP(strOptString, strOptString2, strOptString3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.collector.PageHolder$PageInfo$Companion", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
