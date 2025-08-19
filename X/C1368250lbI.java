package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368250lbI {
    public final List<FilterBean> LIZ;
    public final List<EffectCategoryResponse> LIZIZ;
    public final List<Pair<EffectCategoryResponse, List<FilterBean>>> LIZJ;
    public final Map<String, Effect> LIZLLL;
    public final List<FilterBean> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368250lbI) {
            return CheckNpe.checkEqual(((C1368250lbI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultFilterSource$FilterDataObserveBundle:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1368250lbI(List<? extends FilterBean> filters, List<? extends EffectCategoryResponse> categories, List<? extends Pair<? extends EffectCategoryResponse, ? extends List<? extends FilterBean>>> categoryMap, Map<String, ? extends Effect> effectMap, List<? extends FilterBean> availableFilters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(categoryMap, "categoryMap");
        Intrinsics.checkNotNullParameter(effectMap, "effectMap");
        Intrinsics.checkNotNullParameter(availableFilters, "availableFilters");
        this.LIZ = filters;
        this.LIZIZ = categories;
        this.LIZJ = categoryMap;
        this.LIZLLL = effectMap;
        this.LJ = availableFilters;
    }
}
