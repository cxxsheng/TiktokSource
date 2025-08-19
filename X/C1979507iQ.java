package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07iQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1979507iQ {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1979507iQ)) {
            return false;
        }
        C1979507iQ c1979507iQ = (C1979507iQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1979507iQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1979507iQ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterMallEvent(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1979507iQ() {
        this(null, null);
    }

    public C1979507iQ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
