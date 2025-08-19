package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.02gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C696302gw {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("procNames")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("delayMillis")
    public long LIZJ = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncludeJavaStackOptParam{enable=");
        sb.append(this.LIZ);
        sb.append(", procNames=");
        sb.append(this.LIZIZ);
        sb.append(", delayMillis=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
