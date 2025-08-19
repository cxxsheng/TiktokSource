package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064120dgl {
    public final String LIZ;
    public final File LIZIZ;
    public final Long LIZJ;
    public final List<Float> LIZLLL;
    public final Integer LJ;

    public C1064120dgl() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064120dgl)) {
            return false;
        }
        C1064120dgl c1064120dgl = (C1064120dgl) obj;
        return Intrinsics.areEqual(this.LIZ, c1064120dgl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1064120dgl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1064120dgl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1064120dgl.LIZLLL) && Intrinsics.areEqual(this.LJ, c1064120dgl.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        File file = this.LIZIZ;
        int iHashCode2 = (iHashCode + (file == null ? 0 : file.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        List<Float> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordInfo(from=");
        sb.append(this.LIZ);
        sb.append(", file=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", volumeList=");
        sb.append(this.LIZLLL);
        sb.append(", errorCode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1064120dgl(String str, File file, Long l, Integer num, int i) {
        str = (i & 1) != 0 ? null : str;
        file = (i & 2) != 0 ? null : file;
        l = (i & 4) != 0 ? null : l;
        num = (i & 16) != 0 ? null : num;
        this.LIZ = str;
        this.LIZIZ = file;
        this.LIZJ = l;
        this.LIZLLL = null;
        this.LJ = num;
    }
}
