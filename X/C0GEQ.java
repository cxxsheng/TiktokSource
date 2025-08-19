package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GEQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GEQ {
    public static C0GEO LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "key");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "count");
            long j = JSONObjectProtectorUtils.getLong(jSONObject, "create_time");
            String strOptString = jSONObject.optString(MiPushMessage.KEY_EXTRA);
            if (strOptString == null) {
                strOptString = "";
            }
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "transform_type");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return new C0GEO(i, j, string, strOptString, string2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.w.rec.sho110", "jstr2tit", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
