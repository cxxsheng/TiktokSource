package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.initializer.depend.global.ResourceLoadType;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542120q7j {
    public static final ConcurrentHashMap<String, InterfaceC1542170q7o> LIZ = new ConcurrentHashMap<>();
    public static final C1531490pqa LIZIZ = new ILoaderDepender() { // from class: X.0pqa
        public ResourceLoaderService LIZ;

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final boolean checkIsExists(String rootDir, String accessKey, String channel) {
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            Intrinsics.checkNotNullParameter(channel, "channel");
            return false;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final void checkUpdate(TaskConfig config, List<String> channelList, OnUpdateListener onUpdateListener) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(channelList, "channelList");
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final void deleteChannel(TaskConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final String getGeckoOfflineDir(String offlineDir, String accessKey, String relativePath) {
            Intrinsics.checkNotNullParameter(offlineDir, "offlineDir");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            return "offlineX";
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final TaskConfig mergeConfig(Uri uri, TaskConfig config) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(config, "config");
            return config;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final String getSdkVersion() {
            return ILoaderDepender.DefaultImpls.getSdkVersion(this);
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final ResourceLoaderService getService() {
            ResourceLoaderService resourceLoaderService = this.LIZ;
            if (resourceLoaderService != null) {
                return resourceLoaderService;
            }
            Intrinsics.throwUninitializedPropertyAccessException("service");
            return null;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final void setService(ResourceLoaderService resourceLoaderService) {
            Intrinsics.checkNotNullParameter(resourceLoaderService, "<set-?>");
            this.LIZ = resourceLoaderService;
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final Map<String, String> getPreloadConfigs(String offlineDir, String accessKey) {
            Intrinsics.checkNotNullParameter(offlineDir, "offlineDir");
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            return new LinkedHashMap();
        }

        @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender
        public final long getChannelVersion(String str, String str2, String str3) {
            return ILoaderDepender.DefaultImpls.getChannelVersion(this, str, str2, str3);
        }
    };

    public static String LIZIZ() {
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
            return "6c507afda59a1a4ebbf84bc4c22bedfe";
        }
        return "7f1bcc65f5982d90add0bc3a3f73eda6";
    }

    public static String LIZJ(Context appContext, InterfaceC1542300q81 interfaceC1542300q81) {
        ResourceLoadType geckoType;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (interfaceC1542300q81 != null) {
            geckoType = interfaceC1542300q81.getGeckoType();
        } else {
            geckoType = null;
        }
        if (geckoType == ResourceLoadType.GECKOX) {
            z = true;
        } else {
            z = false;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContext);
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
        Intrinsics.checkNotNullExpressionValue(path, "offlineDir.path");
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig LIZ(android.content.Context r9, X.InterfaceC1542170q7o r10, boolean r11) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r2 = 0
            if (r10 == 0) goto Lcc
            java.lang.String r1 = "placeholder"
            if (r11 == 0) goto Lb2
            com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy r0 = r10.getResourceLoadStrategy()
            java.lang.String r7 = LIZJ(r9, r0)
        L14:
            com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig r5 = new com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig
            if (r11 == 0) goto L9c
            java.lang.String r6 = LIZIZ()
        L1c:
            com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy r0 = r10.getResourceLoadStrategy()
            if (r0 == 0) goto L26
            com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender r8 = r0.LIZ
            if (r8 != 0) goto L28
        L26:
            X.0pqa r8 = X.C1542120q7j.LIZIZ
        L28:
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r9)
            java.lang.String r1 = r0.getAbsolutePath()
            java.lang.String r0 = "context.filesDir.absolutePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r10 = 0
            r4 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r1, r10, r4, r2)
            r1 = 1
            if (r0 != 0) goto L9a
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()
            java.lang.String r3 = r0.getPath()
            java.lang.String r0 = "getExternalStorageDirectory().path"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r3, r10, r4, r2)
            if (r0 != 0) goto L9a
            r9 = 1
        L52:
            r5.<init>(r6, r7, r8, r9, r10)
            X.0q8A r2 = X.C1542390q8A.LIZ
            com.bytedance.android.sif.initializer.SifBuilder r0 = r2.LIZ()
            X.0q80 r0 = r0.LIZ
            if (r0 == 0) goto L62
            r0.geckoNeedAppLog()
        L62:
            r5.setAppLogMonitor(r10)
            com.bytedance.android.sif.initializer.SifBuilder r0 = r2.LIZ()
            X.0q80 r0 = r0.LIZ
            if (r0 == 0) goto L70
            r0.geckoNeedServerMonitor()
        L70:
            r5.setServerMonitor(r1)
            kotlin.Lazy<com.bytedance.android.sif.settings.SifSettingManager> r0 = com.bytedance.android.sif.settings.SifSettingManager.LIZIZ
            com.bytedance.android.sif.settings.SifSettingManager r0 = X.C1541260q6L.LIZ()
            X.0q5x r0 = r0.LIZ()
            if (r0 == 0) goto L98
            boolean r0 = r0.LIZIZ()
        L83:
            r5.setUseGeckoXV4(r0)
            com.bytedance.android.sif.settings.SifSettingManager r0 = X.C1541260q6L.LIZ()
            X.0q5x r0 = r0.LIZ()
            if (r0 == 0) goto L94
            boolean r1 = r0.LIZ()
        L94:
            r5.setUpdateWhenInit(r1)
            return r5
        L98:
            r0 = 1
            goto L83
        L9a:
            r9 = 0
            goto L52
        L9c:
            java.lang.String r0 = r10.getGeckoAccessKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lac
            java.lang.String r6 = LIZIZ()
            goto L1c
        Lac:
            java.lang.String r6 = r10.getGeckoAccessKey()
            goto L1c
        Lb2:
            java.lang.String r0 = r10.getOfflineRootDir()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lc6
            com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy r0 = r10.getResourceLoadStrategy()
            java.lang.String r7 = LIZJ(r9, r0)
            goto L14
        Lc6:
            java.lang.String r7 = r10.getOfflineRootDir()
            goto L14
        Lcc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1542120q7j.LIZ(android.content.Context, X.0q7o, boolean):com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig");
    }
}
