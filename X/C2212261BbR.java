package X;

import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1BbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2212261BbR {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public ServiceInfo LJ;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceInfoWrapper{ip='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", type='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", port='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", serviceInfo=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
