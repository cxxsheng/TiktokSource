package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.formatapi.experiment.FormatTopicTitleFontSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0prC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531870prC {
    public static final C1531870prC LIZ = new C1531870prC();
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static boolean LIZLLL;

    public static boolean LIZIZ() {
        if (!((C1531880prD) FormatTopicTitleFontSetting.LIZIZ.getValue()).LIZIZ()) {
            return false;
        }
        String strLIZ = LIZ();
        if (strLIZ != null && strLIZ.length() != 0 && new File(strLIZ).exists()) {
            return false;
        }
        return true;
    }

    public static String LIZ() {
        boolean z;
        Application application;
        boolean z2 = true;
        if (LIZIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return LIZIZ;
        }
        if (LIZJ.length() <= 0) {
            z2 = false;
        }
        if (z2) {
            return LIZJ;
        }
        try {
            application = ApplicationHolder.getApplication();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for11.FormatGeckoUtil", "getDefaultPath", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (application == null) {
            return "";
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application), CDNFetcher.DIR_NAME);
        ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
        String str = ((C1531880prD) FormatTopicTitleFontSetting.LIZIZ.getValue()).LIZ() + "?need_common_params=0";
        resourceLoaderUtils.getClass();
        LIZJ = file.getPath() + '/' + ResourceLoaderUtils.LIZLLL(str) + ".ttf";
        return LIZJ;
    }

    public static void LIZJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (LIZIZ() && !LIZLLL) {
            LIZLLL = true;
            try {
                ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
                TaskConfig taskConfig = new TaskConfig("");
                taskConfig.setLoadRetryTimes(1);
                taskConfig.setDynamic(1);
                taskConfig.setCdnUrl(((C1531880prD) FormatTopicTitleFontSetting.LIZIZ.getValue()).LIZ());
                CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
                customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.CDN));
                taskConfig.setDynamic(1);
                taskConfig.setLoaderConfig(customLoaderConfig);
                resourceLoaderServiceWith.loadAsync("", taskConfig, AFLambdaS389S0000000_31.get$arr$(13), AFLambdaS389S0000000_31.get$arr$(14));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for11.FormatGeckoUtil", "loadFontFromCDNAsync", "java/lang/Throwable", ProfileManager.VERSION);
                LIZLLL = false;
            }
        }
    }
}
