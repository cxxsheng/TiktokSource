package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0buI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995630buI {

    @SerializedName("only_mock_image_mode")
    public final Integer LIZ;

    @SerializedName("pass_preload_view_mode")
    public final Integer LIZIZ;

    @SerializedName("interaction_wake_net")
    public final boolean LIZJ;

    @SerializedName("diamond_post_times")
    public final int LIZLLL;

    @SerializedName("alpha_duration")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C995630buI)) {
            return false;
        }
        C995630buI c995630buI = (C995630buI) obj;
        return Intrinsics.areEqual(this.LIZ, c995630buI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c995630buI.LIZIZ) && this.LIZJ == c995630buI.LIZJ && this.LIZLLL == c995630buI.LIZLLL && this.LJ == c995630buI.LJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return ((((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefineDeviceConfig(onlyMockImageMode=");
        sb.append(this.LIZ);
        sb.append(", passPreloadViewMode=");
        sb.append(this.LIZIZ);
        sb.append(", interactionWakeNet=");
        sb.append(this.LIZJ);
        sb.append(", diamondPostTimes=");
        sb.append(this.LIZLLL);
        sb.append(", alphaDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public C995630buI() {
        this(null, null, false, 0, 0);
    }

    public C995630buI(Integer num, Integer num2, boolean z, int i, int i2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
