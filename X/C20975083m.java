package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.083m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20975083m {

    @SerializedName("width")
    public Integer LIZ = 0;

    @SerializedName("height")
    public Integer LIZIZ = 0;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Args(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
