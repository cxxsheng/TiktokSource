package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966670b9a {
    public final boolean LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966670b9a) {
            return CheckNpe.checkEqual(((C966670b9a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameSwitch:%s,%s,%s", LIZ());
    }

    public C966670b9a(boolean z, List<String> allowList, List<String> blockList) {
        Intrinsics.checkNotNullParameter(allowList, "allowList");
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        this.LIZ = z;
        this.LIZIZ = allowList;
        this.LIZJ = blockList;
    }
}
