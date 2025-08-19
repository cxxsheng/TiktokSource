package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371490lgW {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371490lgW)) {
            return false;
        }
        C1371490lgW c1371490lgW = (C1371490lgW) obj;
        return Intrinsics.areEqual(this.LIZ, c1371490lgW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1371490lgW.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect(effectId=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1371490lgW(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
