package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722960SHj {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722960SHj)) {
            return false;
        }
        C722960SHj c722960SHj = (C722960SHj) obj;
        return Intrinsics.areEqual(this.LIZ, c722960SHj.LIZ) && this.LIZIZ == c722960SHj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c722960SHj.LIZJ) && this.LIZLLL == c722960SHj.LIZLLL && this.LJ == c722960SHj.LJ && Intrinsics.areEqual(this.LJFF, c722960SHj.LJFF) && Intrinsics.areEqual(this.LJI, c722960SHj.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitionParam(tabName=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", transition=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", isOverlap=");
        sb.append(this.LJ);
        sb.append(", effectId=");
        sb.append(this.LJFF);
        sb.append(", transitionName=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C722960SHj(String str, String str2, String str3, long j, boolean z, int i, int i2) {
        this(str, i, str2, j, (i2 & 16) != 0 ? true : z, (String) null, (i2 & 64) != 0 ? null : str3);
    }

    public C722960SHj(String tabName, int i, String transition, long j, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(transition, "transition");
        this.LIZ = tabName;
        this.LIZIZ = i;
        this.LIZJ = transition;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = str;
        this.LJI = str2;
    }
}
