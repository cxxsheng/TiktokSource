package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384420EvV {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384420EvV)) {
            return false;
        }
        C384420EvV c384420EvV = (C384420EvV) obj;
        return Intrinsics.areEqual(this.LIZ, c384420EvV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384420EvV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384420EvV.LIZJ) && this.LIZLLL == c384420EvV.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public C384420EvV() {
        this(null, null, null, true);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightTitleConfig(oftenWatchTitle=");
        sb.append(this.LIZ);
        sb.append(", historyRecordTitle=");
        sb.append(this.LIZIZ);
        sb.append(", historyRecordSchema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C384420EvV(String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
    }
}
