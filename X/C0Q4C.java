package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Q4C, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4C {

    @SerializedName("item_id")
    public String LIZ;

    @SerializedName("item_type")
    public int LIZIZ;

    @SerializedName("timestamp")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C0Q4C() {
        this(null, 0, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicLoadDuration(itemId=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", groups=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Q4C(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
