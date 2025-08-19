package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959850aya {

    @SerializedName("exit_day_when_click")
    public final Integer LIZ;

    @SerializedName("always_exit_consume_times")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959850aya)) {
            return false;
        }
        C959850aya c959850aya = (C959850aya) obj;
        return Intrinsics.areEqual(this.LIZ, c959850aya.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959850aya.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMomentTutorialExit(exitDayWhenClick=");
        sb.append(this.LIZ);
        sb.append(", alwaysExitConsumeTimes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C959850aya() {
        this(null, null);
    }

    public C959850aya(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
