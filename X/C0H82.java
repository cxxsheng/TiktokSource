package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H82, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H82 {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static List<String> LIZ(Context context, String str) throws NoSuchAlgorithmException {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
            ArrayList arrayList = new ArrayList();
            Signature[] signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
            if (signatureArr != null) {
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
                            char[] cArr2 = LIZ;
                            cArr[i] = cArr2[(b >>> 4) & 15];
                            i = i3 + 1;
                            cArr[i3] = cArr2[b & 15];
                        }
                        str2 = new String(cArr);
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        CatcherTrace.reportThrowable(null, "c.s.a.lar1.SignatureUtils", "a", "java/lang/Exception", ProfileManager.VERSION);
                        str2 = null;
                    }
                    arrayList.add(str2);
                }
                return arrayList;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
