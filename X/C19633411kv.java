package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19633411kv {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19633411kv)) {
            return false;
        }
        C19633411kv c19633411kv = (C19633411kv) obj;
        return Intrinsics.areEqual(this.LIZ, c19633411kv.LIZ) && this.LIZIZ == c19633411kv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19633411kv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19633411kv.LIZLLL) && Intrinsics.areEqual(this.LJ, c19633411kv.LJ) && Intrinsics.areEqual(this.LJFF, c19633411kv.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailPreRequestCacheData(rawData=");
        sb.append(this.LIZ);
        sb.append(", cacheTime=");
        sb.append(this.LIZIZ);
        sb.append(", videoId=");
        sb.append(this.LIZJ);
        sb.append(", roomId=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(this.LJ);
        sb.append(", dataFrom=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19633411kv(String rawData, String str, String str2, String str3, long j, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = rawData;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = jSONObject;
        this.LJFF = str3;
    }
}
