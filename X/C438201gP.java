package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438201gP {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("has_more")
    public final boolean LIZJ;

    @SerializedName("next_cursor")
    public final String LIZLLL;

    @SerializedName("freq_visit_user_list")
    public final List<User> LJ;

    @SerializedName("visit_user_list")
    public final List<User> LJFF;

    @SerializedName("total")
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438201gP)) {
            return false;
        }
        C438201gP c438201gP = (C438201gP) obj;
        return this.LIZ == c438201gP.LIZ && Intrinsics.areEqual(this.LIZIZ, c438201gP.LIZIZ) && this.LIZJ == c438201gP.LIZJ && Intrinsics.areEqual(this.LIZLLL, c438201gP.LIZLLL) && Intrinsics.areEqual(this.LJ, c438201gP.LJ) && Intrinsics.areEqual(this.LJFF, c438201gP.LJFF) && Intrinsics.areEqual(this.LJI, c438201gP.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<User> list = this.LJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<User> list2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.LJI;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqVisitedUserResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", freqVisitedUserList=");
        sb.append(this.LJ);
        sb.append(", visitedUserList=");
        sb.append(this.LJFF);
        sb.append(", total=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final List<User> LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final List<User> LIZLLL() {
        return this.LJFF;
    }

    public C438201gP() {
        this(0, "", false, "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C438201gP(int i, String str, boolean z, String str2, List<? extends User> list, List<? extends User> list2, Long l) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = l;
    }
}
