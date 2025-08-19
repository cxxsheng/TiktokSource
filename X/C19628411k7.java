package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19628411k7 implements InterfaceC19626311jm {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19628411k7)) {
            return false;
        }
        C19628411k7 c19628411k7 = (C19628411k7) obj;
        return this.LIZ == c19628411k7.LIZ && Intrinsics.areEqual(this.LIZIZ, c19628411k7.LIZIZ) && this.LIZJ == c19628411k7.LIZJ && this.LIZLLL == c19628411k7.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadQualificationPcState(showLoading=");
        sb.append(this.LIZ);
        sb.append(", planId=");
        sb.append(this.LIZIZ);
        sb.append(", reservedStatus=");
        sb.append(this.LIZJ);
        sb.append(", isQualified=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19628411k7() {
        this(false, "", 0, false);
    }

    public C19628411k7(boolean z, String str, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = z2;
    }

    public static C19628411k7 LIZJ(C19628411k7 c19628411k7, String str, int i, boolean z, int i2) {
        boolean z2;
        if ((i2 & 1) != 0) {
            z2 = c19628411k7.LIZ;
        } else {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            str = c19628411k7.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i = c19628411k7.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z = c19628411k7.LIZLLL;
        }
        c19628411k7.getClass();
        return new C19628411k7(z2, str, i, z);
    }
}
