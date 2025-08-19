package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709520Rlb {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public C709520Rlb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C709520Rlb)) {
            return false;
        }
        C709520Rlb c709520Rlb = (C709520Rlb) obj;
        return Intrinsics.areEqual(this.LIZ, c709520Rlb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c709520Rlb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c709520Rlb.LIZJ) && this.LIZLLL == c709520Rlb.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendFrameEnterFromConfig(contentType=");
        sb.append(this.LIZ);
        sb.append(", contentSource=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", awemeType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C709520Rlb(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = -1;
    }
}
