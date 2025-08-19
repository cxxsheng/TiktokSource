package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import kotlin.jvm.internal.Ref;

/* renamed from: X.02jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C711102jK {
    public static final /* synthetic */ int LIZ = 0;

    static {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
            try {
                new Ref.IntRef();
                while (bufferedReader.read() > 0) {
                }
                Logger.debug();
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.pro28", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                    if (bufferedReader == null) {
                        return;
                    }
                    bufferedReader.close();
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
