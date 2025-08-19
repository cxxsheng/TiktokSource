package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779510UbC {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779510UbC)) {
            return false;
        }
        C779510UbC c779510UbC = (C779510UbC) obj;
        return Intrinsics.areEqual(this.LIZ, c779510UbC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779510UbC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpLocateData(covImageUri=");
        sb.append(this.LIZ);
        sb.append(", fractionListenerId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779510UbC() {
        this(null, null);
    }

    public C779510UbC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
