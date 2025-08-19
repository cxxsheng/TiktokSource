package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19340310ek {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19340310ek) {
            return CheckNpe.checkEqual(((C19340310ek) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemarkNameRequestModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C19340310ek(int i, String str, String str2, String str3, String str4) {
        this(str, str2, str3, "", str4, i);
    }

    public C19340310ek(String remarkName, String userId, String secUid, String from, String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = remarkName;
        this.LIZIZ = userId;
        this.LIZJ = secUid;
        this.LIZLLL = from;
        this.LJ = enterFrom;
        this.LJFF = i;
    }
}
