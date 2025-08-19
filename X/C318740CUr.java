package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318740CUr {
    public final String LIZ;
    public final C0CV6 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318740CUr)) {
            return false;
        }
        C318740CUr c318740CUr = (C318740CUr) obj;
        return Intrinsics.areEqual(this.LIZ, c318740CUr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318740CUr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0CV6 c0cv6 = this.LIZIZ;
        return iHashCode + (c0cv6 != null ? c0cv6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecificationNode(information=");
        sb.append(this.LIZ);
        sb.append(", picture=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318740CUr() {
        this(null, null);
    }

    public C318740CUr(String str, C0CV6 c0cv6) {
        this.LIZ = str;
        this.LIZIZ = c0cv6;
    }
}
