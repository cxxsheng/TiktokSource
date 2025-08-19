package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21621519co {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21621519co) {
            return CheckNpe.checkEqual(((C21621519co) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowLogParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C21621519co(String enterFrom, String enterMethod, String formatChatId, String previousEnterFrom, String previousEnterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(formatChatId, "formatChatId");
        Intrinsics.checkNotNullParameter(previousEnterFrom, "previousEnterFrom");
        Intrinsics.checkNotNullParameter(previousEnterMethod, "previousEnterMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = formatChatId;
        this.LIZLLL = previousEnterFrom;
        this.LJ = previousEnterMethod;
    }
}
