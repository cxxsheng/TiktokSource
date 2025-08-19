package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uA9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697380uA9 {

    @SerializedName("compensate_page_selected_enable")
    public final boolean LIZ;

    @SerializedName("compensate_surface_view_selected_enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1697380uA9) {
            return CheckNpe.checkEqual(((C1697380uA9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletBlackScreenFixConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1697380uA9() {
        this(true, false);
    }

    public C1697380uA9(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
