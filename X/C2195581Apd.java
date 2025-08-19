package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Apd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195581Apd {
    public static final C2195581Apd LJFF = new C2195581Apd(-1, -1, null, false, "INVALIDATE_DATA_SOURCE");
    public static final C2195581Apd LJI = new C2195581Apd(-2, -2, null, false, "UNKNOWN");
    public static final C2195581Apd LJII = new C2195581Apd(-84780001, -84780001, null, false, "LUNA_PLAYER_INFO_INVALID");
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2195581Apd)) {
            return false;
        }
        C2195581Apd c2195581Apd = (C2195581Apd) obj;
        return this.LIZ == c2195581Apd.LIZ && this.LIZIZ == c2195581Apd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2195581Apd.LIZJ) && this.LIZLLL == c2195581Apd.LIZLLL && Intrinsics.areEqual(this.LJ, c2195581Apd.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Object obj = this.LJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCode(playErrorCode=");
        sb.append(this.LIZ);
        sb.append(", playInnerCode=");
        sb.append(this.LIZIZ);
        sb.append(", msg='");
        sb.append(this.LIZJ);
        sb.append("', networkError=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2195581Apd(int i, int i2, Object obj, boolean z, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = msg;
        this.LIZLLL = z;
        this.LJ = obj;
    }
}
