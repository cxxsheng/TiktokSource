package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iU8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248490iU8 {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("share_monitor")
    public final C1248520iUB LIZIZ;

    @SerializedName("interest_binders")
    public final List<C1248550iUE> LIZJ;

    @SerializedName("interest_providers")
    public final List<C1248560iUF> LIZLLL;

    @SerializedName("binder_traffic")
    public final AnonymousClass0391 LJ;

    @SerializedName("binder_report_filter")
    public final C083J LJFF;

    @SerializedName("skip_hidden_api_exemption")
    public final boolean LJI;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248490iU8) {
            return CheckNpe.checkEqual(((C1248490iU8) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderConfig:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1248550iUE> LIZIZ() {
        return this.LIZJ;
    }

    public final List<C1248560iUF> LIZJ() {
        return this.LIZLLL;
    }

    public final C083J LJ() {
        return this.LJFF;
    }

    public final C1248520iUB LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final AnonymousClass0391 LJII() {
        return this.LJ;
    }

    public C1248490iU8() {
        this(false, new C1248520iUB(0.0d, 0.0d, 0.0d, "legacy", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new AnonymousClass0391(false, new ArrayList()), new C083J(false, MapsKt__MapsKt.emptyMap()), true);
    }

    public C1248490iU8(boolean z, C1248520iUB c1248520iUB, List<C1248550iUE> list, List<C1248560iUF> list2, AnonymousClass0391 anonymousClass0391, C083J c083j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = c1248520iUB;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = anonymousClass0391;
        this.LJFF = c083j;
        this.LJI = z2;
    }
}
