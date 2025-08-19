package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170717mI {
    public final int LIZ;
    public final String LIZIZ;
    public final C21170817mJ LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21170717mI)) {
            return false;
        }
        C21170717mI c21170717mI = (C21170717mI) obj;
        return this.LIZ == c21170717mI.LIZ && Intrinsics.areEqual(this.LIZIZ, c21170717mI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21170717mI.LIZJ) && this.LIZLLL == c21170717mI.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C21170817mJ c21170817mJ = this.LIZJ;
        return ((iHashCode + (c21170817mJ == null ? 0 : c21170817mJ.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayResult(statusCode=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", isNoPasswordPay=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21170717mI(String str) {
        this(-60001, str, null, false);
    }

    public C21170717mI(int i, String message, C21170817mJ c21170817mJ, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = message;
        this.LIZJ = c21170817mJ;
        this.LIZLLL = z;
    }
}
