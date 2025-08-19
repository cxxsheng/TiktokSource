package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529310pn4 {
    public static JSONObject LIZ(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            C1501000p3P.LJ("interactive_predefine", "meta json init success", null);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.int1.gam.ext2.gol.pre4.mo.met21", "gj", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("meta json init failed:");
            sb.append(e.getMessage());
            C1501000p3P.LIZIZ("interactive_predefine", StringBuilderCache.release(sb), null);
            return null;
        }
    }
}
