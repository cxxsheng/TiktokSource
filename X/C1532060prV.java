package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0prV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532060prV {
    public static GeckoClient LIZ;
    public static String LIZIZ;

    public static String LJ() {
        String str = LIZIZ;
        if (str == null) {
            if (LJFF()) {
                str = "4ee200fab42b75907d88ff0d5b1ac4db";
            } else {
                str = "7f35ba5e229e7adad9f9181311bf2d22";
            }
            LIZIZ = str;
        }
        return str;
    }

    public static boolean LJFF() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String str = "local_test";
        boolean zAreEqual = Intrinsics.areEqual(appContextManager.getChannel(), "local_test");
        if (Intrinsics.areEqual(AppContextManager.getMainFunction(), "get_alpha_test_package") && Intrinsics.areEqual(appContextManager.getChannel(), "local_test")) {
            str = "online";
        }
        String string = Keva.getRepo("hybrid_debug_settings").getString("gecko_deployment", str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        boolean zAreEqual2 = Intrinsics.areEqual(string, "online");
        if (zAreEqual && !zAreEqual2) {
            return true;
        }
        return false;
    }

    public static GeckoClient LIZLLL() {
        boolean z;
        GeckoClient geckoClientCreate = LIZ;
        if (geckoClientCreate == null) {
            String serverDeviceId = TeaAgent.getServerDeviceId();
            if (serverDeviceId != null && serverDeviceId.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                GeckoGlobalConfig globalConfig = GeckoGlobalManager.inst().getGlobalConfig();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), "offlineX");
                GeckoConfig.Builder builder = new GeckoConfig.Builder(appContextManager.getApplicationContext());
                builder.host(globalConfig.getHost());
                builder.netStack(globalConfig.getNetWork());
                builder.statisticMonitor(globalConfig.getStatisticMonitor());
                builder.needServerMonitor(false);
                builder.allLocalAccessKeys(LJ());
                builder.appId(appContextManager.getAppId());
                builder.appVersion(appContextManager.getBussinessVersionName());
                builder.accessKey(LJ());
                builder.deviceId(serverDeviceId);
                builder.resRootDir(file);
                geckoClientCreate = GeckoClient.create(builder.build());
                if (geckoClientCreate != null) {
                    LIZ = geckoClientCreate;
                }
            }
            return null;
        }
        return geckoClientCreate;
    }

    public static void LIZ(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        LIZIZ("default", CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(channelName)), false);
    }

    public static String LIZJ(String targetFileName, String channelName) {
        GeckoConfig config;
        File resRootDir;
        String channelPath;
        Intrinsics.checkNotNullParameter(targetFileName, "targetFileName");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        GeckoClient geckoClientLIZLLL = LIZLLL();
        if (geckoClientLIZLLL == null || (config = geckoClientLIZLLL.getConfig()) == null || (resRootDir = config.getResRootDir()) == null || (channelPath = ResLoadUtils.getChannelPath(resRootDir, LJ(), channelName)) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channelPath);
        sb.append(File.separator);
        sb.append(targetFileName);
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String groupType, List channelList, boolean z) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(LJ(), channelList));
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        if (z) {
            optionCheckUpdateParams.setChannelUpdatePriority(3);
        }
        optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.01Vw
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onDownloadSuccess(UpdatePackage updatePackage) {
                super.onDownloadSuccess(updatePackage);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateStart(UpdatePackage updatePackage) {
                super.onUpdateStart(updatePackage);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                super.onCheckServerVersionFail(map, th);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                super.onCheckServerVersionSuccess(map, map2);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                super.onDownloadFail(updatePackage, th);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                super.onUpdateSuccess(updatePackage, j);
            }
        });
        GeckoClient geckoClientLIZLLL = LIZLLL();
        if (geckoClientLIZLLL != null) {
            geckoClientLIZLLL.checkUpdateMulti(groupType, mapMapOf, optionCheckUpdateParams);
        }
    }
}
