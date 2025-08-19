package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439301ga {

    @SerializedName("user")
    public final User LIZ;

    @SerializedName("item_list")
    public final List<Aweme> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439301ga)) {
            return false;
        }
        C439301ga c439301ga = (C439301ga) obj;
        return Intrinsics.areEqual(this.LIZ, c439301ga.LIZ) && Intrinsics.areEqual(this.LIZIZ, c439301ga.LIZIZ);
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        List<Aweme> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecUserCardData(user=");
        sb.append(this.LIZ);
        sb.append(", items=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZIZ;
    }

    public final User LIZIZ() {
        return this.LIZ;
    }

    public C439301ga() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C439301ga(User user, List<? extends Aweme> list) {
        this.LIZ = user;
        this.LIZIZ = list;
    }
}
