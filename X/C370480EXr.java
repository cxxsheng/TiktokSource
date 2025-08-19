package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370480EXr {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final int hashCode() {
        return (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieImageSpec(id='");
        sb.append(this.LIZ);
        sb.append("', path='");
        sb.append(this.LIZIZ);
        sb.append("', name='");
        sb.append(this.LIZJ);
        sb.append("', width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C370480EXr.class != obj.getClass()) {
            return false;
        }
        C370480EXr c370480EXr = (C370480EXr) obj;
        if (Intrinsics.areEqual(this.LIZ, c370480EXr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370480EXr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c370480EXr.LIZJ) && this.LIZLLL == c370480EXr.LIZLLL && this.LJ == c370480EXr.LJ) {
            return true;
        }
        return false;
    }

    public C370480EXr(String id, String path, String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = id;
        this.LIZIZ = path;
        this.LIZJ = name;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
