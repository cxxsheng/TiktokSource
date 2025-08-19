package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0xvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842020xvR {

    @SerializedName("conv_short_id")
    public String LIZ = "";

    @SerializedName("conv_type")
    public Integer LIZIZ = 0;

    @SerializedName("sec_uid")
    public String LIZJ = "";

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }
}
