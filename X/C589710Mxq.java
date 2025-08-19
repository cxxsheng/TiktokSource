package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Mxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589710Mxq {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final ECHybridNetworkVO LJFF;
    public final JSONObject LJI;
    public final Throwable LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C589710Mxq)) {
            return false;
        }
        C589710Mxq c589710Mxq = (C589710Mxq) obj;
        return Intrinsics.areEqual(this.LIZ, c589710Mxq.LIZ) && this.LIZIZ == c589710Mxq.LIZIZ && this.LIZJ == c589710Mxq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c589710Mxq.LIZLLL) && Intrinsics.areEqual(this.LJ, c589710Mxq.LJ) && Intrinsics.areEqual(this.LJFF, c589710Mxq.LJFF) && Intrinsics.areEqual(this.LJI, c589710Mxq.LJI) && Intrinsics.areEqual(this.LJII, c589710Mxq.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        ECHybridNetworkVO eCHybridNetworkVO = this.LJFF;
        int iHashCode3 = (iHashCode2 + (eCHybridNetworkVO == null ? 0 : eCHybridNetworkVO.hashCode())) * 31;
        JSONObject jSONObject = this.LJI;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Throwable th = this.LJII;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallPrefetchDTO(apiKey=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", result=");
        sb.append(this.LIZLLL);
        sb.append(", uid=");
        sb.append(this.LJ);
        sb.append(", requestVO=");
        sb.append(this.LJFF);
        sb.append(", pitayaMessage=");
        sb.append(this.LJI);
        sb.append(", throwable=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C589710Mxq(String apiKey, long j, long j2, String str, String uid, ECHybridNetworkVO eCHybridNetworkVO, JSONObject jSONObject, Throwable th) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = apiKey;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
        this.LJ = uid;
        this.LJFF = eCHybridNetworkVO;
        this.LJI = jSONObject;
        this.LJII = th;
    }
}
