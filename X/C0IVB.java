package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IVB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVB {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static JSONObject LIZIZ(Pair... pairArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : pairArr) {
            jSONObject.putOpt((String) pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }
}
