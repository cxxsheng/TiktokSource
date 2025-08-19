package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03B8, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03B8 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("cache_time")
    public final long LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03B8)) {
            return false;
        }
        C03B8 c03b8 = (C03B8) obj;
        return Intrinsics.areEqual(this.LIZ, c03b8.LIZ) && this.LIZIZ == c03b8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c03b8.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CachedItemInfo(id=");
        sb.append(this.LIZ);
        sb.append(", cacheTime=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03B8(String id, long j, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
