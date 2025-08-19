package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.01XY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XY {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("strategy")
    public List<C1984007j9> LIZIZ = new ArrayList();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1984007j9> LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePopupStallOptStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", strategy=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
