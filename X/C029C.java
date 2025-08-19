package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029C {

    @SerializedName("status")
    public final Integer LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("prompts")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C029C)) {
            return false;
        }
        C029C c029c = (C029C) obj;
        return Intrinsics.areEqual(this.LIZ, c029c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c029c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c029c.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePushStatusUpdateRespData(status=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", prompts=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C029C() {
        this(0, "", "");
    }

    public C029C(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
