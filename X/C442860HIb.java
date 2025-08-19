package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileInputStream;

/* renamed from: X.0HIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442860HIb {
    public static String LIZ;

    public static String LIZIZ() {
        String str = LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String LIZ() throws Throwable {
        String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            if (!TextUtils.isEmpty(LIZ)) {
                return LIZ;
            }
            String strLIZLLL = LIZLLL();
            LIZ = strLIZLLL;
            if (strLIZLLL != null) {
                return strLIZLLL;
            }
            return "";
        }
        return curProcessNameWithCache;
    }

    public static String LIZJ() {
        if (TextUtils.isEmpty(LIZ)) {
            LIZ = LIZLLL();
        }
        return LIZ;
    }

    public static String LIZLLL() throws Throwable {
        FileInputStream fileInputStream;
        int i;
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                byte[] bArr = new byte[64];
                do {
                    i = fileInputStream.read(bArr, 0, 64);
                    for (int i2 = 0; i2 < i; i2++) {
                        char c = (char) bArr[i2];
                        if (c != 0 && c != '\n') {
                            sb.append(c);
                        } else {
                            i = -1;
                            break;
                        }
                    }
                } while (i > 0);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.cr.uti.app96", "getProcessNameFromCmdline", "java/lang/Exception", ProfileManager.VERSION);
                C1265480ivX.LIZ(fileInputStream);
                return sb.toString();
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                C1265480ivX.LIZ(fileInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        C1265480ivX.LIZ(fileInputStream);
        return sb.toString();
    }

    public static boolean LJ(Context context) {
        if (C440580H9h.LIZ()) {
            return C709802j7.LIZJ(context);
        }
        return LJFF(context, LIZJ());
    }

    public static boolean LJFF(Context context, String str) {
        if (str == null || str.contains(Constants.COLON_SEPARATOR)) {
            return false;
        }
        if (context == null && (context = C1264990iuk.LJ()) == null) {
            return false;
        }
        if (str.equals(context.getPackageName())) {
            return true;
        }
        return str.equals(context.getApplicationInfo().processName);
    }
}
