package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320560kMN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1320560kMN)) {
            return false;
        }
        C1320560kMN c1320560kMN = (C1320560kMN) obj;
        return Intrinsics.areEqual(this.LIZ, c1320560kMN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1320560kMN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1320560kMN.LIZJ);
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
        sb.append("HotspotChallengeInfo(musicId=");
        sb.append(this.LIZ);
        sb.append(", stickerId=");
        sb.append(this.LIZIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1320560kMN(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
