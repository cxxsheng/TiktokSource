package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Xe6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857750Xe6 {
    public static void LIZ(File file) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chmod 777 ");
            sb.append(file.getAbsolutePath());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), StringBuilderCache.release(sb));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.fil.FileUtils$Companion", "chmodFile", "java/io/IOException", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("FileUtils", e, "chmodFile failed:", new Object[0]);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static String LIZIZ(File file) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            new Ref.ObjectRef();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    bufferedReader.close();
                    String string = sb.toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "sbf.toString()");
                    try {
                        bufferedReader.close();
                        return string;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.os.com.fil.FileUtils$Companion", "readFileContent", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return string;
                    }
                }
            }
        } catch (IOException e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(e, "c.b.os.com.fil.FileUtils$Companion", "readFileContent", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.os.com.fil.FileUtils$Companion", "readFileContent", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "sbf.toString()");
            return string2;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.os.com.fil.FileUtils$Companion", "readFileContent", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
            throw th;
        }
    }
}
