package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ec0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099610ec0 {
    public static C1099620ec1 LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C1099620ec1 c1099620ec1 = new C1099620ec1();
        try {
            String strOptString = jsonObject.optString("pigeonServiceEntityID");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"pigeonServiceEntityID\")");
            c1099620ec1.LJII(strOptString);
            String strOptString2 = jsonObject.optString("serviceEntityLogo");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"serviceEntityLogo\")");
            c1099620ec1.LJIIIIZZ(strOptString2);
            String strOptString3 = jsonObject.optString("serviceEntityName");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(\"serviceEntityName\")");
            c1099620ec1.LJIIIZ(strOptString3);
            String strOptString4 = jsonObject.optString("bizServiceEntityID");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(\"bizServiceEntityID\")");
            c1099620ec1.LJFF(strOptString4);
            c1099620ec1.LJI(new JSONObject(jsonObject.optString("extendJsonData")));
            return c1099620ec1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.us.dt.ServiceEntityInfo$Companion", "buildFromJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("ServiceEntityInfo#buildFromJsonObject", e.toString());
            return c1099620ec1;
        }
    }
}
