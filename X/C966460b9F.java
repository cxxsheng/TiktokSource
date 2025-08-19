package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966460b9F {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("tab_list")
    public final Set<String> LIZIZ;

    @SerializedName("limit_request_environment")
    public final boolean LIZJ;

    @SerializedName("max_delay_request_times")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966460b9F)) {
            return false;
        }
        C966460b9F c966460b9F = (C966460b9F) obj;
        return this.LIZ == c966460b9F.LIZ && Intrinsics.areEqual(this.LIZIZ, c966460b9F.LIZIZ) && this.LIZJ == c966460b9F.LIZJ && this.LIZLLL == c966460b9F.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Set<String> set = this.LIZIZ;
        return ((((i + (set == null ? 0 : set.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MRDelayRequestBubbleConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableTabList=");
        sb.append(this.LIZIZ);
        sb.append(", limitRequestEnvironment=");
        sb.append(this.LIZJ);
        sb.append(", maxDelayRequestTimes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C966460b9F() {
        this(false, null, true, 5);
    }

    public C966460b9F(boolean z, Set<String> set, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = set;
        this.LIZJ = z2;
        this.LIZLLL = i;
    }
}
