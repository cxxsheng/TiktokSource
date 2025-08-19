package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359920lNr {
    public final Effect LIZ;
    public final int LIZIZ;
    public final EffectCategoryModel LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1359920lNr)) {
            return false;
        }
        C1359920lNr c1359920lNr = (C1359920lNr) obj;
        return Intrinsics.areEqual(this.LIZ, c1359920lNr.LIZ) && this.LIZIZ == c1359920lNr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1359920lNr.LIZJ) && this.LIZLLL == c1359920lNr.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        EffectCategoryModel effectCategoryModel = this.LIZJ;
        return ((iHashCode + (effectCategoryModel == null ? 0 : effectCategoryModel.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIEffect(effect=");
        sb.append(this.LIZ);
        sb.append(", loadingProgress=");
        sb.append(this.LIZIZ);
        sb.append(", categoryData=");
        sb.append(this.LIZJ);
        sb.append(", isPlaceHolder=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1359920lNr(Effect effect, EffectCategoryModel effectCategoryModel, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = 0;
        this.LIZJ = effectCategoryModel;
        this.LIZLLL = z;
    }
}
