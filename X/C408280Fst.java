package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408280Fst {
    public final int LIZ;
    public final int LIZIZ;
    public final Function1<Effect, Boolean> LIZJ;
    public final boolean LIZLLL;

    public C408280Fst() {
        this(0, null, false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408280Fst) {
            return CheckNpe.checkEqual(((C408280Fst) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CategoryExtStickerFetcherConfig:%s,%s,%s,%s", LIZ());
    }

    public C408280Fst(int i, Function1 filterSpecialEffect, boolean z, int i2) {
        int i3;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 2) != 0) {
            i3 = 5;
        } else {
            i3 = 0;
        }
        filterSpecialEffect = (i2 & 4) != 0 ? AFLambdaS362S0000000_9.get$arr$(620) : filterSpecialEffect;
        z = (i2 & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(filterSpecialEffect, "filterSpecialEffect");
        this.LIZ = i;
        this.LIZIZ = i3;
        this.LIZJ = filterSpecialEffect;
        this.LIZLLL = z;
    }
}
