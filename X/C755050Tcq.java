package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileWriter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Tcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755050Tcq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str, String str2) {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(str2);
            } catch (Throwable th) {
                th = th;
                if (fileWriter2 == null) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            fileWriter.write(str);
            fileWriter.flush();
            IOUtils.close(fileWriter);
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.ut.FileUtils", "wrtfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileWriter2 != null) {
                IOUtils.close(fileWriter2);
            }
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            IOUtils.close(fileWriter2);
            throw th;
        }
    }
}
