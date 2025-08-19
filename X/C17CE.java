package X;

import com.bytedance.android.livesdk.link.model.IEffectInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CE, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CE {
    public final boolean LIZ;
    public final IEffectInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17CE) {
            return CheckNpe.checkEqual(((C17CE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IRealEffectInfo:%s,%s", LIZ());
    }

    public C17CE(boolean z, IEffectInfo effectInfo) {
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        this.LIZ = z;
        this.LIZIZ = effectInfo;
    }
}
