package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712700Rqj {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C712700Rqj)) {
            return false;
        }
        C712700Rqj c712700Rqj = (C712700Rqj) obj;
        return Intrinsics.areEqual(this.LIZ, c712700Rqj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c712700Rqj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c712700Rqj.LIZJ) && this.LIZLLL == c712700Rqj.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVMusicParam(path=");
        sb.append(this.LIZ);
        sb.append(", musicName=");
        sb.append(this.LIZIZ);
        sb.append(", mid=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C712700Rqj(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
