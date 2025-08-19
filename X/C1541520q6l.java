package X;

import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541520q6l {
    public final SifLoaderBuilder LIZ;
    public final AbstractC1544910qCE LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1541520q6l)) {
            return false;
        }
        C1541520q6l c1541520q6l = (C1541520q6l) obj;
        return Intrinsics.areEqual(this.LIZ, c1541520q6l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1541520q6l.LIZIZ);
    }

    public final int hashCode() {
        SifLoaderBuilder sifLoaderBuilder = this.LIZ;
        int iHashCode = (sifLoaderBuilder == null ? 0 : sifLoaderBuilder.hashCode()) * 31;
        AbstractC1544910qCE abstractC1544910qCE = this.LIZIZ;
        return iHashCode + (abstractC1544910qCE != null ? abstractC1544910qCE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifActivityLoaderBundle(sifLoaderBuilder=");
        sb.append(this.LIZ);
        sb.append(", containerActivityStrategy=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1541520q6l() {
        this(null, null);
    }

    public C1541520q6l(SifLoaderBuilder sifLoaderBuilder, AbstractC1544910qCE abstractC1544910qCE) {
        this.LIZ = sifLoaderBuilder;
        this.LIZIZ = abstractC1544910qCE;
    }
}
