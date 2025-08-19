package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016007oJ {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2016007oJ) {
            return CheckNpe.checkEqual(((C2016007oJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelGuideVerifyResult:%s,%s", LIZ());
    }

    public C2016007oJ(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = z;
        this.LIZIZ = message;
    }
}
