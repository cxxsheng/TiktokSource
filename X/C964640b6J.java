package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964640b6J {

    @SerializedName("launch_protect_time")
    public final Integer LIZ;

    @SerializedName("delay_seconds")
    public final Integer LIZIZ;

    @SerializedName("trigger_guide_type")
    public final List<String> LIZJ;

    @SerializedName("request_interval_seconds")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964640b6J)) {
            return false;
        }
        C964640b6J c964640b6J = (C964640b6J) obj;
        return Intrinsics.areEqual(this.LIZ, c964640b6J.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964640b6J.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964640b6J.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964640b6J.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyBagGuideTime(launchProtectTime=");
        sb.append(this.LIZ);
        sb.append(", delaySeconds=");
        sb.append(this.LIZIZ);
        sb.append(", triggerGuideTypeList=");
        sb.append(this.LIZJ);
        sb.append(", requestIntervalSeconds=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C964640b6J() {
        this(-1, -1, null, 60L);
    }

    public C964640b6J(Integer num, Integer num2, List<String> list, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
        this.LIZLLL = l;
    }
}
