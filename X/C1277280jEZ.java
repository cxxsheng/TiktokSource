package X;

import android.os.Process;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.text.SimpleDateFormat;

/* renamed from: X.0jEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277280jEZ {
    public final long LIZ = System.currentTimeMillis();
    public final int LIZIZ = Process.myTid();
    public final String LIZJ = ThreadMethodProxy.currentThread().getName();
    public final Throwable LIZLLL = new Throwable();
    public final String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time: ");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(this.LIZ)));
        sb.append(", tid: ");
        sb.append(this.LIZIZ);
        sb.append(", thread: ");
        sb.append(this.LIZJ);
        sb.append("\ndesc: ");
        sb.append(this.LJ);
        sb.append("\nstack: ");
        sb.append(Log.getStackTraceString(this.LIZLLL));
        return StringBuilderCache.release(sb);
    }

    public C1277280jEZ(String str) {
        this.LJ = str;
    }
}
