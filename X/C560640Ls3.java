package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ls3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560640Ls3 {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C560640Ls3)) {
            return false;
        }
        C560640Ls3 c560640Ls3 = (C560640Ls3) obj;
        return Intrinsics.areEqual(this.LIZ, c560640Ls3.LIZ) && this.LIZIZ == c560640Ls3.LIZIZ && this.LIZJ == c560640Ls3.LIZJ && this.LIZLLL == c560640Ls3.LIZLLL && Intrinsics.areEqual(this.LJ, c560640Ls3.LJ) && this.LJFF == c560640Ls3.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumImageMobData(scene=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", enterScene=");
        sb.append(this.LIZLLL);
        sb.append(", callerId=");
        sb.append(this.LJ);
        sb.append(", isFirstEnter=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C560640Ls3(int i, long j, boolean z, int i2, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = z;
    }
}
