package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Laq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549970Laq {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C549970Laq)) {
            return false;
        }
        C549970Laq c549970Laq = (C549970Laq) obj;
        return Intrinsics.areEqual(this.LIZ, c549970Laq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c549970Laq.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendsMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C549970Laq() {
        this(null, null);
    }

    public C549970Laq(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
