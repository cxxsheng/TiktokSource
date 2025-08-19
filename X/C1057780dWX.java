package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057780dWX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1057780dWX) {
            return CheckNpe.checkEqual(((C1057780dWX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentTabMobClickParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1057780dWX(String enterFrom, String enterMethod, String groupId, String authorId, int i, String fromTabName, String toTabName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(fromTabName, "fromTabName");
        Intrinsics.checkNotNullParameter(toTabName, "toTabName");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = groupId;
        this.LIZLLL = authorId;
        this.LJ = i;
        this.LJFF = fromTabName;
        this.LJI = toTabName;
    }
}
