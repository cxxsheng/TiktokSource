package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0M, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0M {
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
        if (obj instanceof C0F0M) {
            return CheckNpe.checkEqual(((C0F0M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NormalOperationCardInfo$BottomConfig:%s,%s,%s", LIZ());
    }

    public C0F0M() {
        this("", "", "");
    }

    public C0F0M(String avatarUrl, String anchorName, String roomDesc) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(anchorName, "anchorName");
        Intrinsics.checkNotNullParameter(roomDesc, "roomDesc");
        this.LIZ = avatarUrl;
        this.LIZIZ = anchorName;
        this.LIZJ = roomDesc;
    }
}
