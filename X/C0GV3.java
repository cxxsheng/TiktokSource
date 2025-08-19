package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GV3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GV3 extends C0GV4 {
    public final Effect LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArtStyleEffectWrapper$ArtStyleEffect:%s", this.LIZ);
    }

    public C0GV3(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GV3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0GV3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
