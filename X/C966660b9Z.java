package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966660b9Z {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C966660b9Z) {
            return CheckNpe.checkEqual(((C966660b9Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameSwitch:%s,%s", LIZ());
    }

    public C966660b9Z(List<String> allowList, List<String> blockList) {
        Intrinsics.checkNotNullParameter(allowList, "allowList");
        Intrinsics.checkNotNullParameter(blockList, "blockList");
        this.LIZ = allowList;
        this.LIZIZ = blockList;
    }
}
