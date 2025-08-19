package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745150T4s {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public volatile boolean LIZLLL;
    public C0TXA LJ;
    public Long LJFF;

    public C745150T4s() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C745150T4s)) {
            return false;
        }
        C745150T4s c745150T4s = (C745150T4s) obj;
        return this.LIZ == c745150T4s.LIZ && this.LIZIZ == c745150T4s.LIZIZ && this.LIZJ == c745150T4s.LIZJ && this.LIZLLL == c745150T4s.LIZLLL && Intrinsics.areEqual(this.LJ, c745150T4s.LJ) && Intrinsics.areEqual(this.LJFF, c745150T4s.LJFF);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C0TXA c0txa = this.LJ;
        int iHashCode = (i + (c0txa == null ? 0 : c0txa.hashCode())) * 31;
        Long l = this.LJFF;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicPublisherNetInfo(compileLevel=");
        sb.append(this.LIZ);
        sb.append(", bigFileUploadMode=");
        sb.append(this.LIZIZ);
        sb.append(", isSerialCompileAndUpload=");
        sb.append(this.LIZJ);
        sb.append(", isVEDirectlyUpload=");
        sb.append(this.LIZLLL);
        sb.append(", veDirectlyUploadParams=");
        sb.append(this.LJ);
        sb.append(", sourceFileSizeKb=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public C745150T4s(int i) {
        this.LIZ = -1;
        this.LIZIZ = 1000;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = null;
    }
}
