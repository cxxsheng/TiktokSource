package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886180Yir {
    public final LoadState LIZ;
    public final PopularRecommendData LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C886180Yir)) {
            return false;
        }
        C886180Yir c886180Yir = (C886180Yir) obj;
        return this.LIZ == c886180Yir.LIZ && Intrinsics.areEqual(this.LIZIZ, c886180Yir.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        PopularRecommendData popularRecommendData = this.LIZIZ;
        return iHashCode + (popularRecommendData == null ? 0 : popularRecommendData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopularRecommendStateData(state=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C886180Yir(LoadState state, PopularRecommendData popularRecommendData) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = popularRecommendData;
    }
}
