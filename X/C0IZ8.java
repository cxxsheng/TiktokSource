package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0IZ8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZ8 {
    public JSONObject LIZ;
    public JSONObject LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public JSONObject LJFF;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsLoadParams:");
        JSONObject jSONObject = this.LIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6 = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append(";syncApiParams:");
        JSONObject jSONObject2 = this.LIZIZ;
        if (jSONObject2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        sb.append(";canvasDrawParams:");
        JSONObject jSONObject3 = this.LIZJ;
        if (jSONObject3 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
        sb.append(";imageLoadParams:");
        JSONObject jSONObject4 = this.LIZLLL;
        if (jSONObject4 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4);
        sb.append(";videoLoadParams:");
        JSONObject jSONObject5 = this.LJ;
        if (jSONObject5 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5 = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5);
        sb.append(";audioLoadParams:");
        JSONObject jSONObject6 = this.LJFF;
        if (jSONObject6 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6);
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6);
        return StringBuilderCache.release(sb);
    }
}
