package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ub8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779470Ub8 {

    @SerializedName("enable_transparent")
    public boolean LIZ;

    @SerializedName("enable_bg_click")
    public boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779470Ub8) {
            return CheckNpe.checkEqual(((C779470Ub8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NonFullSearchBgConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C779470Ub8() {
        this(true, true);
    }

    public C779470Ub8(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
