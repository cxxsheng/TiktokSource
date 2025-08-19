package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194847114w {
    public final String LIZ;
    public final C1554630qRu LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194847114w)) {
            return false;
        }
        C194847114w c194847114w = (C194847114w) obj;
        return Intrinsics.areEqual(this.LIZ, c194847114w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c194847114w.LIZIZ) && this.LIZJ == c194847114w.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1554630qRu c1554630qRu = this.LIZIZ;
        return ((iHashCode + (c1554630qRu != null ? c1554630qRu.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ESCPreRenderInfo(url=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", isPreRenderEnabled=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C194847114w() {
        this(null, null, false);
    }

    public C194847114w(String str, C1554630qRu c1554630qRu, boolean z) {
        this.LIZ = str;
        this.LIZIZ = c1554630qRu;
        this.LIZJ = z;
    }
}
