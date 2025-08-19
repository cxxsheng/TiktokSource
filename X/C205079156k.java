package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.156k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205079156k {

    @SerializedName("count")
    public int LIZ = 1;

    @SerializedName("group")
    public int LIZIZ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiNotice(count=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(int i) {
        this.LIZ = i;
    }

    public final void LIZJ(int i) {
        this.LIZIZ = i;
    }
}
