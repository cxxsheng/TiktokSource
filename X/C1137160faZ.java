package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137160faZ {
    public final Context LIZ;
    public final C0IVK LIZIZ;
    public final C1137220faf LIZJ;
    public final C1137140faX LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1137160faZ) {
            return CheckNpe.checkEqual(((C1137160faZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyBirdInitConfig:%s,%s,%s,%s", LIZ());
    }

    public C1137160faZ(Context context, C0IVK hostBaseInfo, C1137220faf commonAbilities, C1137140faX atomicServices) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostBaseInfo, "hostBaseInfo");
        Intrinsics.checkNotNullParameter(commonAbilities, "commonAbilities");
        Intrinsics.checkNotNullParameter(atomicServices, "atomicServices");
        this.LIZ = context;
        this.LIZIZ = hostBaseInfo;
        this.LIZJ = commonAbilities;
        this.LIZLLL = atomicServices;
    }
}
