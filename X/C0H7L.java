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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0H7L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7L {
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

    public static List<String> LIZ(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
            ArrayList arrayList = new ArrayList();
            Signature[] signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
            if (signatureArr == null) {
                return null;
            }
            for (Signature signature : signatureArr) {
                arrayList.add(C0H83.LIZIZ(signature.toByteArray()));
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.com.ut.SignatureUtils", "getMd5Signs", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZJ(Context context, String str, String str2) {
        List<String> listLIZ;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && context != null && (listLIZ = LIZ(context, str)) != null) {
            ArrayList arrayList = (ArrayList) listLIZ;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (str2.equalsIgnoreCase((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
