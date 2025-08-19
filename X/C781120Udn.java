package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781120Udn {
    public final boolean LIZ;
    public final Pair<Integer, User> LIZIZ;
    public final Pair<Integer, User> LIZJ;
    public final boolean LIZLLL;

    public C781120Udn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781120Udn)) {
            return false;
        }
        C781120Udn c781120Udn = (C781120Udn) obj;
        return this.LIZ == c781120Udn.LIZ && Intrinsics.areEqual(this.LIZIZ, c781120Udn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781120Udn.LIZJ) && this.LIZLLL == c781120Udn.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Pair<Integer, User> pair = this.LIZIZ;
        int iHashCode = (i + (pair == null ? 0 : pair.hashCode())) * 31;
        Pair<Integer, User> pair2 = this.LIZJ;
        return ((iHashCode + (pair2 != null ? pair2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordUser(recordUserVisit=");
        sb.append(this.LIZ);
        sb.append(", visitUser=");
        sb.append(this.LIZIZ);
        sb.append(", removeVisitUser=");
        sb.append(this.LIZJ);
        sb.append(", isRemove=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C781120Udn(int i) {
        this(false, null, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C781120Udn(boolean z, Pair<Integer, ? extends User> pair, Pair<Integer, ? extends User> pair2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = pair;
        this.LIZJ = pair2;
        this.LIZLLL = z2;
    }

    public static C781120Udn LIZ(C781120Udn c781120Udn, boolean z, Pair pair, Pair pair2, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c781120Udn.LIZ;
        }
        if ((i & 2) != 0) {
            pair = c781120Udn.LIZIZ;
        }
        if ((i & 4) != 0) {
            pair2 = c781120Udn.LIZJ;
        }
        if ((i & 8) != 0) {
            z2 = c781120Udn.LIZLLL;
        }
        c781120Udn.getClass();
        return new C781120Udn(z, pair, pair2, z2);
    }
}
