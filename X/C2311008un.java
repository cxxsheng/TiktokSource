package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2311008un {
    public final int LIZ;
    public final String LIZIZ;
    public final C2311108uo LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2311008un)) {
            return false;
        }
        C2311008un c2311008un = (C2311008un) obj;
        return this.LIZ == c2311008un.LIZ && Intrinsics.areEqual(this.LIZIZ, c2311008un.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2311008un.LIZJ) && this.LIZLLL == c2311008un.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C2311108uo c2311108uo = this.LIZJ;
        return ((iHashCode + (c2311108uo != null ? c2311108uo.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkipTipRequest(priority=");
        sb.append(this.LIZ);
        sb.append(", tipDesc=");
        sb.append(this.LIZIZ);
        sb.append(", actionInfo=");
        sb.append(this.LIZJ);
        sb.append(", autoDisappear=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2311008un(int i, String str) {
        this(i, str, null, true);
    }

    public C2311008un(int i, String str, C2311108uo c2311108uo, boolean z) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c2311108uo;
        this.LIZLLL = z;
    }
}
