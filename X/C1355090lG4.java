package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355090lG4 {
    public final int LIZ;
    public final EffectCategoryModel LIZIZ;
    public final Effect LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355090lG4)) {
            return false;
        }
        C1355090lG4 c1355090lG4 = (C1355090lG4) obj;
        return this.LIZ == c1355090lG4.LIZ && Intrinsics.areEqual(this.LIZIZ, c1355090lG4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1355090lG4.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        EffectCategoryModel effectCategoryModel = this.LIZIZ;
        return ((i + (effectCategoryModel == null ? 0 : effectCategoryModel.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextTemplateEventParam(position=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", effect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355090lG4(int i, EffectCategoryModel effectCategoryModel, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = i;
        this.LIZIZ = effectCategoryModel;
        this.LIZJ = effect;
    }
}
