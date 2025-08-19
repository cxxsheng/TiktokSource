package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oL8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473550oL8 {

    @SerializedName("conditions")
    public final List<C0IR0> LIZ;

    @SerializedName("frequency_control")
    public final C1473540oL7 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1473550oL8)) {
            return false;
        }
        C1473550oL8 c1473550oL8 = (C1473550oL8) obj;
        return Intrinsics.areEqual(this.LIZ, c1473550oL8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1473550oL8.LIZIZ);
    }

    public final int hashCode() {
        List<C0IR0> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1473540oL7 c1473540oL7 = this.LIZIZ;
        return iHashCode + (c1473540oL7 != null ? c1473540oL7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformHighIntentionConfig(conditions=");
        sb.append(this.LIZ);
        sb.append(", frequencyControl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0IR0> LIZ() {
        return this.LIZ;
    }

    public final C1473540oL7 LIZIZ() {
        return this.LIZIZ;
    }

    public C1473550oL8() {
        this(null, null);
    }

    public C1473550oL8(List<C0IR0> list, C1473540oL7 c1473540oL7) {
        this.LIZ = list;
        this.LIZIZ = c1473540oL7;
    }
}
