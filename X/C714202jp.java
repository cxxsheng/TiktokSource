package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C714202jp {
    public static final String LIZ(int i) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader.readLine();
                    Intrinsics.checkNotNullExpressionValue(line, "readLine(...)");
                    CloseableKt.closeFinally(bufferedReader, null);
                    return line;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.gc.GCCallbackReporterKt", "getThreadName", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = null;
                    }
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.gc.GCCallbackReporterKt", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
                return "Unknown";
            }
        } else {
            return "Unknown";
        }
    }
}
