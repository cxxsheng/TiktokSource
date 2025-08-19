package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20027913Hu {

    @SerializedName("feature_enable")
    public final boolean LIZ;

    @SerializedName("count_enable")
    public final boolean LIZIZ;

    @SerializedName("shield_enable")
    public final boolean LIZJ;

    @SerializedName("limit_show_count")
    public final int LIZLLL;

    @SerializedName("anchor_items")
    public final List<String> LJ;

    @SerializedName("label_items")
    public final List<String> LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20027913Hu) {
            return CheckNpe.checkEqual(((C20027913Hu) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DySelectAnchorAndLabelLimitShowConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public C20027913Hu() {
        this(false, false, false, 15, CollectionsKt__CollectionsJVMKt.listOf("yumme_anchor"), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"daily_recommend", "weekly_recommend"}));
    }

    public C20027913Hu(boolean z, boolean z2, boolean z3, int i, List<String> anchorItems, List<String> labelItems) {
        Intrinsics.checkNotNullParameter(anchorItems, "anchorItems");
        Intrinsics.checkNotNullParameter(labelItems, "labelItems");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = anchorItems;
        this.LJFF = labelItems;
    }
}
