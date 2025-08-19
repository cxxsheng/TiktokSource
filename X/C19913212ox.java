package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19913212ox {

    @SerializedName("status")
    public int LIZ;

    @SerializedName("money")
    public Long LIZIZ = 0L;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckOrderData{status=");
        sb.append(this.LIZ);
        sb.append(", money=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
