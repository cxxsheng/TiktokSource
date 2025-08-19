package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19UB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UB {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public C19UB() {
        this(31, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19UB)) {
            return false;
        }
        C19UB c19ub = (C19UB) obj;
        return Intrinsics.areEqual(this.LIZ, c19ub.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19ub.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19ub.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19ub.LIZLLL) && this.LJ == c19ub.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SquareInnerDislikeEvent(eventType=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", dislikeType=");
        sb.append(this.LIZLLL);
        sb.append(", buttonType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19UB(int i, Aweme aweme) {
        String str;
        String str2;
        int i2;
        Aweme aweme2 = aweme;
        if ((i & 1) != 0) {
            str = "";
        } else {
            str = null;
        }
        aweme2 = (i & 2) != 0 ? null : aweme2;
        if ((i & 4) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        String str3 = (i & 8) == 0 ? null : "";
        if ((i & 16) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(i2, aweme2, str, str2, str3);
    }

    public C19UB(int i, Aweme aweme, String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = aweme;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i;
    }
}
