package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0212, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0212 {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("has_more")
    public final boolean LIZJ;

    @SerializedName("cursor")
    public final long LIZLLL;

    @SerializedName("user_list")
    public final List<User> LJ;

    @SerializedName("total")
    public final Long LJFF;

    @SerializedName("level")
    public final int LJI;

    @SerializedName("more_user_list")
    public final List<User> LJII;

    @SerializedName("log_pb")
    public final LogPbBean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0212)) {
            return false;
        }
        AnonymousClass0212 anonymousClass0212 = (AnonymousClass0212) obj;
        return this.LIZ == anonymousClass0212.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0212.LIZIZ) && this.LIZJ == anonymousClass0212.LIZJ && this.LIZLLL == anonymousClass0212.LIZLLL && Intrinsics.areEqual(this.LJ, anonymousClass0212.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass0212.LJFF) && this.LJI == anonymousClass0212.LJI && Intrinsics.areEqual(this.LJII, anonymousClass0212.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass0212.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        int i2 = this.LIZJ ? 1231 : 1237;
        long j = this.LIZLLL;
        int i3 = (((iHashCode + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<User> list = this.LJ;
        int iHashCode2 = (i3 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + this.LJI) * 31;
        List<User> list2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LogPbBean logPbBean = this.LJIIIIZZ;
        return iHashCode4 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentUpdateResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", userList=");
        sb.append(this.LJ);
        sb.append(", total=");
        sb.append(this.LJFF);
        sb.append(", level=");
        sb.append(this.LJI);
        sb.append(", moreUserList=");
        sb.append(this.LJII);
        sb.append(", logPb=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final List<User> LIZLLL() {
        return this.LJII;
    }

    public final Long LJ() {
        return this.LJFF;
    }

    public final List<User> LJFF() {
        return this.LJ;
    }

    public AnonymousClass0212() {
        this(0, "", false, 0L, CollectionsKt__CollectionsKt.emptyList(), null, 0, CollectionsKt__CollectionsKt.emptyList(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0212(int i, String str, boolean z, long j, List<? extends User> list, Long l, int i2, List<? extends User> list2, LogPbBean logPbBean) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = list;
        this.LJFF = l;
        this.LJI = i2;
        this.LJII = list2;
        this.LJIIIIZZ = logPbBean;
    }
}
