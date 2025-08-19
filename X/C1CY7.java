package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CY7, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CY7 {
    public final List<Aweme> LIZ;
    public final InterfaceC2384161IEp LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CY7) {
            return CheckNpe.checkEqual(((C1CY7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadPackResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1CY7(List<? extends Aweme> data, InterfaceC2384161IEp packState) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(packState, "packState");
        this.LIZ = data;
        this.LIZIZ = packState;
    }
}
