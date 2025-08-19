package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ugM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717350ugM {

    @SerializedName("commodity_permission")
    public final Boolean LIZ;

    @SerializedName("commodity_freq")
    public Boolean LIZIZ;

    @SerializedName("commodity_show_window_share")
    public Boolean LIZJ;

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{commodity_permission:");
        sb.append(this.LIZ);
        sb.append(",commodity_freq:");
        sb.append(this.LIZIZ);
        sb.append(",commodity_show_window_share:");
        sb.append(this.LIZJ);
        sb.append("} ");
        return StringBuilderCache.release(sb);
    }
}
