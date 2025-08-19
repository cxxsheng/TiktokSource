package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459440nyN {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1459440nyN) {
            return CheckNpe.checkEqual(((C1459440nyN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportPicUploader$ViolateBlackData:%s,%s", LIZ());
    }

    public C1459440nyN(String reason, String gameCategory) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        this.LIZ = reason;
        this.LIZIZ = gameCategory;
    }
}
