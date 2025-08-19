package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2261908ms {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2261908ms)) {
            return false;
        }
        C2261908ms c2261908ms = (C2261908ms) obj;
        return Intrinsics.areEqual(this.LIZ, c2261908ms.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2261908ms.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstructBoardVO(schema=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2261908ms(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
