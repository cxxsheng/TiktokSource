package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aa7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269240Aa7 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269240Aa7)) {
            return false;
        }
        C269240Aa7 c269240Aa7 = (C269240Aa7) obj;
        return Intrinsics.areEqual(this.LIZ, c269240Aa7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269240Aa7.LIZIZ) && this.LIZJ == c269240Aa7.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", p=");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C269240Aa7(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
