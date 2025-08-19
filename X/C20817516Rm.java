package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20817516Rm {

    @SerializedName("start_state")
    public final C20817716Ro LIZ;

    @SerializedName("end_state")
    public final C20817716Ro LIZIZ;

    @SerializedName("start_show_elevator_offset")
    public final Integer LIZJ;

    @SerializedName("elevator_state")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20817516Rm)) {
            return false;
        }
        C20817516Rm c20817516Rm = (C20817516Rm) obj;
        return Intrinsics.areEqual(this.LIZ, c20817516Rm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20817516Rm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20817516Rm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20817516Rm.LIZLLL);
    }

    public final int hashCode() {
        C20817716Ro c20817716Ro = this.LIZ;
        int iHashCode = (c20817716Ro == null ? 0 : c20817716Ro.hashCode()) * 31;
        C20817716Ro c20817716Ro2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c20817716Ro2 == null ? 0 : c20817716Ro2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsHeaderViewInfoEntity(start_state=");
        sb.append(this.LIZ);
        sb.append(", end_state=");
        sb.append(this.LIZIZ);
        sb.append(", headerIconSwitchColorDistance=");
        sb.append(this.LIZJ);
        sb.append(", headerBackgroundShowDistance=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20817716Ro LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final C20817716Ro LIZLLL() {
        return this.LIZ;
    }

    public C20817516Rm() {
        this(null, null, null, null);
    }

    public C20817516Rm(C20817716Ro c20817716Ro, C20817716Ro c20817716Ro2, Integer num, Integer num2) {
        this.LIZ = c20817716Ro;
        this.LIZIZ = c20817716Ro2;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
