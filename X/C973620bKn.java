package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973620bKn {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973620bKn)) {
            return false;
        }
        C973620bKn c973620bKn = (C973620bKn) obj;
        return Intrinsics.areEqual(this.LIZ, c973620bKn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973620bKn.LIZIZ) && this.LIZJ == c973620bKn.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestExtraParams(previousEnterFrom=");
        sb.append(this.LIZ);
        sb.append(", genLastActionInfo=");
        sb.append(this.LIZIZ);
        sb.append(", dataListCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973620bKn() {
        this(null, "[]", 0);
    }

    public C973620bKn(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
