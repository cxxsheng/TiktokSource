package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.main.experiment.OptimizeBottomPublishIconSwitch;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.tool.IPublishIconResIdProvider;
import com.ss.android.ugc.aweme.tool.impl.defaultimpl.PublishIconResIdProviderDefaultImpl;
import com.ss.android.ugc.aweme.tools.external.hometab.config.PublishIconEnlargeExp;
import com.ss.android.ugc.aweme.tools.external.hometab.homeshot.HomeShotDynmaicIconConfig;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.ss.android.ugc.effectmanager.common.utils.MD5Utils;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12O2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12O2 {
    public static final Keva LIZ;
    public static String LIZIZ;
    public static HomeShotDynmaicIconConfig LIZJ;
    public static boolean LIZLLL;

    static {
        Keva repo = Keva.getRepo("home_shot_dynamic_icon");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = "";
    }

    public static void LIZLLL() {
        HomeShotDynmaicIconConfig homeShotDynmaicIconConfig;
        if (LIZJ == null) {
            C800630VMc.LIZ.getClass();
            if ((C800630VMc.LIZIZ & 16) != 16 || !LIZLLL) {
                LIZLLL = true;
                try {
                    homeShotDynmaicIconConfig = (HomeShotDynmaicIconConfig) SettingsManager.getInstance().getValue("dynamic_plus_icon_config", HomeShotDynmaicIconConfig.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.hom4.hom9.hom37", "ghom1sho6iccon", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    homeShotDynmaicIconConfig = null;
                }
                LIZJ = homeShotDynmaicIconConfig;
            }
        }
    }

    public static String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ);
        sb.append(File.separator);
        sb.append(MD5Utils.getMD5String(str));
        sb.append(".png");
        return StringBuilderCache.release(sb);
    }

    public static void LJ(Context context) {
        if (TextUtils.isEmpty(LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
            sb.append(File.separator);
            sb.append("icon_res");
            LIZIZ = StringBuilderCache.release(sb);
        }
    }

    public static String LIZIZ(boolean z) {
        String lightModeIconUrl;
        String lightModeIconMd5;
        LIZLLL();
        if (LIZJ == null) {
            return null;
        }
        LJ(AppContextManager.INSTANCE.getApplicationContext());
        HomeShotDynmaicIconConfig homeShotDynmaicIconConfig = LIZJ;
        Intrinsics.checkNotNull(homeShotDynmaicIconConfig);
        if (z) {
            lightModeIconUrl = homeShotDynmaicIconConfig.getDarkModelIconUrl();
            HomeShotDynmaicIconConfig homeShotDynmaicIconConfig2 = LIZJ;
            Intrinsics.checkNotNull(homeShotDynmaicIconConfig2);
            lightModeIconMd5 = homeShotDynmaicIconConfig2.getDrakModelIconMd5();
        } else {
            lightModeIconUrl = homeShotDynmaicIconConfig.getLightModeIconUrl();
            HomeShotDynmaicIconConfig homeShotDynmaicIconConfig3 = LIZJ;
            Intrinsics.checkNotNull(homeShotDynmaicIconConfig3);
            lightModeIconMd5 = homeShotDynmaicIconConfig3.getLightModeIconMd5();
        }
        if (!TextUtils.isEmpty(lightModeIconUrl) && !TextUtils.isEmpty(lightModeIconMd5)) {
            String strLIZJ = LIZJ(lightModeIconUrl);
            if (FileUtils.INSTANCE.checkFileExists(strLIZJ)) {
                TrackerAttributionWrapper.LIZLLL("prop_config_plus_icon", "com.ss.android.ugc.aweme.tools.external.hometab.homeshot.HomeShotDynamicIconHelper", "com.ss.android.ugc.aweme.tools.external.hometab.homeshot.HomeShotDynamicIconHelper", "mobDynamicIcon", "()V", "0");
                return strLIZJ;
            }
        }
        return null;
    }

    public static void LIZ(HomeShotDynmaicIconConfig homeShotDynmaicIconConfig, boolean z) {
        String lightModeIconUrl;
        String lightModeIconMd5;
        if (homeShotDynmaicIconConfig == null) {
            return;
        }
        if (z) {
            lightModeIconUrl = homeShotDynmaicIconConfig.getDarkModelIconUrl();
            lightModeIconMd5 = homeShotDynmaicIconConfig.getDrakModelIconMd5();
        } else {
            lightModeIconUrl = homeShotDynmaicIconConfig.getLightModeIconUrl();
            lightModeIconMd5 = homeShotDynmaicIconConfig.getLightModeIconMd5();
        }
        if (!TextUtils.isEmpty(lightModeIconUrl) && !TextUtils.isEmpty(lightModeIconMd5)) {
            String strLIZJ = LIZJ(lightModeIconUrl);
            if (TextUtils.isEmpty(strLIZJ)) {
                return;
            }
            File file = new File(strLIZJ);
            FileUtils fileUtils = FileUtils.INSTANCE;
            if (fileUtils.checkFileExists(strLIZJ)) {
                if (TextUtils.equals(MD5Utils.getFileMD5(file), lightModeIconMd5)) {
                    return;
                }
                if (fileUtils.checkFileExists(strLIZJ)) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strLIZJ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.hom4.hom9.hom16", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0KCT
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    super.onFailed(downloadInfo, baseException);
                }
            };
            DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
            AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(lightModeIconUrl);
            absDownloadTaskWith.name(file.getName());
            absDownloadTaskWith.savePath(LIZIZ);
            absDownloadTaskWith.LJJIJIL = true;
            absDownloadTaskWith.retryCount(downloadServiceManager.getRetryExpCount());
            absDownloadTaskWith.monitorScene("components_home_shot");
            absDownloadTaskWith.getClass();
            absDownloadTaskWith.mainThreadListener(absDownloadListener);
            absDownloadTaskWith.download();
        }
    }

    @JvmStatic
    public static final int LJFF(C12O3 c12o3, boolean z, boolean z2) {
        String strLIZIZ;
        int i;
        int i2;
        if (z2) {
            strLIZIZ = LIZIZ(false);
        } else if (!z) {
            strLIZIZ = LIZIZ(true);
        } else {
            strLIZIZ = LIZIZ(TiktokSkinHelper.isNightMode());
        }
        if (PublishIconEnlargeExp.LIZ() && ScreenInBurnStrategyV6Experiment.LIZ() && OptimizeBottomPublishIconSwitch.LIZ()) {
            i = R.drawable.__res_0x7f082442;
            i2 = R.drawable.__res_0x7f082446;
        } else if (PublishIconEnlargeExp.LIZ()) {
            i = R.drawable.__res_0x7f082441;
            i2 = R.drawable.__res_0x7f082445;
        } else if (ScreenInBurnStrategyV6Experiment.LIZ() && OptimizeBottomPublishIconSwitch.LIZ()) {
            i = R.drawable.__res_0x7f082443;
            i2 = R.drawable.__res_0x7f082447;
        } else {
            i = R.drawable.__res_0x7f082440;
            i2 = R.drawable.__res_0x7f082444;
        }
        if (z2) {
            IPublishIconResIdProvider iPublishIconResIdProviderLIZJ = PublishIconResIdProviderDefaultImpl.LIZJ();
            PublishIconEnlargeExp.LIZ();
            iPublishIconResIdProviderLIZJ.LIZIZ();
        } else if (z && !TiktokSkinHelper.isNightMode()) {
            IPublishIconResIdProvider iPublishIconResIdProviderLIZJ2 = PublishIconResIdProviderDefaultImpl.LIZJ();
            PublishIconEnlargeExp.LIZ();
            iPublishIconResIdProviderLIZJ2.LIZIZ();
        } else {
            IPublishIconResIdProvider iPublishIconResIdProviderLIZJ3 = PublishIconResIdProviderDefaultImpl.LIZJ();
            PublishIconEnlargeExp.LIZ();
            iPublishIconResIdProviderLIZJ3.LIZ();
            i = i2;
        }
        if (TextUtils.isEmpty(strLIZIZ)) {
            if (c12o3 != null) {
                c12o3.LJIJJLI(i);
            }
        } else if (c12o3 != null) {
            try {
                c12o3.LJJIJIIJIL(strLIZIZ);
                return i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.hom4.hom9.hom16", "sesho6icres4", "java/lang/Throwable", ProfileManager.VERSION);
                c12o3.LJIJJLI(i);
                return i;
            }
        }
        return i;
    }
}
