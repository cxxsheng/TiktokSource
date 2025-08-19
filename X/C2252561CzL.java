package X;

import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginInfoData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.VmSdk;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252561CzL {
    public static String LIZ() {
        ILive live;
        String liveCoreVersion;
        String string;
        String str;
        Long lValueOf;
        String serverDeviceId = AppLog.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        String pluginSdkVer = null;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig();
        if (LiveOuterService.LLLLLLIL() != null) {
            live = LiveOuterService.LLLLLLIL().getLive();
        } else {
            live = null;
        }
        if (C459390Ht8.LIZ == null) {
            synchronized (C459390Ht8.class) {
                if (C459390Ht8.LIZ == null) {
                    C459390Ht8.LIZ = C459390Ht8.LIZJ();
                }
            }
        }
        String str2 = C459390Ht8.LIZ;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UserId: ");
        sb2.append(AccountProxyService.userService().getCurUserId());
        sb.append(StringBuilderCache.release(sb2));
        sb.append("\n");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DeviceId: ");
        sb3.append(serverDeviceId);
        sb.append(StringBuilderCache.release(sb3));
        sb.append("\n");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("UpdateVersionCode: ");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        sb4.append(appContextManager.getUpdateVersionCode());
        sb.append(StringBuilderCache.release(sb4));
        sb.append("\n");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Channel: ");
        sb5.append(appContextManager.getChannel());
        sb.append(StringBuilderCache.release(sb5));
        sb.append("\n");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("GitSHA: ");
        sb6.append(appContextManager.getGitSHA());
        sb.append(StringBuilderCache.release(sb6));
        sb.append("\n");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("VESDK: ");
        sb7.append(iAVSettingsServiceAvsettingsConfig.getVESDKVersion());
        sb.append(StringBuilderCache.release(sb7));
        sb.append("\n");
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("EffectSdk: ");
        sb8.append(iAVSettingsServiceAvsettingsConfig.getEffectVersion());
        sb.append(StringBuilderCache.release(sb8));
        sb.append("\n");
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("CloudAlbumSdk: ");
        sb9.append(iAVSettingsServiceAvsettingsConfig.getCloudAlbumVersion());
        sb.append(StringBuilderCache.release(sb9));
        sb.append("\n");
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("ILASDK: ");
        sb10.append(iAVSettingsServiceAvsettingsConfig.getILASDKVersion());
        sb.append(StringBuilderCache.release(sb10));
        sb.append("\n");
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("LiveCore: ");
        if (live == null) {
            liveCoreVersion = "";
        } else {
            liveCoreVersion = live.getLiveCoreVersion();
        }
        sb11.append(liveCoreVersion);
        sb.append(StringBuilderCache.release(sb11));
        sb.append("\nAnnieX: 9.2.0\n");
        StringBuilder sb12 = new StringBuilder("v");
        String bussinessVersionName = appContextManager.getBussinessVersionName();
        if (bussinessVersionName == null) {
            bussinessVersionName = "1.0";
        }
        sb12.append(bussinessVersionName);
        if (appContextManager.isPreinstall() && ToolUtils.isHuaweiDevice()) {
            string = "v".concat(bussinessVersionName);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            sb12.append(" Build ");
            sb12.append(appContextManager.getChannel());
            sb12.append("_");
            sb12.append(C468000IGt.LIZIZ(appContextManager.getApplicationContext()).LIZ("release_build", ""));
            string = sb12.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        sb.append(string);
        sb.append("\nVmsdkAndroid: ");
        sb.append(VmSdk.getVmsdkAndroidVersion());
        sb.append("\n");
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("HostAbi: ");
        sb13.append(str2);
        if (Intrinsics.areEqual("arm64-v8a", str2)) {
            str = "(64 bit)";
        } else {
            str = "(32 bit)";
        }
        sb13.append(str);
        sb.append(StringBuilderCache.release(sb13));
        sb.append("TTNetVersion: 4.2.243.8-douyin");
        OldPluginService.createIPluginServicebyMonsterPlugin(false);
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        miniAppPluginSelector.getClass();
        int pluginVersion = MiniAppPluginSelector.LIZ(bizType).getPluginVersion();
        if (pluginVersion > 0) {
            sb.append("\n");
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("MicroAppVersionCode: ");
            sb14.append(pluginVersion);
            sb.append(StringBuilderCache.release(sb14));
        }
        sb.append("\n");
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("CJSDK: ");
        PluginInfoData pluginInfoDataLJIIIZ = CJApiServiceImpl.LJIIJ().LJIIIZ();
        StringBuilder sb16 = StringBuilderCache.get();
        if (pluginInfoDataLJIIIZ != null) {
            lValueOf = Long.valueOf(pluginInfoDataLJIIIZ.getPluginVerCodeHost());
        } else {
            lValueOf = null;
        }
        sb16.append(lValueOf);
        sb16.append('(');
        if (pluginInfoDataLJIIIZ != null) {
            pluginSdkVer = pluginInfoDataLJIIIZ.getPluginSdkVer();
        }
        sb16.append(pluginSdkVer);
        sb16.append(')');
        sb15.append(StringBuilderCache.release(sb16));
        sb.append(StringBuilderCache.release(sb15));
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
