package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YH {

    @SerializedName("data")
    public final C438701gU LIZ;

    @SerializedName("code")
    public final Integer LIZIZ;

    @SerializedName("msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YH)) {
            return false;
        }
        C01YH c01yh = (C01YH) obj;
        return Intrinsics.areEqual(this.LIZ, c01yh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01yh.LIZJ);
    }

    public final int hashCode() {
        C438701gU c438701gU = this.LIZ;
        int iHashCode = (c438701gU == null ? 0 : c438701gU.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateUserModelConfigResponse(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C438701gU LIZ() {
        return this.LIZ;
    }

    public C01YH() {
        this(null, null, null);
    }

    public C01YH(C438701gU c438701gU, Integer num, String str) {
        this.LIZ = c438701gU;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
