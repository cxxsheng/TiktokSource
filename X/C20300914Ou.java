package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300914Ou {
    public final C2285291EQi LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300914Ou) {
            return CheckNpe.checkEqual(((C20300914Ou) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConcatAdapterController$WrapperAndLocalPosition:%s,%s", LIZ());
    }

    public C20300914Ou(C2285291EQi wrapper, int i) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.LIZ = wrapper;
        this.LIZIZ = i;
    }
}
