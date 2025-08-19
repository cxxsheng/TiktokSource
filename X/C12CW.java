package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12CW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CW {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final JSONObject LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12CW)) {
            return false;
        }
        C12CW c12cw = (C12CW) obj;
        return this.LIZ == c12cw.LIZ && this.LIZIZ == c12cw.LIZIZ && this.LIZJ == c12cw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c12cw.LIZLLL) && Intrinsics.areEqual(this.LJ, c12cw.LJ) && Intrinsics.areEqual(this.LJFF, c12cw.LJFF);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LJFF;
        return iHashCode2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardedVideoAdCompleteParams(watchTime=");
        sb.append(this.LIZ);
        sb.append(", inspireTime=");
        sb.append(this.LIZIZ);
        sb.append(", rewardedTimes=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(", extraInfo=");
        sb.append(this.LJ);
        sb.append(", adSiteExtraInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12CW(int i, int i2, int i3, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = jSONObject;
        this.LJFF = jSONObject2;
    }
}
