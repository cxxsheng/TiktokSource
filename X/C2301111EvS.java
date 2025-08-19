package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301111EvS {
    public final Effect LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301111EvS) {
            return CheckNpe.checkEqual(((C2301111EvS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StaticTextTemplateEffectCache:%s,%s,%s,%s", LIZ());
    }

    public C2301111EvS(Effect effect, String dependString, List<String> resId, List<String> resPath) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.LIZ = effect;
        this.LIZIZ = dependString;
        this.LIZJ = resId;
        this.LIZLLL = resPath;
    }
}
