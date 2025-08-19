package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* renamed from: X.0HHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442610HHc {
    public static volatile String LIZ;
    public static volatile String LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile List<String> LJ = new ArrayList();
    public static volatile List<String> LJFF = new ArrayList();
    public static volatile boolean LJI = false;
    public static volatile List<Pattern> LJII = new ArrayList();
    public static volatile List<String> LJIIIIZZ = new CopyOnWriteArrayList();

    public static boolean LIZIZ(Context context) {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            try {
                new StringBuilder();
                if (new File(O.C(absolutePath, "/ttnet_boe.flag")).exists()) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.uti.boe2", "isBoeProxyEnabledByBoeFlag", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        return false;
    }

    public static String LIZ(Context context) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open("ttnet_config.json");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            String str = new String(bArr, "UTF-8");
            try {
                inputStreamOpen.close();
                return str;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.uti.boe2", "gconfass", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.uti.boe2", "gconfass", "java/lang/Throwable", ProfileManager.VERSION);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        return "";
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.uti.boe2", "gconfass", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return "";
                    }
                }
                return "";
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        throw th2;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.uti.boe2", "gconfass", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th2;
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.content.Context r11, java.lang.String r12, java.util.List<com.bytedance.retrofit2.client.Header> r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C442610HHc.LIZJ(android.content.Context, java.lang.String, java.util.List):java.lang.String");
    }
}
