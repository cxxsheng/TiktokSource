package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12CY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CY {

    @SerializedName("min")
    public final float LIZ;

    @SerializedName("max")
    public final float LIZIZ;

    @SerializedName("stage")
    public final int LIZJ;

    @SerializedName("offset")
    public final int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12CY) {
            return CheckNpe.checkEqual(((C12CY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdPythiaCondition:%s,%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C12CY() {
        this(0.0f, 100.0f, FeedAdComponentPreloadStage.STAGE_NONE.ordinal(), 0);
    }

    public C12CY(float f, float f2, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
