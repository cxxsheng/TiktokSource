package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HE {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11HE)) {
            return false;
        }
        C11HE c11he = (C11HE) obj;
        return Intrinsics.areEqual(this.LIZ, c11he.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11he.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGoodsLynxData(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", lynxInitDataStr=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11HE() {
        this("", "");
    }

    public C11HE(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
