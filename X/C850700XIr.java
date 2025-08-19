package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0XIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850700XIr {

    @SerializedName("paid_text")
    public final String LIZ;

    @SerializedName("desc_text")
    public final String LIZIZ;

    @SerializedName("hide_paid_text")
    public final Boolean LIZJ;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        String str = this.LIZ;
        if (str != null && str.length() > 0) {
            return true;
        }
        String str2 = this.LIZIZ;
        if (str2 != null && str2.length() > 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidTagModel(vipTagText=");
        sb.append(this.LIZ);
        sb.append(", normalTagText=");
        sb.append(this.LIZIZ);
        sb.append(", hidePaidText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C850700XIr(String str, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
    }
}
