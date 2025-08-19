package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432570nH2<T, R> extends AbstractC1432720nHH<T, R> {
    public final T LIZ;
    public final R LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432570nH2)) {
            return false;
        }
        C1432570nH2 c1432570nH2 = (C1432570nH2) obj;
        return Intrinsics.areEqual(this.LIZ, c1432570nH2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1432570nH2.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        R r = this.LIZIZ;
        return iHashCode + (r != null ? r.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(data=");
        sb.append(this.LIZ);
        sb.append(", trace=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1432570nH2(SearchEffectModel searchEffectModel, C1432580nH3 c1432580nH3) {
        this.LIZ = searchEffectModel;
        this.LIZIZ = c1432580nH3;
    }
}
