package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0WfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832930WfA {

    @SerializedName("hints")
    public final Map<String, String> LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("scene_enable")
    public final boolean LIZJ;

    @SerializedName("fuse_unauthorized_access")
    public final boolean LIZLLL;

    @SerializedName("new_permission_hint_enable")
    public final boolean LJ;

    @SerializedName("always_show_permission_hint")
    public final boolean LJFF;

    @SerializedName("enable_redirect_setting_page")
    public final boolean LJI;

    @SerializedName("scenes")
    public final List<C832920Wf9> LJII;

    @SerializedName("can_recreate")
    public final boolean LJIIIIZZ;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C832930WfA) {
            return CheckNpe.checkEqual(((C832930WfA) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionKeeperManager$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Map<String, String> LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final List<C832920Wf9> LJIIIZ() {
        return this.LJII;
    }

    public C832930WfA() {
        this(MapsKt__MapsKt.emptyMap(), true, false, false, false, true, false, CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public C832930WfA(Map<String, String> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List<C832920Wf9> list, boolean z7) {
        this.LIZ = map;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = list;
        this.LJIIIIZZ = z7;
    }
}
