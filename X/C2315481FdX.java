package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315481FdX {
    public final C2314871FcY LIZ;
    public final ModelInfo LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2315481FdX) {
            return CheckNpe.checkEqual(((C2315481FdX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ModelInfoCache:%s,%s", LIZ());
    }

    public C2315481FdX(C2314871FcY localModelInfo, ModelInfo serverModelInfo) {
        Intrinsics.checkNotNullParameter(localModelInfo, "localModelInfo");
        Intrinsics.checkNotNullParameter(serverModelInfo, "serverModelInfo");
        this.LIZ = localModelInfo;
        this.LIZIZ = serverModelInfo;
    }
}
