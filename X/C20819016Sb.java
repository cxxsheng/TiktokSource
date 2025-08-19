package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20819016Sb {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20819016Sb)) {
            return false;
        }
        C20819016Sb c20819016Sb = (C20819016Sb) obj;
        return Intrinsics.areEqual(this.LIZ, c20819016Sb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20819016Sb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20819016Sb.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleEntity(text=");
        sb.append(this.LIZ);
        sb.append(", linkText=");
        sb.append(this.LIZIZ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20819016Sb() {
        this(null, null, null);
    }

    public C20819016Sb(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
