package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0t6W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656690t6W {

    @SerializedName("normal_album_speed")
    public final float LIZ;

    @SerializedName("beat_album_speed")
    public final float LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1656690t6W) {
            return CheckNpe.checkEqual(((C1656690t6W) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotosSideSpeedConfig$Config:%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C1656690t6W() {
        this(2.2f, 2.0f);
    }

    public C1656690t6W(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
