package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jBD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1275200jBD {
    public final String LIZ;
    public List<Integer> LIZIZ = new ArrayList();
    public List<Long> LIZJ = new ArrayList();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuClusterInfo{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", affectedCpuList=");
        sb.append(this.LIZIZ);
        sb.append(", freqList=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1275200jBD(String str) {
        this.LIZ = str;
    }
}
