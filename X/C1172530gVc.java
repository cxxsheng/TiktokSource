package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172530gVc {
    public final Object LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1172530gVc)) {
            return false;
        }
        C1172530gVc c1172530gVc = (C1172530gVc) obj;
        return Intrinsics.areEqual(this.LIZ, c1172530gVc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1172530gVc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1172530gVc.LIZJ);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (((obj == null ? 0 : obj.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRequestParamsEnv(searchResultParam=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", isFirstSearch=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1172530gVc(Boolean bool, SearchResultParam searchResultParam, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = searchResultParam;
        this.LIZIZ = type;
        this.LIZJ = bool;
    }
}
