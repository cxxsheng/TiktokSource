package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883330YeG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C883330YeG)) {
            return false;
        }
        C883330YeG c883330YeG = (C883330YeG) obj;
        return Intrinsics.areEqual(this.LIZ, c883330YeG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c883330YeG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c883330YeG.LIZJ) && this.LIZLLL == c883330YeG.LIZLLL;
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
        sb.append("AwemeInfo(awemeId=");
        sb.append(this.LIZ);
        sb.append(", awemeDesc=");
        sb.append(this.LIZIZ);
        sb.append(", awemeNickName=");
        sb.append(this.LIZJ);
        sb.append(", awemePosition=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C883330YeG(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
