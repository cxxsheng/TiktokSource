package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUV {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("cache_enable")
    public Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUV)) {
            return false;
        }
        C0UUV c0uuv = (C0UUV) obj;
        return this.LIZ == c0uuv.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uuv.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMElfEmojiConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", cacheEnable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UUV() {
        this(true, Boolean.TRUE);
    }

    public C0UUV(boolean z, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = bool;
    }
}
