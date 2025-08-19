package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418230GLi {

    @SerializedName("enabled_official")
    public final Boolean LIZ;

    @SerializedName("enabled_ugc")
    public final Boolean LIZIZ;

    @SerializedName("threshold")
    public final Long LIZJ;

    @SerializedName("interval")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418230GLi)) {
            return false;
        }
        C418230GLi c418230GLi = (C418230GLi) obj;
        return Intrinsics.areEqual(this.LIZ, c418230GLi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418230GLi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c418230GLi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c418230GLi.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enabledOfficial=");
        sb.append(this.LIZ);
        sb.append(", enabledUgc=");
        sb.append(this.LIZIZ);
        sb.append(", threshold=");
        sb.append(this.LIZJ);
        sb.append(", interval=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public C418230GLi() {
        this(Boolean.FALSE, Boolean.FALSE, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), 60000L);
    }

    public C418230GLi(Boolean bool, Boolean bool2, Long l, Long l2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = l;
        this.LIZLLL = l2;
    }
}
