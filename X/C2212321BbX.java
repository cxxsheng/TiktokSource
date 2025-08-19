package X;

import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1BbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2212321BbX {
    public final int LIZ;
    public final ServiceInfo LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public C2212321BbX() {
        throw null;
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        ServiceInfo serviceInfo = this.LIZIZ;
        if (serviceInfo == null) {
            string = "";
        } else {
            string = serviceInfo.toString();
        }
        sb.append(string);
        sb.append(", type=");
        sb.append(this.LIZ);
        sb.append(", what=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", msg=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C2212321BbX(ServiceInfo serviceInfo, int i) {
        this.LIZ = 1;
        this.LIZIZ = serviceInfo;
        this.LIZJ = -1;
        this.LIZLLL = i;
        this.LJ = "";
    }
}
