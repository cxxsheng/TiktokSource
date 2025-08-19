package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423680Gcd extends AbstractC423750Gck {
    public final Effect LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AITemplateItem$AITemplateEffect:%s", this.LIZ);
    }

    public C423680Gcd(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C423680Gcd)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C423680Gcd) obj).LIZ}, new Object[]{this.LIZ});
    }
}
