package X;

import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Es0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382250Es0 {
    public final String LIZ;
    public final CloseFriendRelationStatus LIZIZ;
    public final CloseFriendRelationStatus LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C382250Es0) {
            return CheckNpe.checkEqual(((C382250Es0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationChangeItem:%s,%s,%s", LIZ());
    }

    public C382250Es0(String uid, CloseFriendRelationStatus from, CloseFriendRelationStatus to) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = uid;
        this.LIZIZ = from;
        this.LIZJ = to;
    }
}
