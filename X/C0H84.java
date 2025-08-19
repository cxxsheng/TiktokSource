package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H84, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H84 {
    public static String LIZIZ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                if (i != 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(list.get(i));
            }
            return sb.toString();
        }
        return null;
    }

    public static List<String> LIZ(Context context, String str) throws NoSuchAlgorithmException {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Signature[] signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
            if (signatureArr == null) {
                return null;
            }
            for (Signature signature : signatureArr) {
                byte[] byteArray = signature.toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(byteArray);
                    byte[] bArrDigest = messageDigest.digest();
                    char[] cArr = new char[32];
                    int i = 0;
                    for (int i2 = 0; i2 < 16; i2++) {
                        byte b = bArrDigest[i2];
                        int i3 = i + 1;
                        char[] cArr2 = C0H85.LIZ;
                        cArr[i] = cArr2[(b >>> 4) & 15];
                        i = i3 + 1;
                        cArr[i3] = cArr2[b & 15];
                    }
                    str2 = new String(cArr);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ac.group_onekey.ut.md51", "hexdig2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    str2 = null;
                }
                arrayList.add(str2);
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ac.group_onekey.ut.SignatureUtils", "getMd5Signs", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }
}
