package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776500URh {

    @SerializedName("tool_sticker_default_cover_tsp")
    public final float LIZ;

    @SerializedName("tool_template_default_cover_tsp")
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776500URh) {
            return CheckNpe.checkEqual(((C776500URh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishCoverDefaultConfig$Config:%s,%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C776500URh() {
        this(-1.0f, 0.0f);
    }

    public C776500URh(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
