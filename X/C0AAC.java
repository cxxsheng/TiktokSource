package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAC {

    @SerializedName("biz_type")
    public final String LIZ;

    @SerializedName("data")
    public final Object LIZIZ;

    @SerializedName("timestamp")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAC)) {
            return false;
        }
        C0AAC c0aac = (C0AAC) obj;
        return Intrinsics.areEqual(this.LIZ, c0aac.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aac.LIZIZ) && this.LIZJ == c0aac.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImUserSyncData(bizType=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", time=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public C0AAC() {
        this(null, null, 0L);
    }

    public C0AAC(String str, Object obj, long j) {
        this.LIZ = str;
        this.LIZIZ = obj;
        this.LIZJ = j;
    }
}
