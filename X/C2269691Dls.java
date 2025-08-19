package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269691Dls extends AbstractC2269701Dlt {
    public final String LIZ;
    public final C348501Gu LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2269691Dls) {
            return CheckNpe.checkEqual(((C2269691Dls) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MotivateState$SendSyncMessage:%s,%s", LIZ());
    }

    public C2269691Dls(C348501Gu value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = "syncRewardCounterState";
        this.LIZIZ = value;
    }
}
