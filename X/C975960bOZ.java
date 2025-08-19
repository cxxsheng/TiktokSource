package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975960bOZ {
    public static C959430axu LIZ(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            return new C959430axu(JSONObjectProtectorUtils.getBoolean(jSONObject, "isOpen"), JSONObjectProtectorUtils.getLong(jSONObject, "lastModifiedTimeStamp"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.deb.tag.ba.LtedTagManager$TagMeta$Companion", "fj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
