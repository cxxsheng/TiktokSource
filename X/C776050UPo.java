package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776050UPo {

    @SerializedName("max_screen_width_dp")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776050UPo) {
            return CheckNpe.checkEqual(((C776050UPo) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsCallBtnSizeConfig$Config:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C776050UPo() {
        this(390);
    }

    public C776050UPo(int i) {
        this.LIZ = i;
    }
}
