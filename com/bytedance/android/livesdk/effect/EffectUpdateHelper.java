package com.bytedance.android.livesdk.effect;

import X.C14WC;
import X.C1606010rmm;
import com.GlobalProxyLancet;
import com.bef.effectsdk.effectupdate.EffectUpdateRunner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes43.dex */
public final class EffectUpdateHelper {
    public static final C14WC Companion = new Object() { // from class: X.14WC
    };

    public final void initEffect() {
        if (LiveFlavorUtils.isDouyinOrHuoshan && new SSettingKey<Boolean>() { // from class: X.0OmT
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            IHostContext iHostContextAppContext = C1606010rmm.LIZIZ.appContext();
            String serverDeviceId = iHostContextAppContext.getServerDeviceId();
            int iAppId = iHostContextAppContext.appId();
            String versionName = iHostContextAppContext.getVersionName();
            try {
                EffectUpdateRunner.instance().setDebugMode(false).setDeviceID(serverDeviceId).setAppID(iAppId).setAppVersion(versionName).build(iHostContextAppContext.context());
                ALogger.d("EffectUpdateHelper", "isDebugMode:false  deviceId:" + serverDeviceId + "  appId:" + iAppId + "  appVersion:" + versionName);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ef.eff35", "inef", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                ALogger.e("EffectUpdateHelper", "EffectUpdateRunner error: " + th);
            }
        }
    }
}
