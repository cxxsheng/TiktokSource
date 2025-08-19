package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853250XSm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("voice_flash_guide_count_all_max")
    public final int LIZIZ;

    @SerializedName("voice_flash_guide_count_day_max")
    public final int LIZJ;

    @SerializedName("voice_flash_play_count_inner")
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C853250XSm) {
            return CheckNpe.checkEqual(((C853250XSm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAiSideBarConfig$SearchAiSideBarConfigModel:%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C853250XSm() {
        this(true, -1, 3, 3);
    }

    public C853250XSm(boolean z, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
