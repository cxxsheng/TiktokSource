package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407480Frb {

    @SerializedName("author_list")
    public final List<User> LIZ;

    @SerializedName("next_page_token")
    public final String LIZIZ;

    @SerializedName("has_more")
    public final Boolean LIZJ;

    @SerializedName("total_count")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407480Frb)) {
            return false;
        }
        C407480Frb c407480Frb = (C407480Frb) obj;
        return Intrinsics.areEqual(this.LIZ, c407480Frb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407480Frb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407480Frb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407480Frb.LIZLLL);
    }

    public final int hashCode() {
        List<User> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowAuthorList(authorList=");
        sb.append(this.LIZ);
        sb.append(", nextPageToken=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C407480Frb() {
        this(null, "", Boolean.FALSE, 0);
    }

    public C407480Frb(List<User> list, String str, Boolean bool, Integer num) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = num;
    }
}
