package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1BOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2208251BOa {

    @SerializedName("tab_id")
    public String LIZ;

    @SerializedName("is_show")
    public final Boolean LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C2208251BOa() {
        this(null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditHomeTabData(tabId=");
        sb.append(this.LIZ);
        sb.append(", isShow=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2208251BOa(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
