package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368260lbJ {
    public final List<C1368780lc9> LIZ;
    public final List<Pair<EffectCategoryResponse, List<C1368780lc9>>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368260lbJ) {
            return CheckNpe.checkEqual(((C1368260lbJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterData:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1368260lbJ(List<C1368780lc9> filters, List<? extends Pair<? extends EffectCategoryResponse, ? extends List<C1368780lc9>>> filterTable) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(filterTable, "filterTable");
        this.LIZ = filters;
        this.LIZIZ = filterTable;
    }
}
