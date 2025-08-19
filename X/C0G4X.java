package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4X, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4X {
    public final Effect LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0G4X) {
            return CheckNpe.checkEqual(((C0G4X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FavoriteModifyFetcherRequest:%s,%s", LIZ());
    }

    public C0G4X(Effect favorite, boolean z) {
        Intrinsics.checkNotNullParameter(favorite, "favorite");
        this.LIZ = favorite;
        this.LIZIZ = z;
    }
}
