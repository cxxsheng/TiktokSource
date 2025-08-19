package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import org.json.JSONObject;

/* renamed from: X.0iIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241440iIl {
    public static void LIZIZ(File file, JSONObject jSONObject) throws Throwable {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            Throwable th = null;
            try {
                bufferedWriter.write(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                CloseableKt.closeFinally(bufferedWriter, null);
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.bd.ap.one1.met3.bas1.do.MetaZipChecker", "saveJsonToFile", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(bufferedWriter, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.met3.bas1.do.MetaZipChecker", "saveJsonToFile", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static File LIZ(String str, String str2, String str3) {
        return FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(new File(str), str2), str3), "current.json");
    }
}
