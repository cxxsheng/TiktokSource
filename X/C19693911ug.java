package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19693911ug {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19693911ug) {
            return CheckNpe.checkEqual(((C19693911ug) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeamPlayTrackCommonParams:%s,%s,%s", LIZ());
    }

    public C19693911ug(String promoteGameId, String anchorId, String roomId) {
        Intrinsics.checkNotNullParameter(promoteGameId, "promoteGameId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = promoteGameId;
        this.LIZIZ = anchorId;
        this.LIZJ = roomId;
    }
}
