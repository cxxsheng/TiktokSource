package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421101de {

    @SerializedName("data")
    public final C1149990fvG LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C421001dd LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421101de)) {
            return false;
        }
        C421101de c421101de = (C421101de) obj;
        return Intrinsics.areEqual(this.LIZ, c421101de.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421101de.LIZIZ) && this.LIZJ == c421101de.LIZJ;
    }

    public final int hashCode() {
        C1149990fvG c1149990fvG = this.LIZ;
        int iHashCode = (c1149990fvG == null ? 0 : c1149990fvG.hashCode()) * 31;
        C421001dd c421001dd = this.LIZIZ;
        return ((iHashCode + (c421001dd != null ? c421001dd.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportResponse(data=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1149990fvG LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public C421101de() {
        this(null, null, -1);
    }

    public C421101de(C1149990fvG c1149990fvG, C421001dd c421001dd, int i) {
        this.LIZ = c1149990fvG;
        this.LIZIZ = c421001dd;
        this.LIZJ = i;
    }
}
