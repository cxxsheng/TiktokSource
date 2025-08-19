package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C450201iL {

    @SerializedName("disable_hot_switch_on_edit")
    public final Integer LIZ;

    @SerializedName("disable_hot_switch_on_tab_offline")
    public final Integer LIZIZ;

    @SerializedName("renew_request_interval")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C450201iL)) {
            return false;
        }
        C450201iL c450201iL = (C450201iL) obj;
        return Intrinsics.areEqual(this.LIZ, c450201iL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c450201iL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c450201iL.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(disableHotSwitchOnEdit=");
        sb.append(this.LIZ);
        sb.append(", disableHotSwitchOnTabOffline=");
        sb.append(this.LIZIZ);
        sb.append(", renewRequestInterval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public C450201iL() {
        this(0, 1, 1800L);
    }

    public C450201iL(Integer num, Integer num2, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
    }
}
