package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439950H6w {
    public static boolean LIZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv251", "isapp2ava", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
