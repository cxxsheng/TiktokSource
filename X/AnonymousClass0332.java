package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0332, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0332 {

    @SerializedName("im_game_invite_external_scheme_whitelist")
    public final List<String> LIZ;

    @SerializedName("im_game_invite_black_list")
    public final List<String> LIZIZ;

    @SerializedName("im_game_invite_refresh_status_time_interval")
    public final Map<Integer, Integer> LIZJ;

    @SerializedName("im_game_invite_downgrade_text")
    public final String LIZLLL;

    @SerializedName("im_game_invite_detail_text")
    public final String LJ;

    @SerializedName("im_game_invite_not_support_text")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0332)) {
            return false;
        }
        AnonymousClass0332 anonymousClass0332 = (AnonymousClass0332) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0332.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0332.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0332.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0332.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0332.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass0332.LJFF);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<Integer, Integer> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImGameShareInvite(gameExternalSchemeWhiteList=");
        sb.append(this.LIZ);
        sb.append(", gameDownGradeBlackList=");
        sb.append(this.LIZIZ);
        sb.append(", descriptionRefreshTimeInterval=");
        sb.append(this.LIZJ);
        sb.append(", downGradeText=");
        sb.append(this.LIZLLL);
        sb.append(", inviteDetailTextDefault=");
        sb.append(this.LJ);
        sb.append(", gameTextNotSupport=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Integer, Integer> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public AnonymousClass0332() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new LinkedHashMap(), "", "", "");
    }

    public AnonymousClass0332(List<String> list, List<String> list2, Map<Integer, Integer> map, String str, String str2, String str3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = map;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
