package X;

import bytekn.foundation.io.file.FileType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315341FdJ {
    public final String LIZ;
    public final C2315371FdM LIZIZ;
    public final C2315371FdM LIZJ;
    public final Double LIZLLL;
    public final Double LJ;
    public final Long LJFF;
    public final FileType LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2315341FdJ)) {
            return false;
        }
        C2315341FdJ c2315341FdJ = (C2315341FdJ) obj;
        return Intrinsics.areEqual(this.LIZ, c2315341FdJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2315341FdJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2315341FdJ.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c2315341FdJ.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c2315341FdJ.LJ) && Intrinsics.areEqual(this.LJFF, c2315341FdJ.LJFF) && this.LJI == c2315341FdJ.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Double d = this.LIZLLL;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l = this.LJFF;
        return ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileMeta(name=");
        sb.append(this.LIZ);
        sb.append(", absolutePath=");
        sb.append(this.LIZIZ);
        sb.append(", canonicalPath=");
        sb.append(this.LIZJ);
        sb.append(", createdAt=");
        sb.append(this.LIZLLL);
        sb.append(", modifiedAt=");
        sb.append(this.LJ);
        sb.append(", size=");
        sb.append(this.LJFF);
        sb.append(", type=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2315341FdJ(String name, C2315371FdM absolutePath, C2315371FdM canonicalPath, Double d, Double d2, Long l, FileType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = absolutePath;
        this.LIZJ = canonicalPath;
        this.LIZLLL = d;
        this.LJ = d2;
        this.LJFF = l;
        this.LJI = type;
    }
}
