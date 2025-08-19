package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776250UQi {

    @SerializedName("video_preload_frequency_opt_switch")
    public int LIZ;

    @SerializedName("video_preload_frequency_opt_offset")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776250UQi) {
            return CheckNpe.checkEqual(((C776250UQi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPreloadFrequencyOptConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C776250UQi() {
        this(0, 0);
    }

    public C776250UQi(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
