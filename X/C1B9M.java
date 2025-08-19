package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.PresenterAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9M, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9M {
    public final PresenterAction LIZ;
    public final Function0<AbstractC2204171B8i> LIZIZ;
    public final Set<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B9M) {
            return CheckNpe.checkEqual(((C1B9M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardPresenterOperator:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1B9M(PresenterAction action, Function0<? extends AbstractC2204171B8i> presenter, Set<String> supportType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(supportType, "supportType");
        this.LIZ = action;
        this.LIZIZ = presenter;
        this.LIZJ = supportType;
    }
}
