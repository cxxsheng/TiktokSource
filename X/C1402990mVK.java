package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402990mVK {
    public final Triple<Integer, Float, Integer> LIZ;
    public final VideoItemParams LIZIZ;
    public final VideoItemParams LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1402990mVK)) {
            return false;
        }
        C1402990mVK c1402990mVK = (C1402990mVK) obj;
        return Intrinsics.areEqual(this.LIZ, c1402990mVK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1402990mVK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1402990mVK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1402990mVK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1402990mVK.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        VideoItemParams videoItemParams = this.LIZIZ;
        int iHashCode2 = (iHashCode + (videoItemParams == null ? 0 : videoItemParams.hashCode())) * 31;
        VideoItemParams videoItemParams2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (videoItemParams2 == null ? 0 : videoItemParams2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PagerScrollState(scrollState=");
        sb.append(this.LIZ);
        sb.append(", firstItem=");
        sb.append(this.LIZIZ);
        sb.append(", secondItem=");
        sb.append(this.LIZJ);
        sb.append(", firstItemPosition=");
        sb.append(this.LIZLLL);
        sb.append(", secondItemPosition=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1402990mVK(Triple<Integer, Float, Integer> scrollState, VideoItemParams videoItemParams, VideoItemParams videoItemParams2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        this.LIZ = scrollState;
        this.LIZIZ = videoItemParams;
        this.LIZJ = videoItemParams2;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
