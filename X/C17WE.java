package X;

import com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17WE, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17WE {
    public final ILiveplaysHonorInfo LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17WE) {
            return CheckNpe.checkEqual(((C17WE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameHonorEffectWidget$HonorInfoWrapper:%s,%s", LIZ());
    }

    public C17WE(ILiveplaysHonorInfo info, long j) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
        this.LIZIZ = j;
    }
}
