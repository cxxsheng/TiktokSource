package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8402039x {

    @SerializedName("display_frequency_per_day")
    public final Integer LIZ;

    @SerializedName("display_interval")
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8402039x)) {
            return false;
        }
        C8402039x c8402039x = (C8402039x) obj;
        return Intrinsics.areEqual(this.LIZ, c8402039x.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c8402039x.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigItem(displayFrequencyPerDay=");
        sb.append(this.LIZ);
        sb.append(", displayInterval=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public C8402039x() {
        this(1, Float.valueOf(240.0f));
    }

    public C8402039x(Integer num, Float f) {
        this.LIZ = num;
        this.LIZIZ = f;
    }
}
