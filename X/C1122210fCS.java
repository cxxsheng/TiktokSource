package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122210fCS {

    @SerializedName("toast")
    public String LIZ;

    @SerializedName("scheme")
    public String LIZIZ;

    @SerializedName("type")
    public Integer LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toast: ");
        sb.append(this.LIZ);
        sb.append(", scheme: ");
        sb.append(this.LIZIZ);
        sb.append(", type: ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
