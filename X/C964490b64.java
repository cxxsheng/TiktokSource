package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964490b64 {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("intensity")
    public final Integer LIZIZ;

    @SerializedName("duration")
    public final Long LIZJ;

    @SerializedName("style")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964490b64)) {
            return false;
        }
        C964490b64 c964490b64 = (C964490b64) obj;
        return Intrinsics.areEqual(this.LIZ, c964490b64.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964490b64.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964490b64.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964490b64.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPageVibrator(enable=");
        sb.append(this.LIZ);
        sb.append(", intensity=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C964490b64() {
        this(Boolean.FALSE, 50, 30L, "light");
    }

    public C964490b64(Boolean bool, Integer num, Long l, String str) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = l;
        this.LIZLLL = str;
    }
}
