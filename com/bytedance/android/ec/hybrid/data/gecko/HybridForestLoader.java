package com.bytedance.android.ec.hybrid.data.gecko;

import X.C0NFS;
import X.C1540780q5Z;
import X.InterfaceC589760Mxv;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class HybridForestLoader {
    public static final HybridForestLoader INSTANCE = new HybridForestLoader();
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final boolean LIZIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((HybridForestLoader$hostService$2) new Function0<IHybridHostService>() { // from class: com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader$hostService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IHybridHostService invoke() {
            return ECHybrid.INSTANCE.obtainECHostService();
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((HybridForestLoader$forest$2) new Function0<Forest>() { // from class: com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader$forest$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Forest invoke() {
            String str;
            HybridForestLoader hybridForestLoader = HybridForestLoader.INSTANCE;
            if (hybridForestLoader.isLocalChannel()) {
                str = "67f5c8c81d6fd7f0cf930563f4b520cc";
            } else {
                str = "11f41d655db1c7dd83e5c59c5122ca5e";
            }
            return hybridForestLoader.LIZIZ(str);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((HybridForestLoader$liveForest$2) new Function0<Forest>() { // from class: com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader$liveForest$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Forest invoke() {
            String str;
            HybridForestLoader hybridForestLoader = HybridForestLoader.INSTANCE;
            if (hybridForestLoader.isLocalChannel()) {
                str = "36723dc3e85a23e701d1697d57de07ed";
            } else {
                str = "5fb33cde3ebff01c8433ddc22aac0816";
            }
            return hybridForestLoader.LIZIZ(str);
        }
    });

    public static IHybridHostService LIZJ() {
        return (IHybridHostService) LIZJ.getValue();
    }

    public final String getDefaultKey() {
        if (isLocalChannel()) {
            return "36723dc3e85a23e701d1697d57de07ed";
        }
        return "5fb33cde3ebff01c8433ddc22aac0816";
    }

    public final Forest getLiveForest() {
        return (Forest) LJ.getValue();
    }

    public final boolean isLocalChannel() {
        InterfaceC589760Mxv iHybridHostAppInfo;
        InterfaceC589760Mxv iHybridHostAppInfo2;
        IHybridHostService iHybridHostServiceLIZJ = LIZJ();
        if (iHybridHostServiceLIZJ != null && (iHybridHostAppInfo2 = iHybridHostServiceLIZJ.getIHybridHostAppInfo()) != null && iHybridHostAppInfo2.isDebug()) {
            return true;
        }
        IHybridHostService iHybridHostServiceLIZJ2 = LIZJ();
        if (iHybridHostServiceLIZJ2 != null && (iHybridHostAppInfo = iHybridHostServiceLIZJ2.getIHybridHostAppInfo()) != null && iHybridHostAppInfo.isLocalTest()) {
            return true;
        }
        return false;
    }

    public final Long LIZ(String schema) {
        String str;
        boolean z;
        String str2;
        String path;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNull(uri);
            str2 = UriUtilKt.getQueryMap(uri).get("surl");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.dat.ge.hyb32", "getChannelNameFromSchema", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (str2 != null && (path = Uri.parse(str2).getPath()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() > 7) {
            str = (String) listSplit$default.get(6);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Map<String, Long> map = LIZ;
        if (map.containsKey(str)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Long l = (Long) linkedHashMap.get(str);
            if (l == null || l.longValue() != 0) {
                Object obj = linkedHashMap.get(str);
                Intrinsics.checkNotNull(obj);
                return (Long) obj;
            }
        }
        Long lChannelVersion = channelVersion(str);
        if (lChannelVersion != null) {
            map.put(str, lChannelVersion);
        }
        return lChannelVersion;
    }

    public final Long channelVersion(String channel) {
        String str;
        String str2;
        boolean z;
        IHybridHostService iHybridHostServiceLIZJ;
        InterfaceC589760Mxv iHybridHostAppInfo;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (HybridAppInfoService.INSTANCE.isToutiao()) {
            if (isLocalChannel()) {
                str = "webofflinex_debug/live";
            } else {
                str = "webofflinex/live";
            }
        } else {
            str = "offlineX";
        }
        if (isLocalChannel()) {
            str2 = "36723dc3e85a23e701d1697d57de07ed";
        } else {
            str2 = "5fb33cde3ebff01c8433ddc22aac0816";
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (iHybridHostServiceLIZJ = LIZJ()) != null && (iHybridHostAppInfo = iHybridHostServiceLIZJ.getIHybridHostAppInfo()) != null && (applicationContext = iHybridHostAppInfo.getApplicationContext()) != null) {
            try {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(File.separator);
                sb.append(str2);
                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
                if (file.exists()) {
                    File file2 = new File(file.getAbsolutePath(), channel);
                    if (file2.exists()) {
                        return C1540780q5Z.LIZ(file2);
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.dat.ge.hyb32", "con6cha2dir", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Forest LIZIZ(String str) throws NumberFormatException {
        Context applicationContext;
        Application application;
        String str2;
        long j;
        String appVersion;
        InterfaceC589760Mxv iHybridHostAppInfo;
        String serverDeviceId;
        InterfaceC589760Mxv iHybridHostAppInfo2;
        InterfaceC589760Mxv iHybridHostAppInfo3;
        String appId;
        InterfaceC589760Mxv iHybridHostAppInfo4;
        IHybridHostService iHybridHostServiceLIZJ = LIZJ();
        String offlineDir = null;
        if (iHybridHostServiceLIZJ != null && (iHybridHostAppInfo4 = iHybridHostServiceLIZJ.getIHybridHostAppInfo()) != null) {
            applicationContext = iHybridHostAppInfo4.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (!(applicationContext instanceof Application) || (application = (Application) applicationContext) == null) {
            return null;
        }
        String str3 = "gecko.zijieapi.com";
        if (HybridAppInfoService.INSTANCE.isToutiao()) {
            if (isLocalChannel()) {
                str2 = "webofflinex_debug/live";
            } else {
                str2 = "webofflinex/live";
            }
        } else {
            str2 = "offlineX";
        }
        IHybridHostService iHybridHostServiceLIZJ2 = LIZJ();
        if (iHybridHostServiceLIZJ2 != null && (iHybridHostAppInfo3 = iHybridHostServiceLIZJ2.getIHybridHostAppInfo()) != null && (appId = iHybridHostAppInfo3.getAppId()) != null) {
            j = Long.parseLong(appId);
        } else {
            j = 0;
        }
        IHybridHostService iHybridHostServiceLIZJ3 = LIZJ();
        if (iHybridHostServiceLIZJ3 != null && (iHybridHostAppInfo2 = iHybridHostServiceLIZJ3.getIHybridHostAppInfo()) != null) {
            appVersion = iHybridHostAppInfo2.getAppVersion();
        } else {
            appVersion = null;
        }
        String str4 = "";
        if (appVersion == null) {
            appVersion = "";
        }
        IHybridHostService iHybridHostServiceLIZJ4 = LIZJ();
        if (iHybridHostServiceLIZJ4 != null && (iHybridHostAppInfo = iHybridHostServiceLIZJ4.getIHybridHostAppInfo()) != null && (serverDeviceId = iHybridHostAppInfo.getServerDeviceId()) != null) {
            str4 = serverDeviceId;
        }
        ForestConfig forestConfig = new ForestConfig(str3, new GeckoConfig(j, GeckoXAdapter.INVALID_BUCKET_ID, str2, appVersion, str4, "cn", true), null, 4, 0 == true ? 1 : 0);
        forestConfig.setEnableCDNCache(LIZIZ);
        Forest forest = new Forest(application, forestConfig);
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
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFS c0nfs = C0NFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update offline dir, ");
        GeckoConfig geckoConfig3 = forest.getConfig().getGeckoConfig();
        if (geckoConfig3 != null) {
            offlineDir = geckoConfig3.getOfflineDir();
        }
        sb.append(offlineDir);
        ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
        GeckoConfig geckoConfig4 = forest.getConfig().getGeckoConfig();
        if (geckoConfig4 != null) {
            geckoConfig4.LIZIZ = str;
        }
        return forest;
    }
}
