package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360360lOZ {
    public final EffectCategoryModel LIZ;
    public final List<Effect> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1360360lOZ) {
            return CheckNpe.checkEqual(((C1360360lOZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextTemplateCategoryDetailViewPagerAdapter$CategoryEffectWrap:%s,%s", LIZ());
    }

    public C1360360lOZ(EffectCategoryModel category, List<Effect> totalEffects) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(totalEffects, "totalEffects");
        this.LIZ = category;
        this.LIZIZ = totalEffects;
    }
}
