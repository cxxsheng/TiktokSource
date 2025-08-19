package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644130P8e {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C644130P8e) {
            return CheckNpe.checkEqual(((C644130P8e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RtcAudioInfo:%s,%s,%s", LIZ());
    }

    public C644130P8e(String rtcUserId, int i, int i2) {
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        this.LIZ = rtcUserId;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
