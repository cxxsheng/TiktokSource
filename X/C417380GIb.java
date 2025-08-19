package X;

import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417380GIb {
    public final UnifyLoadingTimeConsumingModel LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C417380GIb() {
        boolean z = false;
        this((UnifyLoadingTimeConsumingModel) null, z, z, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C417380GIb) {
            return CheckNpe.checkEqual(((C417380GIb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyLoadingQueryConfig:%s,%s,%s,%s", LIZ());
    }

    public C417380GIb(UnifyLoadingTimeConsumingModel model, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }

    public /* synthetic */ C417380GIb(UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel, boolean z, boolean z2, int i) {
        this((i & 1) != 0 ? new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false) : unifyLoadingTimeConsumingModel, (i & 2) != 0 ? true : z, (i & 4) == 0 ? z2 : true, false);
    }
}
