package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964290b5k {

    @SerializedName("title_url")
    public final String LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("width")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964290b5k)) {
            return false;
        }
        C964290b5k c964290b5k = (C964290b5k) obj;
        return Intrinsics.areEqual(this.LIZ, c964290b5k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964290b5k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964290b5k.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopUpTitle(titleUrl=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C964290b5k() {
        this(null, null, null);
    }

    public C964290b5k(String str, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
