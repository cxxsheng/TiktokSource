package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335070kjm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("style")
    public final int LIZIZ;

    @SerializedName("use_all_scene")
    public final boolean LIZJ;

    @SerializedName("thrend_page_change")
    public final boolean LIZLLL;

    @SerializedName("thrend_page_interaction_title")
    public final String LJ;

    @SerializedName("play_interaction_title")
    public final String LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1335070kjm) {
            return CheckNpe.checkEqual(((C1335070kjm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShootPlayInteractionUIStyle$ShootPlayInteractionUIStyleConfig:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public C1335070kjm() {
        this(false, 0, false, false, "热门玩法", "拍同款");
    }

    public C1335070kjm(boolean z, int i, boolean z2, boolean z3, String threndPageInteractionTitle, String playInteractionTitle) {
        Intrinsics.checkNotNullParameter(threndPageInteractionTitle, "threndPageInteractionTitle");
        Intrinsics.checkNotNullParameter(playInteractionTitle, "playInteractionTitle");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = threndPageInteractionTitle;
        this.LJFF = playInteractionTitle;
    }
}
