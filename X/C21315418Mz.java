package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21315418Mz {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21315418Mz)) {
            return false;
        }
        C21315418Mz c21315418Mz = (C21315418Mz) obj;
        return this.LIZ == c21315418Mz.LIZ && Intrinsics.areEqual(this.LIZIZ, c21315418Mz.LIZIZ) && this.LIZJ == c21315418Mz.LIZJ && this.LIZLLL == c21315418Mz.LIZLLL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return ((((i + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("cid", this.LIZ).put("label", this.LIZIZ).put("trackCount", this.LIZJ).put("actualTrackCount", this.LIZLLL));
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject()\n           …)\n            .toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C21315418Mz(long j, String str, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
