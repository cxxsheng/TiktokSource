package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.core.fastloader.FastLoaderManager;
import com.ss.android.ugc.core.fastloader.cache.CacheDataWrap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335931GPc {
    public final String LIZ;

    public C2335931GPc(String spName) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        this.LIZ = spName;
    }

    public final CacheDataWrap LIZ(String requestKey) {
        String string;
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Context context = FastLoaderManager.INSTANCE.getContext();
        if (context != null) {
            String spName = this.LIZ;
            Intrinsics.checkNotNullParameter(spName, "spName");
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, spName, 0);
            String str = "";
            if (sharedPreferences != null && (string = sharedPreferences.getString(requestKey, "")) != null) {
                str = string;
            }
            try {
                if (C2335941GPd.LIZ == null) {
                    C2335941GPd.LIZ = new Gson();
                }
                CacheDataWrap cacheDataWrap = (CacheDataWrap) C2335941GPd.LIZ.fromJson(str, CacheDataWrap.class);
                if (cacheDataWrap != null) {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(cacheDataWrap.LIZJ);
                    if (C2335941GPd.LIZ == null) {
                        C2335941GPd.LIZ = new Gson();
                    }
                    cacheDataWrap.LIZ = C2335941GPd.LIZ.fromJson(cacheDataWrap.LIZIZ, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    return cacheDataWrap;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.co.fastloader.ca.DiskCacheDataSource", "paj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
