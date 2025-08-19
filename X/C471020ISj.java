package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471020ISj {

    @SerializedName("close_icon_size")
    public final float LIZ;

    @SerializedName("close_button_size")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471020ISj) {
            return CheckNpe.checkEqual(((C471020ISj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$BannerUiConfig:%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public C471020ISj(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
