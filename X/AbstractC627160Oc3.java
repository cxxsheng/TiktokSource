package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.AVLog;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0Oc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC627160Oc3 {
    public static final String LIZIZ = AbstractC627160Oc3.class.getSimpleName();
    public int LIZ;

    public abstract boolean LIZ();

    public abstract int LIZJ();

    public abstract void LIZLLL();

    public static void LIZIZ(String str, Throwable th) {
        String str2 = LIZIZ;
        if (th != null) {
            if (th instanceof InvocationTargetException) {
                th = ((InvocationTargetException) th).getTargetException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" stack: ");
            sb.append(Log.getStackTraceString(th));
            str = StringBuilderCache.release(sb);
        }
        AVLog.ioe(str2, str);
    }
}
