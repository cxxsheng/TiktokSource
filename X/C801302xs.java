package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C801302xs {

    @SerializedName("p_height")
    public final float LIZ;

    @SerializedName("h_height")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C801302xs) {
            return CheckNpe.checkEqual(((C801302xs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailPagePanelC2FeedHeightConfig:%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public C801302xs() {
        this(0.0f, 0.0f);
    }

    public C801302xs(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
