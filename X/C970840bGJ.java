package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970840bGJ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("request_params")
    public final JsonObject LIZIZ;

    @SerializedName("enable_in_groupon_tab")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970840bGJ)) {
            return false;
        }
        C970840bGJ c970840bGJ = (C970840bGJ) obj;
        return this.LIZ == c970840bGJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c970840bGJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970840bGJ.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode = (i + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponFeedSaasConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", requestParams=");
        sb.append(this.LIZIZ);
        sb.append(", enableInGrouponTab=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final JsonObject LIZJ() {
        return this.LIZIZ;
    }

    public C970840bGJ() {
        this(0, null, 0);
    }

    public C970840bGJ(int i, JsonObject jsonObject, Integer num) {
        this.LIZ = i;
        this.LIZIZ = jsonObject;
        this.LIZJ = num;
    }
}
