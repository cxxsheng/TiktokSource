package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2P {

    @SerializedName("jx_app_select_ug_debar_enter_from")
    public final List<String> LIZ;

    @SerializedName("jx_app_select_ug_rank_enter_from")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0G2P) {
            return CheckNpe.checkEqual(((C0G2P) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JxAppSelectUgDebarConfig:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C0G2P() {
        this(CollectionsKt__CollectionsKt.arrayListOf("jx_daily_rank", "jx_weekly_page", "jx_weekly_rank", "yumme_week_recommend", "homepage_mediumvideo"), CollectionsKt__CollectionsKt.arrayListOf("jx_daily_rank", "jx_daily_rank_pure", "jx_weekly_page", "jx_weekly_rank", "yumme_week_recommend"));
    }

    public C0G2P(List<String> debarEnterFromList, List<String> rankEnterFromList) {
        Intrinsics.checkNotNullParameter(debarEnterFromList, "debarEnterFromList");
        Intrinsics.checkNotNullParameter(rankEnterFromList, "rankEnterFromList");
        this.LIZ = debarEnterFromList;
        this.LIZIZ = rankEnterFromList;
    }
}
