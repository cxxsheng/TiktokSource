package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.view.api.FilterViewActionType;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R28, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R28 {
    public final FilterViewActionType LIZ;
    public final EffectCategoryResponse LIZIZ;
    public final FilterBean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R28)) {
            return false;
        }
        C0R28 c0r28 = (C0R28) obj;
        return this.LIZ == c0r28.LIZ && Intrinsics.areEqual(this.LIZIZ, c0r28.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0r28.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        EffectCategoryResponse effectCategoryResponse = this.LIZIZ;
        int iHashCode2 = (iHashCode + (effectCategoryResponse == null ? 0 : effectCategoryResponse.hashCode())) * 31;
        FilterBean filterBean = this.LIZJ;
        return iHashCode2 + (filterBean != null ? filterBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterViewActionEvent(type=");
        sb.append(this.LIZ);
        sb.append(", extraTab=");
        sb.append(this.LIZIZ);
        sb.append(", extraFilter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R28(FilterViewActionType type, EffectCategoryResponse effectCategoryResponse, FilterBean filterBean, int i) {
        effectCategoryResponse = (i & 2) != 0 ? null : effectCategoryResponse;
        filterBean = (i & 4) != 0 ? null : filterBean;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = effectCategoryResponse;
        this.LIZJ = filterBean;
    }
}
