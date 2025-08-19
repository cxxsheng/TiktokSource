package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0erd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109300erd extends C1109290erc {

    @SerializedName("schema")
    public final String LIZIZ = "";

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxSchema=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }
}
