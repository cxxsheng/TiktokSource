package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932770aGu {
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public C932770aGu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932770aGu)) {
            return false;
        }
        C932770aGu c932770aGu = (C932770aGu) obj;
        return this.LIZ == c932770aGu.LIZ && this.LIZIZ == c932770aGu.LIZIZ && this.LIZJ == c932770aGu.LIZJ && Intrinsics.areEqual(this.LIZLLL, c932770aGu.LIZLLL) && this.LJ == c932770aGu.LJ && this.LJFF == c932770aGu.LJFF;
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LIZLLL;
        return ((((i + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadFactors(strategyType=");
        sb.append(this.LIZ);
        sb.append(", isFirstRequest=");
        sb.append(this.LIZIZ);
        sb.append(", isTabAttach=");
        sb.append(this.LIZJ);
        sb.append(", firstFramed=");
        sb.append(this.LIZLLL);
        sb.append(", requestSuppressed=");
        sb.append(this.LJ);
        sb.append(", dataDispatchSuppressed=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C932770aGu(int i) {
        this.LIZ = 0;
        this.LIZIZ = true;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = false;
        this.LJFF = false;
    }
}
