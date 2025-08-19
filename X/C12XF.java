package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.12XF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XF {
    public static SharedPreferences LIZ() {
        if (!TextUtils.isEmpty("exciting_video_sp_default_table")) {
            try {
                return KevaSpAopHook.getSharedPreferences(((IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class)).getApplicationContext(), "exciting_video_sp_default_table", 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.pre34.SharedPreferenceUtils", "gsha1pre36", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
