package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316630kG2 {

    @SerializedName("sleep_night_mask_text_config")
    public final C1316640kG3 LIZ;

    @SerializedName("sleep_day_mask_text_config")
    public final C1316640kG3 LIZIZ;

    @SerializedName("relax_mask_text_config")
    public final C1316640kG3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1316630kG2)) {
            return false;
        }
        C1316630kG2 c1316630kG2 = (C1316630kG2) obj;
        return Intrinsics.areEqual(this.LIZ, c1316630kG2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1316630kG2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1316630kG2.LIZJ);
    }

    public final int hashCode() {
        C1316640kG3 c1316640kG3 = this.LIZ;
        int iHashCode = (c1316640kG3 == null ? 0 : c1316640kG3.hashCode()) * 31;
        C1316640kG3 c1316640kG32 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1316640kG32 == null ? 0 : c1316640kG32.hashCode())) * 31;
        C1316640kG3 c1316640kG33 = this.LIZJ;
        return iHashCode2 + (c1316640kG33 != null ? c1316640kG33.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaskStyleConfig(sleepNight=");
        sb.append(this.LIZ);
        sb.append(", sleepDay=");
        sb.append(this.LIZIZ);
        sb.append(", relax=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1316640kG3 LIZ() {
        return this.LIZJ;
    }

    public final C1316640kG3 LIZIZ() {
        return this.LIZIZ;
    }

    public final C1316640kG3 LIZJ() {
        return this.LIZ;
    }

    public C1316630kG2() {
        this(null, null, null);
    }

    public C1316630kG2(C1316640kG3 c1316640kG3, C1316640kG3 c1316640kG32, C1316640kG3 c1316640kG33) {
        this.LIZ = c1316640kG3;
        this.LIZIZ = c1316640kG32;
        this.LIZJ = c1316640kG33;
    }
}
