package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PS7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PS7 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PS7) {
            return CheckNpe.checkEqual(((C0PS7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackPredicateContent:%s,%s", LIZ());
    }

    public C0PS7(String predicateMusicName, String predicateMusicSinger) {
        Intrinsics.checkNotNullParameter(predicateMusicName, "predicateMusicName");
        Intrinsics.checkNotNullParameter(predicateMusicSinger, "predicateMusicSinger");
        this.LIZ = predicateMusicName;
        this.LIZIZ = predicateMusicSinger;
    }
}
