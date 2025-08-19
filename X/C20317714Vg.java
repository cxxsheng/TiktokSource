package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.14Vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20317714Vg {
    public boolean LIZ = true;

    public void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.LIZ = LIZIZ("is_enable", jSONObject, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.set.BaseSetting", "extractFromJson", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    public static boolean LIZIZ(String str, JSONObject jSONObject, boolean z) {
        if (jSONObject != null && !TextUtils.isEmpty(str) && jSONObject.has(str)) {
            if (jSONObject.optBoolean(str, z)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("please replace True/False with 1/0 for setting :");
                sb.append(str);
                StringBuilderCache.release(sb);
                return true;
            }
            if (jSONObject.optInt(str, z ? 1 : 0) == 1) {
                return true;
            }
            return false;
        }
        return z;
    }
}
