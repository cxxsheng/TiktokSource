package X;

import O.O;
import android.content.ComponentName;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HGJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGJ {
    public static JSONObject LIZ(Intent intent) {
        intent.getPackage();
        ComponentName component = intent.getComponent();
        JSONObject jSONObject = new JSONObject();
        if (component != null) {
            try {
                jSONObject.put("target_class", component.getClassName());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.IntentUtils", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("IntentUtils", "[toJson]error when parse Intent ", th);
            }
        }
        if (!TextUtils.isEmpty(intent.getAction())) {
            jSONObject.put("action", intent.getAction());
        }
        if (intent.getData() != null) {
            new StringBuilder();
            jSONObject.put("data", O.C(intent.getData().getHost(), "://", intent.getData().getScheme()));
            return jSONObject;
        }
        return jSONObject;
    }
}
