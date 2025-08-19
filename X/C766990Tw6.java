package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766990Tw6 {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C766990Tw6) {
            return CheckNpe.checkEqual(((C766990Tw6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NLETrackMsg:%s,%s", LIZ());
    }

    public /* synthetic */ C766990Tw6() {
        this(true, "");
    }

    public C766990Tw6(boolean z, String trackName) {
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        this.LIZ = z;
        this.LIZIZ = trackName;
    }
}
