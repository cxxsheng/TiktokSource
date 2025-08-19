package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176417nD {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C21176417nD() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21176417nD)) {
            return false;
        }
        C21176417nD c21176417nD = (C21176417nD) obj;
        return Intrinsics.areEqual(this.LIZ, c21176417nD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21176417nD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21176417nD.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RechargeChannelPrams(platform=");
        sb.append(this.LIZ);
        sb.append(", bizPage=");
        sb.append(this.LIZIZ);
        sb.append(", bizScene=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("l1", this.LIZ);
        jSONObject.put("l2", this.LIZIZ);
        jSONObject.put("l3", this.LIZJ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C21176417nD(String str, String str2, int i) {
        String str3;
        if ((i & 1) != 0) {
            str3 = "android";
        } else {
            str3 = null;
        }
        str = (i & 2) != 0 ? "" : str;
        str2 = (i & 4) != 0 ? "" : str2;
        this.LIZ = str3;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
