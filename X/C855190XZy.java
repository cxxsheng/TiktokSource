package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855190XZy {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final C2226908hE LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855190XZy)) {
            return false;
        }
        C855190XZy c855190XZy = (C855190XZy) obj;
        return Intrinsics.areEqual(this.LIZ, c855190XZy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c855190XZy.LIZIZ) && this.LIZJ == c855190XZy.LIZJ && this.LIZLLL == c855190XZy.LIZLLL && Intrinsics.areEqual(this.LJ, c855190XZy.LJ) && Intrinsics.areEqual(this.LJFF, c855190XZy.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        C2226908hE c2226908hE = this.LJFF;
        return iHashCode + (c2226908hE == null ? 0 : c2226908hE.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverInfo(path=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", isVertical=");
        sb.append(this.LIZJ);
        sb.append(", initIndex=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", imageUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C855190XZy(String path, String desc, boolean z, int i, String title, C2226908hE c2226908hE) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = path;
        this.LIZIZ = desc;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = title;
        this.LJFF = c2226908hE;
    }
}
