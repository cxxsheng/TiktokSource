package X;

import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463410Hzc {

    @SerializedName("enable_client_suggestion")
    public final boolean LIZ;

    @SerializedName("enable_client_suggestion_for_not_logged_user")
    public final boolean LIZIZ;

    @SerializedName("independent_frequency_for_diff_app_status")
    public final boolean LIZJ;

    @SerializedName("enable_cloud_suggestion")
    public final boolean LIZLLL;

    @SerializedName("enable_update_token_for_not_logged_user")
    public final boolean LJ;

    @SerializedName("allow_3rd_sys_suggestion_list")
    public final List<Integer> LJFF;

    @SerializedName("delay_start_time")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C463410Hzc)) {
            return false;
        }
        C463410Hzc c463410Hzc = (C463410Hzc) obj;
        return this.LIZ == c463410Hzc.LIZ && this.LIZIZ == c463410Hzc.LIZIZ && this.LIZJ == c463410Hzc.LIZJ && this.LIZLLL == c463410Hzc.LIZLLL && this.LJ == c463410Hzc.LJ && Intrinsics.areEqual(this.LJFF, c463410Hzc.LJFF) && this.LJI == c463410Hzc.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.LIZIZ;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r03 = this.LIZJ;
        int i4 = r03;
        if (r03 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r04 = this.LIZLLL;
        int i6 = r04;
        if (r04 != 0) {
            i6 = 1;
        }
        int iHashCode = (((((i5 + i6) * 31) + (this.LJ ? 1 : 0)) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final List<Integer> LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public C463410Hzc() {
        this(false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), PageSessionHandleDelay.DEFAULT);
    }

    public final String toString() {
        String strLIZIZ = GsonUtils.LIZIZ(this);
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    public C463410Hzc(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<Integer> allow3rdSysSuggestionList, long j) {
        Intrinsics.checkNotNullParameter(allow3rdSysSuggestionList, "allow3rdSysSuggestionList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = allow3rdSysSuggestionList;
        this.LJI = j;
    }
}
