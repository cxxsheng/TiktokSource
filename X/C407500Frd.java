package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407500Frd {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("comments")
    public final List<Comment> LIZIZ;

    @SerializedName("cursor")
    public final Integer LIZJ;

    @SerializedName("has_more")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407500Frd)) {
            return false;
        }
        C407500Frd c407500Frd = (C407500Frd) obj;
        return Intrinsics.areEqual(this.LIZ, c407500Frd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407500Frd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407500Frd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407500Frd.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Comment> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggregationResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", comments=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", hasMore=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Comment> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C407500Frd() {
        this(0, new ArrayList(), 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C407500Frd(Integer num, List<? extends Comment> list, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
