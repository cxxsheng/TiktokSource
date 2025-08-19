package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20301414Oz {

    @SerializedName("show_cover")
    public final boolean LIZ;

    @SerializedName("show_left_bottom_description")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20301414Oz) {
            return CheckNpe.checkEqual(((C20301414Oz) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongVideoStyleOptConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C20301414Oz() {
        this(false, false);
    }

    public C20301414Oz(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
