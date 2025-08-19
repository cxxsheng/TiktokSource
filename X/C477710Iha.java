package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477710Iha {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C477710Iha)) {
            return false;
        }
        C477710Iha c477710Iha = (C477710Iha) obj;
        return Intrinsics.areEqual(this.LIZ, c477710Iha.LIZ) && Intrinsics.areEqual(this.LIZIZ, c477710Iha.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c477710Iha.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c477710Iha.LIZLLL) && Intrinsics.areEqual(this.LJ, c477710Iha.LJ) && Intrinsics.areEqual(this.LJFF, c477710Iha.LJFF);
    }

    public final int hashCode() {
        return (((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{id: ");
        sb.append(this.LIZ);
        sb.append(", name: ");
        sb.append(this.LIZIZ);
        sb.append(", version: ");
        sb.append(this.LIZJ);
        sb.append(", src: ");
        sb.append(this.LIZLLL.size());
        sb.append(", md5: ");
        sb.append(this.LJ);
        sb.append(", loadTime: ");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C477710Iha(String id, String name, String version, List src, List loadTime, String md5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(loadTime, "loadTime");
        this.LIZ = id;
        this.LIZIZ = name;
        this.LIZJ = version;
        this.LIZLLL = src;
        this.LJ = md5;
        this.LJFF = loadTime;
    }
}
