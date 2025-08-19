package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087I, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087I {

    @SerializedName("bizcode")
    public final String LIZ;

    @SerializedName("channels")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087I)) {
            return false;
        }
        C087I c087i = (C087I) obj;
        return Intrinsics.areEqual(this.LIZ, c087i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c087i.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String[] strArr = this.LIZIZ;
        return iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelsWithBizcodeInfo(requestVersionBizCode=");
        sb.append(this.LIZ);
        sb.append(", channels=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C087I() {
        this("", null);
    }

    public C087I(String requestVersionBizCode, String[] strArr) {
        Intrinsics.checkNotNullParameter(requestVersionBizCode, "requestVersionBizCode");
        this.LIZ = requestVersionBizCode;
        this.LIZIZ = strArr;
    }
}
