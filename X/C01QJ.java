package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QJ {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("need_badge")
    public final boolean LIZIZ;

    @SerializedName("max_badge_show_time")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01QJ) {
            return CheckNpe.checkEqual(((C01QJ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingCategoryItemConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C01QJ(String tag, boolean z, int i) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
