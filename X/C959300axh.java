package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959300axh {

    @SerializedName("width")
    public final float LIZ;

    @SerializedName("height")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959300axh) {
            return CheckNpe.checkEqual(((C959300axh) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public C959300axh() {
        this(-1.0f, -1.0f);
    }

    public C959300axh(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
