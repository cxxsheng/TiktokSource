package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AY {

    @SerializedName("formula")
    public final String LIZ;

    @SerializedName("param_prefix")
    public final String LIZIZ;

    @SerializedName("param_suffix")
    public final String LIZJ;

    @SerializedName("version")
    public final long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02AY) {
            return CheckNpe.checkEqual(((C02AY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SceneFormulaConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public C02AY() {
        this("", "@{", "}", 1L);
    }

    public C02AY(String formula, String paramPrefix, String paramSuffix, long j) {
        Intrinsics.checkNotNullParameter(formula, "formula");
        Intrinsics.checkNotNullParameter(paramPrefix, "paramPrefix");
        Intrinsics.checkNotNullParameter(paramSuffix, "paramSuffix");
        this.LIZ = formula;
        this.LIZIZ = paramPrefix;
        this.LIZJ = paramSuffix;
        this.LIZLLL = j;
    }
}
