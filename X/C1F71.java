package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1F71, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F71 {

    @SerializedName("btm")
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName("next_btm_list")
    public final List<C1F71> LIZLLL;

    @SerializedName("is_main")
    public final Boolean LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C1F71> LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm=");
        sb.append(this.LIZ);
        sb.append(" desc=");
        sb.append(this.LIZIZ);
        sb.append(" type=");
        sb.append(this.LIZJ);
        sb.append(" is_main=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1F71(String str, String str2, int i, List<C1F71> list, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = list;
        this.LJ = bool;
    }
}
