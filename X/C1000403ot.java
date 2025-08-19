package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1000403ot {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_translation_px")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1000403ot)) {
            return false;
        }
        C1000403ot c1000403ot = (C1000403ot) obj;
        return this.LIZ == c1000403ot.LIZ && Intrinsics.areEqual(this.LIZIZ, c1000403ot.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StableDirectionShiftConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", maxTranslationPx=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C1000403ot() {
        this(false, null);
    }

    public C1000403ot(boolean z, Integer num) {
        this.LIZ = z;
        this.LIZIZ = num;
    }
}
