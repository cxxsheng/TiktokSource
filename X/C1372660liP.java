package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0liP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372660liP {
    public final Effect LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1372660liP) {
            return CheckNpe.checkEqual(((C1372660liP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextTemplateEffect:%s,%s,%s,%s,%s", LIZ());
    }

    public C1372660liP(Effect effect, String dependString, List<String> resId, List<String> resPath, String defaultString) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        Intrinsics.checkNotNullParameter(defaultString, "defaultString");
        this.LIZ = effect;
        this.LIZIZ = dependString;
        this.LIZJ = resId;
        this.LIZLLL = resPath;
        this.LJ = defaultString;
    }
}
