package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0r16, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576450r16 {
    public final long LIZ;
    public final int LIZIZ;

    public final String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("episode_id", this.LIZ);
        jSONObject.put("stage", this.LIZIZ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C1576450r16(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
