package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500630p2o {
    public final C1500640p2p LIZ;
    public final C1GRO LIZIZ;
    public final C1GRO LIZJ;
    public final C1303270juU LIZLLL;

    public C1500630p2o() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1500630p2o) {
            return CheckNpe.checkEqual(((C1500630p2o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveHybridContext$ContextHolder:%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1500630p2o(int i) {
        this(new C1500640p2p(), new C1GRO(), new C1GRO(), new C1303270juU());
    }

    public C1500630p2o(C1500640p2p appContext, C1GRO userContext, C1GRO saasUserContext, C1303270juU miraContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(saasUserContext, "saasUserContext");
        Intrinsics.checkNotNullParameter(miraContext, "miraContext");
        this.LIZ = appContext;
        this.LIZIZ = userContext;
        this.LIZJ = saasUserContext;
        this.LIZLLL = miraContext;
    }
}
