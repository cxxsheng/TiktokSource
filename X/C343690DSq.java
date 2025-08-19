package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343690DSq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C343690DSq() {
        String str = null;
        this(str, str, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C343690DSq)) {
            return false;
        }
        C343690DSq c343690DSq = (C343690DSq) obj;
        return Intrinsics.areEqual(this.LIZ, c343690DSq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c343690DSq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c343690DSq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c343690DSq.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchData(word=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", imprId=");
        sb.append(this.LIZJ);
        sb.append(", reason=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C343690DSq(String str, String str2, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, null, null);
    }

    public C343690DSq(String word, String id, String str, String str2) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = word;
        this.LIZIZ = id;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
