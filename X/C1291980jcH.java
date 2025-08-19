package X;

import com.bytedance.frameworks.baselib.netx.weaknet.NetworkLevelType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291980jcH {
    public final NetworkLevelType LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1291980jcH) {
            return CheckNpe.checkEqual(((C1291980jcH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkLevel:%s,%s", LIZ());
    }

    public C1291980jcH(NetworkLevelType levelType, int i) {
        Intrinsics.checkNotNullParameter(levelType, "levelType");
        this.LIZ = levelType;
        this.LIZIZ = i;
    }
}
