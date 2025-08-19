package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0en7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106500en7 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("show_duration_s")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1106500en7)) {
            return false;
        }
        C1106500en7 c1106500en7 = (C1106500en7) obj;
        return Intrinsics.areEqual(this.LIZ, c1106500en7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1106500en7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastData(text=");
        sb.append(this.LIZ);
        sb.append(", showDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1106500en7() {
        this(null, null);
    }

    public C1106500en7(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
