package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11II, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11II {
    public final String LIZ;
    public final String LIZIZ;
    public final C11I5 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11II)) {
            return false;
        }
        C11II c11ii = (C11II) obj;
        return Intrinsics.areEqual(this.LIZ, c11ii.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11ii.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateBalanceRequest(entrance=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11II(String entrance, String str) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.LIZ = entrance;
        this.LIZIZ = str;
        this.LIZJ = new C11I5();
    }
}
