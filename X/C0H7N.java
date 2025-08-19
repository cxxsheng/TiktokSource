package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileReader;

/* renamed from: X.0H7N, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7N {
    public static String LIZ() throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/cmdline"));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    String strTrim = line.trim();
                    if (!TextUtils.isEmpty(strTrim)) {
                        try {
                            bufferedReader.close();
                            return strTrim;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.alo.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                            return strTrim;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.alo.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    bufferedReader.close();
                    return null;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.alo.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedReader.close();
            return null;
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.alo.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
