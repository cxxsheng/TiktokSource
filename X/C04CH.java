package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04CH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04CH {

    @SerializedName("close_action")
    public final Integer LIZ;

    @SerializedName("close_days")
    public final Integer LIZIZ;

    @SerializedName("snack_bar_config")
    public final C04C6 LIZJ;

    @SerializedName("popup_config")
    public final C1284804tf LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04CH)) {
            return false;
        }
        C04CH c04ch = (C04CH) obj;
        return Intrinsics.areEqual(this.LIZ, c04ch.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04ch.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04ch.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c04ch.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C04C6 c04c6 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c04c6 == null ? 0 : c04c6.hashCode())) * 31;
        C1284804tf c1284804tf = this.LIZLLL;
        return iHashCode3 + (c1284804tf != null ? c1284804tf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClosePendantConfig(closeAction=");
        sb.append(this.LIZ);
        sb.append(", closeDays=");
        sb.append(this.LIZIZ);
        sb.append(", snackBarConfig=");
        sb.append(this.LIZJ);
        sb.append(", popupConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final C1284804tf LIZJ() {
        return this.LIZLLL;
    }

    public final C04C6 LIZLLL() {
        return this.LIZJ;
    }

    public C04CH() {
        this(null, null, null, null);
    }

    public C04CH(Integer num, Integer num2, C04C6 c04c6, C1284804tf c1284804tf) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = c04c6;
        this.LIZLLL = c1284804tf;
    }
}
