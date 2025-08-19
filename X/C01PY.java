package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.01PY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PY {

    @SerializedName("item_id")
    public String LIZ;

    @SerializedName("groups")
    public List<C0Q5U> LIZIZ;

    public final List<C0Q5U> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationGroup(itemId=");
        sb.append(this.LIZ);
        sb.append(", groups=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PY(String str, List<C0Q5U> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
