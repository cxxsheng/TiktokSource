package X;

import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.gkfs.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561060qcH {
    public final AtomicInteger LIZ = new AtomicInteger(-1);
    public final int LIZIZ = hashCode();

    public final String LIZJ(int i, String str, String str2) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZIZ);
        sb.append("][");
        sb.append(str);
        sb.append("][");
        sb.append(i);
        sb.append(']');
        if (UtilsKt.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(']');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(C1561060qcH c1561060qcH, String str, String str2, int i, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            i = c1561060qcH.LIZ.get();
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        String strLIZJ = c1561060qcH.LIZJ(i, str, str2);
        if (z) {
            GeckoLogger.LIZIZ("gkfs-debug-tag", strLIZJ);
        }
        UtilsKt.LIZ();
    }

    public static void LIZLLL(C1561060qcH c1561060qcH, String str, String str2, int i, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            i = c1561060qcH.LIZ.get();
        }
        if ((i2 & 16) != 0) {
            z = true;
        }
        String strLIZJ = c1561060qcH.LIZJ(i, str, str2);
        if (z) {
            GeckoLogger.LJI("gkfs-debug-tag", strLIZJ, null);
        }
        UtilsKt.LIZ();
    }

    public static void LIZIZ(C1561060qcH c1561060qcH, String str, String str2, Throwable th, boolean z, int i) {
        int i2;
        if ((i & 4) != 0) {
            i2 = c1561060qcH.LIZ.get();
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        String strLIZJ = c1561060qcH.LIZJ(i2, str, str2);
        if (z) {
            GeckoLogger.LIZLLL("gkfs-debug-tag", strLIZJ, th);
        }
        UtilsKt.LIZ();
    }
}
