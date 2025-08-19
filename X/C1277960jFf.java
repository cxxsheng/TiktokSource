package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277960jFf {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("procNames")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("delayMillis")
    public long LIZJ = 8000;

    @SerializedName("enableTest")
    public boolean LIZLLL = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FixScudoMemoryLeakParam{enable=");
        sb.append(this.LIZ);
        sb.append(", procNames=");
        sb.append(this.LIZIZ);
        sb.append(", delayMillis=");
        sb.append(this.LIZJ);
        sb.append(", enableTest=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
