package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B7C, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7C {
    public final List<Aweme> LIZ;
    public final C1B7E LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B7C) {
            return CheckNpe.checkEqual(((C1B7C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1B7C(List<? extends Aweme> data, C1B7E packState) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(packState, "packState");
        this.LIZ = data;
        this.LIZIZ = packState;
    }
}
