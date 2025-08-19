package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.usergrowth.ApkUtil;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.0HTG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTG {
    public static String LIZ(String str) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            long length = randomAccessFile.length() - 2;
            randomAccessFile.seek(length);
            int i = (randomAccessFile.read() & 255) | ((randomAccessFile.read() & 255) << 8);
            if (i == 0) {
                randomAccessFile.close();
                return null;
            }
            randomAccessFile.seek(length - i);
            byte[] bArr = new byte[i];
            randomAccessFile.read(bArr);
            return new String(bArr);
        } finally {
            randomAccessFile.close();
        }
    }

    public static String LIZIZ(String str) {
        String strLIZIZ;
        try {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.use88.ApkCommentUtils", "getAppTrackInfoFromApkSignBlock", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (TextUtils.isEmpty(str)) {
                strLIZIZ = "";
            } else {
                strLIZIZ = ApkUtil.LIZIZ(str);
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                return LIZ(str);
            }
            return strLIZIZ;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.use88.ApkCommentUtils", "getComment", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return "";
        }
    }
}
