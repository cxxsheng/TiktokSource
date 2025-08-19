package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319080CVz {

    @SerializedName("polling_host")
    public final String LIZ;

    @SerializedName("polling_url")
    public final String LIZIZ;

    @SerializedName("polling_duration_s")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319080CVz)) {
            return false;
        }
        C319080CVz c319080CVz = (C319080CVz) obj;
        return Intrinsics.areEqual(this.LIZ, c319080CVz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319080CVz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319080CVz.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Polling(pollingHost=");
        sb.append(this.LIZ);
        sb.append(", pollingUrl=");
        sb.append(this.LIZIZ);
        sb.append(", pollingDuration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C319080CVz() {
        this(null, null, null);
    }

    public C319080CVz(String str, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
    }
}
