package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866330yYe {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ = false;
    public final boolean LIZLLL = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1866330yYe)) {
            return false;
        }
        C1866330yYe c1866330yYe = (C1866330yYe) obj;
        return Intrinsics.areEqual(this.LIZ, c1866330yYe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1866330yYe.LIZIZ) && this.LIZJ == c1866330yYe.LIZJ && this.LIZLLL == c1866330yYe.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabChangedEvent(toFragmentTag=");
        sb.append(this.LIZ);
        sb.append(", lastFragmentTag=");
        sb.append(this.LIZIZ);
        sb.append(", isForcedRefreshView=");
        sb.append(this.LIZJ);
        sb.append(", isInit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1866330yYe(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
