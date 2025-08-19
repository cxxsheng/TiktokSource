package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376440loV extends AbstractC1376490loa {
    public final List<Effect> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceEffectResult$Success:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1376440loV(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.LIZ = effects;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376440loV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1376440loV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
