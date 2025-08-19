package X;

import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ClS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327230ClS {
    public final StatTagItem LIZ;
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327230ClS)) {
            return false;
        }
        C327230ClS c327230ClS = (C327230ClS) obj;
        return Intrinsics.areEqual(this.LIZ, c327230ClS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c327230ClS.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPJumpToProductCommentPageParam(tagInfo=");
        sb.append(this.LIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C327230ClS(StatTagItem tagInfo, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        this.LIZ = tagInfo;
        this.LIZIZ = map;
    }
}
