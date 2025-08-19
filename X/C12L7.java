package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12L7, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12L7 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJ;
    public long LJFF;

    public final String toString() {
        String strRelease;
        String strRelease2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"path\":\"");
        sb.append(this.LIZ);
        String strRelease3 = "";
        if ("0".equals(this.LIZIZ)) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\", \"code\":\"");
            sb2.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (TextUtils.isEmpty(this.LIZJ)) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("\", \"msg\":\"");
            sb3.append(this.LIZJ);
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        if (this.LJFF != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("\", \"time\":\"");
            sb4.append(this.LJFF);
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        sb.append("\", \"latency\":\"");
        sb.append(this.LJ);
        sb.append("\", \"id\":\"");
        sb.append(this.LIZLLL);
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }
}
