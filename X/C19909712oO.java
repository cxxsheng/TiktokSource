package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19909712oO {

    @SerializedName("skip_when_playing")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19909712oO) {
            return CheckNpe.checkEqual(((C19909712oO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPreloadConfig:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C19909712oO() {
        this(false);
    }

    public C19909712oO(boolean z) {
        this.LIZ = z;
    }
}
