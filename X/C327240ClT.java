package X;

import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ClT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327240ClT {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C330710Cr4 LIZ;
    public final StatTagItem LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327240ClT)) {
            return false;
        }
        C327240ClT c327240ClT = (C327240ClT) obj;
        return Intrinsics.areEqual(this.LIZ, c327240ClT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c327240ClT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c327240ClT.LIZJ);
    }

    public final int hashCode() {
        C330710Cr4 c330710Cr4 = this.LIZ;
        int iHashCode = (((c330710Cr4 == null ? 0 : c330710Cr4.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPJumpToShopCommentPageActionHandlerParam(btmFields=");
        sb.append(this.LIZ);
        sb.append(", tagInfo=");
        sb.append(this.LIZIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C327240ClT(C330710Cr4 c330710Cr4, StatTagItem tagInfo, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        this.LIZ = c330710Cr4;
        this.LIZIZ = tagInfo;
        this.LIZJ = map;
    }
}
