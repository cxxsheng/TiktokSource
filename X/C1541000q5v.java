package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.global.ResourceLoadType;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541000q5v {
    public static final C1531500pqb LIZ = new ILoaderDepender() { // from class: X.0pqb
        public ResourceLoaderService LIZ;

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final boolean checkIsExists(String str, String str2, String str3) {
            return false;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final void checkUpdate(TaskConfig taskConfig, List<String> list, OnUpdateListener onUpdateListener) {
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final void deleteChannel(TaskConfig taskConfig) {
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final String getGeckoOfflineDir(String str, String str2, String str3) {
            return "offlineX";
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final TaskConfig mergeConfig(Uri uri, TaskConfig taskConfig) {
            return taskConfig;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final String getSdkVersion() {
            return ILoaderDepender.DefaultImpls.getSdkVersion(this);
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final ResourceLoaderService getService() {
            ResourceLoaderService resourceLoaderService = this.LIZ;
            if (resourceLoaderService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("service");
            }
            return resourceLoaderService;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final void setService(ResourceLoaderService resourceLoaderService) {
            this.LIZ = resourceLoaderService;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final Map<String, String> getPreloadConfigs(String str, String str2) {
            return new LinkedHashMap();
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final long getChannelVersion(String str, String str2, String str3) {
            return ILoaderDepender.DefaultImpls.getChannelVersion(this, str, str2, str3);
        }
    };

    public static String LIZ(Context context, IResourceLoadStrategy iResourceLoadStrategy) {
        ResourceLoadType geckoType;
        boolean z;
        String str;
        if (iResourceLoadStrategy != null) {
            geckoType = iResourceLoadStrategy.getGeckoType();
        } else {
            geckoType = null;
        }
        if (geckoType == ResourceLoadType.GECKOX) {
            z = true;
        } else {
            z = false;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        if (z) {
            str = "offlineX";
        } else {
            str = BuiltinFetcher.BUILTIN_DIR;
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        String path = file.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "offlineDir.path");
        return path;
    }

    public static String LIZIZ(IResourceLoadDepend iResourceLoadDepend, boolean z) {
        String geckoLocalInfo;
        IResourceLoadStrategy resourceLoadStrategy;
        ResourceLoadType geckoType = null;
        if (iResourceLoadDepend != null && (resourceLoadStrategy = iResourceLoadDepend.getResourceLoadStrategy()) != null) {
            geckoType = resourceLoadStrategy.getGeckoType();
        }
        if (geckoType != ResourceLoadType.GECKOX) {
            if (z) {
                return "rifle_cn";
            }
            if (iResourceLoadDepend != null && (geckoLocalInfo = iResourceLoadDepend.getGeckoLocalInfo()) != null) {
                return geckoLocalInfo;
            }
            return "";
        }
        return "";
    }
}
