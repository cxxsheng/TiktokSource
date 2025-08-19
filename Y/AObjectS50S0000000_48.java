package Y;

import android.os.Build;
import android.util.SparseArray;
import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.ShortcutProxyActivity;
import com.ss.android.ugc.aweme.services.MiniGameMergeLauncherServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes44.dex */
public class AObjectS50S0000000_48 implements Function0 {
    public final int $t;

    public static final Object invoke$10(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/huoshan/3b53b628-33dc-4b2c-9fae-31756d7fcf9e.html";
    }

    public static final Object invoke$11(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fdraft%2Fdouyin_search_agreement%2Fapp_permissions.html&hide_nav_bar=1";
    }

    public static final Object invoke$12(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "https://aweme.snssdk.com/falcon/douyin/agreements/?aid=6864032367200176136&hide_nav_bar=1&hide_nav_bar=1";
    }

    public static final Object invoke$13(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "https://api.amemv.com/draft/douyin_agreement/agreements.html?hide_nav_bar=1";
    }

    public static final Object invoke$14(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fdraft%2Fdouyin_search_agreement%2Fuser_service_contract.html&hide_nav_bar=1";
    }

    public static final Object invoke$15(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "https://www.douyin.com/falcon/douyin_falcon/user_agreement/";
    }

    public static final Object invoke$16(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return "Douyin";
    }

    public static final Object invoke$3(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.TRUE;
    }

    public static final Object invoke$4(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.FALSE;
    }

    public static final Object invoke$5(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.TRUE;
    }

    public static final Object invoke$6(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.FALSE;
    }

    public static final Object invoke$7(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.FALSE;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            default:
                return null;
        }
    }

    public static final Object invoke$18(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.FALSE;
    }

    public static final Object invoke$19(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.TRUE;
    }

    public static final Object invoke$9(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return Boolean.FALSE;
    }

    public AObjectS50S0000000_48(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return new BdpHostInfo() { // from class: X.1D5X
            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final SparseArray<String> extraInfo() {
                return null;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppId() {
                return "2329";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppName() {
                return "douyin_lite";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDevicePlatform() {
                return "Android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFeedbackKey() {
                return "douyin_lite-android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFileProvider() {
                return "com.ss.android.ugc.aweme.lite.fileprovider";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUaName() {
                return "";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getOsVersion() {
                return Build.VERSION.RELEASE;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final boolean isDebugMode() {
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final long getHostStartUpElapsedRealtime() {
                return C997103oM.LIZ.LJIIIIZZ;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getInstallId() {
                return DeviceidManager.INSTANCE.tryGetInstallId();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getShortcutClassName() {
                return ShortcutProxyActivity.class.getName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getHostAbi() {
                return MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).getHostAbi();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getPluginVersion() {
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                return String.valueOf(MiniAppPluginSelector.LIZ(bizType).getPluginVersionInCurrentProcess());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDeviceId(String str) {
                return DeviceidManager.INSTANCE.tryGetDeviceId();
            }
        };
    }

    public static final Object invoke$1(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return new BdpHostInfo() { // from class: X.1D5W
            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final SparseArray<String> extraInfo() {
                return null;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppName() {
                return "aweme_hotsoon";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDevicePlatform() {
                return "Android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFeedbackKey() {
                return "aweme-android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUaName() {
                return "";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getOsVersion() {
                return Build.VERSION.RELEASE;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final boolean isDebugMode() {
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppId() {
                return String.valueOf(C1271920j5v.LIZ);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final long getHostStartUpElapsedRealtime() {
                return C997103oM.LIZ.LJIIIIZZ;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getInstallId() {
                return DeviceidManager.INSTANCE.tryGetInstallId();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getShortcutClassName() {
                return ShortcutProxyActivity.class.getName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getHostAbi() {
                return MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).getHostAbi();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFileProvider() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getHostApplication().getPackageName());
                sb.append(".fileprovider");
                return StringBuilderCache.release(sb);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getPluginVersion() {
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                return String.valueOf(MiniAppPluginSelector.LIZ(bizType).getPluginVersionInCurrentProcess());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDeviceId(String str) {
                return DeviceidManager.INSTANCE.tryGetDeviceId();
            }
        };
    }

    public static final Object invoke$17(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return AppContextManager.INSTANCE.getAppName();
    }

    public static final Object invoke$2(AObjectS50S0000000_48 aObjectS50S0000000_48) {
        return new BdpHostInfo() { // from class: X.1D5V
            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final SparseArray<String> extraInfo() {
                return null;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppName() {
                return "Douyin";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDevicePlatform() {
                return "Android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFeedbackKey() {
                return "aweme-android";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUaName() {
                return "";
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final boolean isDebugMode() {
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getOsVersion() {
                return Build.VERSION.RELEASE;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getAppId() {
                return String.valueOf(C1271920j5v.LIZ);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final long getHostStartUpElapsedRealtime() {
                return C997103oM.LIZ.LJIIIIZZ;
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getInstallId() {
                return DeviceidManager.INSTANCE.tryGetInstallId();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getShortcutClassName() {
                return ShortcutProxyActivity.class.getName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionName() {
                return AppContextManager.INSTANCE.getVersionName();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getHostAbi() {
                return MiniGameMergeLauncherServiceImpl.createMiniGameLauncherServicebyMonsterPlugin(false).getHostAbi();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getUpdateVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getVersionCode() {
                return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getFileProvider() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getHostApplication().getPackageName());
                sb.append(".fileprovider");
                return StringBuilderCache.release(sb);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getPluginVersion() {
                MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
                BizType bizType = BizType.MINI_GAME;
                miniAppPluginSelector.getClass();
                return String.valueOf(MiniAppPluginSelector.LIZ(bizType).getPluginVersionInCurrentProcess());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo
            public final String getDeviceId(String str) {
                return DeviceidManager.INSTANCE.tryGetDeviceId();
            }
        };
    }
}
