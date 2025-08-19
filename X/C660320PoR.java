package X;

import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660320PoR extends AbstractC660220PoH {
    public final TuningEffectItem LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoloKtvEditAction$ChooseTuningEffect:%s", this.LIZ);
    }

    public C660320PoR(TuningEffectItem tuningEffectItem) {
        Intrinsics.checkNotNullParameter(tuningEffectItem, "tuningEffectItem");
        this.LIZ = tuningEffectItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C660320PoR)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C660320PoR) obj).LIZ}, new Object[]{this.LIZ});
    }
}
