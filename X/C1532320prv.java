package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0prv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532320prv {

    @SerializedName("value")
    public final Object LIZIZ;

    @SerializedName("key")
    public final String LIZ = "";

    @SerializedName("value_from_abtestkey")
    public final String LIZJ = "";

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        Object obj = this.LIZIZ;
        if (obj instanceof Number) {
            return String.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[key=");
        sb.append(this.LIZ);
        sb.append(",value=");
        sb.append(this.LIZIZ);
        sb.append(",value_from_abtestkey=");
        sb.append(this.LIZJ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }
}
