package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599240NVn {
    public static Forest LIZ;

    @JvmStatic
    public static final long LIZ(String channel) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String absolutePath;
        String str;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext)) != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) != null) {
            File file = new File(absolutePath, "offlineX");
            ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
            if (!eCBaseHostService.getIECHostAppInfo().isDebug() && !eCBaseHostService.getIECHostAppInfo().isLocalTest()) {
                str = "5fb33cde3ebff01c8433ddc22aac0816";
            } else {
                str = "36723dc3e85a23e701d1697d57de07ed";
            }
            Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(file, str, channel);
            if (latestChannelVersion != null) {
                return latestChannelVersion.longValue();
            }
            return -1L;
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Forest LIZIZ(Context context) {
        String str;
        long j;
        String str2;
        IECHostAppInfo iECHostAppInfo;
        String appId;
        Intrinsics.checkNotNullParameter(context, "context");
        Forest forest = LIZ;
        if (forest == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            Application application = (Application) applicationContext;
            ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
            if (!eCBaseHostService.getIECHostAppInfo().isDebug() && !eCBaseHostService.getIECHostAppInfo().isLocalTest()) {
                str = "5fb33cde3ebff01c8433ddc22aac0816";
            } else {
                str = "36723dc3e85a23e701d1697d57de07ed";
            }
            try {
                appId = eCBaseHostService.getIECHostAppInfo().getAppId();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.sl.for2.sli19", "cecfor5", "java/lang/Throwable", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(th);
            }
            if (appId != null && appId.length() > 0) {
                j = Long.parseLong(appId);
            } else {
                j = 0;
            }
            String str3 = "gecko.zijieapi.com";
            if (HybridAppInfoService.INSTANCE.isToutiao()) {
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null && (iECHostAppInfo = iECHostService.getIECHostAppInfo()) != null && (iECHostAppInfo.isDebug() || iECHostAppInfo.isLocalTest())) {
                    str2 = "webofflinex_debug/live";
                } else {
                    str2 = "webofflinex/live";
                }
            } else {
                str2 = "offlineX";
            }
            ECBaseHostService eCBaseHostService2 = ECBaseHostService.INSTANCE;
            String appVersionName = eCBaseHostService2.getIECHostAppInfo().getAppVersionName();
            String str4 = "";
            if (appVersionName == null) {
                appVersionName = "";
            }
            String serverDeviceId = eCBaseHostService2.getIECHostAppInfo().getServerDeviceId();
            if (serverDeviceId != null) {
                str4 = serverDeviceId;
            }
            forest = new Forest(application, new ForestConfig(str3, new GeckoConfig(j, GeckoXAdapter.INVALID_BUCKET_ID, str2, appVersionName, str4, "cn", true), null, 4, 0 == true ? 1 : 0));
            GeckoConfig geckoConfigLIZ = forest.getConfig().LIZ(str);
            if (geckoConfigLIZ != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(geckoConfigLIZ.getOfflineDir())) {
                GeckoConfig geckoConfig = forest.getConfig().getGeckoConfig();
                if (geckoConfig != null) {
                    geckoConfig.LIZJ = geckoConfigLIZ.getOfflineDir();
                }
                GeckoConfig geckoConfig2 = forest.getConfig().getGeckoConfig();
                if (geckoConfig2 != null) {
                    geckoConfig2.setRelativePath(geckoConfigLIZ.isRelativePath());
                }
            }
            GeckoConfig geckoConfig3 = forest.getConfig().getGeckoConfig();
            if (geckoConfig3 != null) {
                geckoConfig3.LIZIZ = str;
            }
            LIZ = forest;
        }
        return forest;
    }
}
