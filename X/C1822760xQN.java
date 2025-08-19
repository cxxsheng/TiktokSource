package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822760xQN {
    public final String LIZ;
    public final Long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final byte[] LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1822760xQN)) {
            return false;
        }
        C1822760xQN c1822760xQN = (C1822760xQN) obj;
        return Intrinsics.areEqual(this.LIZ, c1822760xQN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1822760xQN.LIZIZ) && this.LIZJ == c1822760xQN.LIZJ && this.LIZLLL == c1822760xQN.LIZLLL && Intrinsics.areEqual(this.LJ, c1822760xQN.LJ) && Intrinsics.areEqual(this.LJFF, c1822760xQN.LJFF) && Intrinsics.areEqual(this.LJI, c1822760xQN.LJI) && Intrinsics.areEqual(this.LJII, c1822760xQN.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1822760xQN.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        byte[] bArr = this.LJ;
        int iHashCode3 = (iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRtcWsMessage(seqId=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(", serviceId=");
        sb.append(this.LIZJ);
        sb.append(", method=");
        sb.append(this.LIZLLL);
        sb.append(", payload=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", payloadType=");
        sb.append(this.LJFF);
        sb.append(", payloadEncoding=");
        sb.append(this.LJI);
        sb.append(", headers=");
        sb.append(this.LJII);
        sb.append(", sequenceId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1822760xQN(String str, Long l, int i, int i2, byte[] bArr, String str2, String str3, Map<String, String> map, String str4) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = bArr;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = map;
        this.LJIIIIZZ = str4;
    }
}
