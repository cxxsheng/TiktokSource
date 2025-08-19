package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21722419t5 {
    public static boolean LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static volatile Boolean LIZJ = null;
    public static long LIZLLL = 0;
    public static boolean LJ = false;

    public static boolean LIZ(Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (LIZJ == null) {
            synchronized (C21722419t5.class) {
                if (LIZJ == null) {
                    if (!LJ) {
                        z = true;
                    }
                    LIZJ = Boolean.valueOf(z);
                }
            }
        }
        return LIZJ.booleanValue();
    }

    public static boolean LIZIZ(String str) {
        List<String> deepLinkActivities;
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null) {
            deepLinkActivities = iZlinkDependLIZ.getDeepLinkActivities();
        } else {
            deepLinkActivities = null;
        }
        if (C1255740ifp.LIZ(deepLinkActivities)) {
            return true;
        }
        Iterator<String> it = deepLinkActivities.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static String LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Uri.parse(str).buildUpon().appendQueryParameter("_zlink_from_applink", ProfileManager.VERSION).build().toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.CommonUtils", "markFromAppLink", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return str;
    }
}
