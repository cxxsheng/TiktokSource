package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591660N2j {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C591660N2j) {
            return CheckNpe.checkEqual(((C591660N2j) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckLiveData:%s,%s,%s", LIZ());
    }

    public C591660N2j(String roomId, String uid, int i) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = roomId;
        this.LIZIZ = uid;
        this.LIZJ = i;
    }
}
