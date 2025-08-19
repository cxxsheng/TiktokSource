package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642700P2r {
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
        if (obj instanceof C642700P2r) {
            return CheckNpe.checkEqual(((C642700P2r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubRoomExtInfo:%s,%s,%s", LIZ());
    }

    public C642700P2r(String token, String channelID, String interactID) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(channelID, "channelID");
        Intrinsics.checkNotNullParameter(interactID, "interactID");
        this.LIZ = token;
        this.LIZIZ = channelID;
        this.LIZJ = interactID;
    }
}
