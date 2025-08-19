package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407470Fra {

    @SerializedName("aweme_list")
    public final List<Aweme> LIZ;

    @SerializedName("next_page_token")
    public final String LIZIZ;

    @SerializedName("has_more")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407470Fra)) {
            return false;
        }
        C407470Fra c407470Fra = (C407470Fra) obj;
        return Intrinsics.areEqual(this.LIZ, c407470Fra.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407470Fra.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407470Fra.LIZJ);
    }

    public final int hashCode() {
        List<Aweme> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowFeedData(awemeList=");
        sb.append(this.LIZ);
        sb.append(", nextPageToken=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C407470Fra() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C407470Fra(List<? extends Aweme> list, String str, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = bool;
    }
}
