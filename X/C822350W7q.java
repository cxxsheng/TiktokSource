package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0W7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822350W7q {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("degrade_config")
    public String[] LIZIZ;
    public List<C13LZ> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerDegradeConfig{open=");
        sb.append(this.LIZ);
        sb.append(", degradeConfig=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", degradeItems=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
