package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4M, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4M {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L4M)) {
            return false;
        }
        C0L4M c0l4m = (C0L4M) obj;
        return Intrinsics.areEqual(this.LIZ, c0l4m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l4m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0l4m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0l4m.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MissionInfo(missionId=");
        sb.append(this.LIZ);
        sb.append(", missionName=");
        sb.append(this.LIZIZ);
        sb.append(", missionType=");
        sb.append(this.LIZJ);
        sb.append(", missionExtraJson=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L4M() {
        this(null, null, null, null);
    }

    public C0L4M(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
