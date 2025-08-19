package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Du3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358040Du3 {
    public final C358000Dtz LIZ;
    public final C358020Du1 LIZIZ;
    public final C358010Du0 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C358040Du3) {
            return CheckNpe.checkEqual(((C358040Du3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECNetDetailInfo:%s,%s,%s", LIZ());
    }

    public C358040Du3(C358000Dtz duration, C358020Du1 timeStamp, C358010Du0 dimension) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        this.LIZ = duration;
        this.LIZIZ = timeStamp;
        this.LIZJ = dimension;
    }
}
