package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;

/* renamed from: X.0jFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277740jFJ {
    public long LIZ;
    public int LIZIZ;
    public Thread LIZJ;
    public Throwable LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Record{time=");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(this.LIZ)));
        sb.append(", tid=");
        sb.append(this.LIZIZ);
        sb.append(", thread=");
        sb.append(this.LIZJ.getName());
        sb.append(", t=\n");
        sb.append(Log.getStackTraceString(this.LIZLLL));
        sb.append(", others='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
