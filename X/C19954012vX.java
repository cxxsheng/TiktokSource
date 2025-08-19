package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;

/* renamed from: X.12vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19954012vX {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ() {
        return Random.Default.nextFloat();
    }

    public static HashMap LIZIZ(String playTimeDist) {
        Intrinsics.checkNotNullParameter(playTimeDist, "playTimeDist");
        if (TextUtils.isEmpty(playTimeDist)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(playTimeDist);
            if (jSONArray.length() >= 3) {
                HashMap map = new HashMap();
                map.put("gamma", Double.valueOf(jSONArray.optDouble(0)));
                map.put("beta", Double.valueOf(jSONArray.optDouble(1)));
                map.put("eta", Double.valueOf(jSONArray.optDouble(2)));
                return map;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlc3", "padis23par", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }
}
