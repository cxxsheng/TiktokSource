package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207622166f {

    @SerializedName("next_page")
    public int LIZ;

    @SerializedName("video_info")
    public List<Aweme> LIZIZ;

    @SerializedName("has_more")
    public Boolean LIZJ;

    @SerializedName("total_count")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207622166f)) {
            return false;
        }
        C207622166f c207622166f = (C207622166f) obj;
        return this.LIZ == c207622166f.LIZ && Intrinsics.areEqual(this.LIZIZ, c207622166f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207622166f.LIZJ) && this.LIZLLL == c207622166f.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Aweme> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPageInfo(nextPage=");
        sb.append(this.LIZ);
        sb.append(", videoInfo=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final List<Aweme> LIZLLL() {
        return this.LIZIZ;
    }

    public C207622166f() {
        this(0, null, null, 0);
    }

    public final void LJ(Boolean bool) {
        this.LIZJ = bool;
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public final void LJI(int i) {
        this.LIZLLL = i;
    }

    public final void LJII(List<Aweme> list) {
        this.LIZIZ = list;
    }

    public C207622166f(int i, List<Aweme> list, Boolean bool, int i2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = bool;
        this.LIZLLL = i2;
    }
}
