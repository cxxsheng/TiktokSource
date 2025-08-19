package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829720WZz {

    @SerializedName("title_font_size")
    public final float LIZ;

    @SerializedName("subtitle_font_size")
    public final float LIZIZ;

    @SerializedName("arrow_size")
    public final float LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829720WZz) {
            return CheckNpe.checkEqual(((C829720WZz) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$HeaderUiConfig:%s,%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public C829720WZz(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
