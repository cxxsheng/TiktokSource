package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0azA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960210azA {

    @SerializedName("is_show")
    public final Boolean LIZ = Boolean.FALSE;

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{is_show: ");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
