package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419160GOx {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419160GOx)) {
            return false;
        }
        C419160GOx c419160GOx = (C419160GOx) obj;
        return Intrinsics.areEqual(this.LIZ, c419160GOx.LIZ) && this.LIZIZ == c419160GOx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c419160GOx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c419160GOx.LIZLLL) && this.LJ == c419160GOx.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIProfilePortraitMob(previousPage=");
        sb.append(this.LIZ);
        sb.append(", enterTime=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", from=");
        sb.append(this.LIZLLL);
        sb.append(", noLookCnt=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C419160GOx() {
        this(0, System.currentTimeMillis(), "", null, "");
    }

    public C419160GOx(int i, long j, String previousPage, String str, String from) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = previousPage;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = from;
        this.LJ = i;
    }
}
