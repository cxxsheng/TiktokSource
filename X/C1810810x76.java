package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x76, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810810x76 {
    public static final C1810810x76 LIZJ;
    public static final C1810810x76 LIZLLL;
    public static final C1810810x76 LJ;
    public static final C1810810x76 LJFF;
    public final int LIZ;
    public final JSONObject LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mr_");
        sb.append(C1810810x76.class.getSimpleName());
        StringBuilderCache.release(sb);
        LIZJ = new C1810810x76(0, null);
        LIZLLL = new C1810810x76(-1, null);
        LJ = new C1810810x76(-2, null);
        LJFF = new C1810810x76(-3, null);
    }

    public final String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", this.LIZ);
            JSONObject jSONObject2 = this.LIZIZ;
            if (jSONObject2 != null) {
                jSONObject.put("data", jSONObject2);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.mix27.br.InvokeResult", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public C1810810x76(int i, JSONObject jSONObject) {
        this.LIZ = i;
        this.LIZIZ = jSONObject;
    }
}
