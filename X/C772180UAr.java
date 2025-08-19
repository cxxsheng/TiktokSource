package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772180UAr {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772180UAr)) {
            return false;
        }
        C772180UAr c772180UAr = (C772180UAr) obj;
        return this.LIZ == c772180UAr.LIZ && Intrinsics.areEqual(this.LIZIZ, c772180UAr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c772180UAr.LIZJ) && this.LIZLLL == c772180UAr.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideEntranceUpdateEvent(show=");
        sb.append(this.LIZ);
        sb.append(", entranceName=");
        sb.append(this.LIZIZ);
        sb.append(", entranceIcon=");
        sb.append(this.LIZJ);
        sb.append(", forceUpdate=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C772180UAr(boolean z, String str, String str2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z2;
    }
}
