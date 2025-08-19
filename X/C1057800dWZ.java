package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057800dWZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1057800dWZ) {
            return CheckNpe.checkEqual(((C1057800dWZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentTabMobShowParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1057800dWZ(String enterFrom, String groupId, String authorId, int i, String tabName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = enterFrom;
        this.LIZIZ = groupId;
        this.LIZJ = authorId;
        this.LIZLLL = i;
        this.LJ = tabName;
    }
}
