package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HL8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL8 {
    public static File LIZ;
    public static File LIZIZ;
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());

    @JvmStatic
    public static final void LIZ(String str) {
        File file;
        BufferedWriter bufferedWriter;
        String strRelease;
        File file2;
        Intrinsics.checkNotNullParameter(str, "str");
        if (!C017F.LIZ()) {
            return;
        }
        if (LIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.isDirectory()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getParent());
                sb2.append("/ad_log/");
                strRelease = StringBuilderCache.release(sb2);
                if (LIZ == null) {
                    File file3 = new File(strRelease);
                    LIZ = file3;
                    if (!file3.exists() && (file2 = LIZ) != null) {
                        file2.mkdir();
                    }
                }
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            sb.append("/log.txt");
            LIZIZ = new File(StringBuilderCache.release(sb));
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                try {
                    File file4 = LIZIZ;
                    if ((file4 == null || !file4.exists()) && (file = LIZIZ) != null) {
                        file.createNewFile();
                    }
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(LIZIZ, true)));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.log.adl2", "apl", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            if (bufferedWriter2 != null) {
            }
            throw th;
        }
        try {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('\n');
            sb3.append(LIZJ.format(new Date()));
            sb3.append(' ');
            sb3.append(str);
            bufferedWriter.write(StringBuilderCache.release(sb3));
            bufferedWriter.close();
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.log.adl2", "apl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (bufferedWriter2 != null) {
                bufferedWriter2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            try {
                bufferedWriter2.close();
                throw th;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ad.ba.log.adl2", "apl", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                throw th;
            }
        }
    }
}
