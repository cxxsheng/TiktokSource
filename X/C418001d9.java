package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01d9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418001d9 {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("expire_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418001d9)) {
            return false;
        }
        C418001d9 c418001d9 = (C418001d9) obj;
        return Intrinsics.areEqual(this.LIZ, c418001d9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418001d9.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AILoadingSettingConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C418001d9() {
        this(Boolean.FALSE, 5000L);
    }

    public C418001d9(Boolean bool, Long l) {
        this.LIZ = bool;
        this.LIZIZ = l;
    }
}
