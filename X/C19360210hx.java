package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19360210hx {
    public final User LIZ;
    public final List<Aweme> LIZIZ;
    public final Aweme LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19360210hx)) {
            return false;
        }
        C19360210hx c19360210hx = (C19360210hx) obj;
        return Intrinsics.areEqual(this.LIZ, c19360210hx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19360210hx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19360210hx.LIZJ);
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        List<Aweme> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendUserStruct(user=");
        sb.append(this.LIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19360210hx(User user, List<? extends Aweme> list, Aweme aweme) {
        this.LIZ = user;
        this.LIZIZ = list;
        this.LIZJ = aweme;
    }
}
