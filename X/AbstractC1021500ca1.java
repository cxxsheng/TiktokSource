package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ca1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1021500ca1 {

    @SerializedName("source")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AbstractC1021500ca1(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
