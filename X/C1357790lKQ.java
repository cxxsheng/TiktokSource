package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357790lKQ<KEY, RESULT, INFO> {
    public final KEY LIZ;
    public final RESULT LIZIZ;
    public final boolean LIZJ;
    public final INFO LIZLLL;
    public final Long LJ;
    public final Exception LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1357790lKQ)) {
            return false;
        }
        C1357790lKQ c1357790lKQ = (C1357790lKQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1357790lKQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1357790lKQ.LIZIZ) && this.LIZJ == c1357790lKQ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1357790lKQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1357790lKQ.LJ) && Intrinsics.areEqual(this.LJFF, c1357790lKQ.LJFF);
    }

    public final int hashCode() {
        KEY key = this.LIZ;
        int iHashCode = (key == null ? 0 : key.hashCode()) * 31;
        RESULT result = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (result == null ? 0 : result.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        INFO info = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (info == null ? 0 : info.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Exception exc = this.LJFF;
        return iHashCode4 + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExecuteResult(key=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", cached=");
        sb.append(this.LIZJ);
        sb.append(", info=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", exception=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1357790lKQ(KEY key, RESULT result, boolean z, INFO info, Long l, Exception exc) {
        this.LIZ = key;
        this.LIZIZ = result;
        this.LIZJ = z;
        this.LIZLLL = info;
        this.LJ = l;
        this.LJFF = exc;
    }
}
