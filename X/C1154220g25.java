package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0g25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154220g25 {

    @SerializedName("enable_delay")
    public boolean LIZ;

    @SerializedName("ignore_phone_performance")
    public boolean LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable_delay: ");
        sb.append(this.LIZ);
        sb.append(", ignore_phone_performance: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }
}
