package X;

import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.service.netconfig.AppbrandNetConfigService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ifr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476640Ifr {
    public static Map<String, String> LIZ;

    public static String LIZ(BdpAppContext appContext) {
        boolean z;
        BdpRequestType tTRequestType;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        boolean z2 = true;
        if (LIZ == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(appContext.getAppInfo().getAppId());
                Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceI…ntext.appInfo.getAppId())");
                linkedHashMap.put("deviceId", deviceId);
                String appId = BdpAppInfoUtil.getInstance().getAppId();
                Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
                linkedHashMap.put("aid", appId);
                String channel = BdpAppInfoUtil.getInstance().getChannel();
                Intrinsics.checkNotNullExpressionValue(channel, "getInstance().channel");
                linkedHashMap.put("channel", channel);
                String osVersion = BdpAppInfoUtil.getInstance().getOsVersion();
                Intrinsics.checkNotNullExpressionValue(osVersion, "getInstance().osVersion");
                linkedHashMap.put("osVersion", osVersion);
                String versionCode = BdpAppInfoUtil.getInstance().getVersionCode();
                Intrinsics.checkNotNullExpressionValue(versionCode, "getInstance().versionCode");
                linkedHashMap.put("hostVersionCode", versionCode);
                if (DebugUtil.debug()) {
                    linkedHashMap.put("iHostVersion", "16.0.2.1");
                    linkedHashMap.put("littleAppVersion", "16.0.2.1");
                    linkedHashMap.put("adVersion", "7.2.0");
                    linkedHashMap.put("i18NVersion", "4.1.1");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.deb.int50", "gesta3dei", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("DebugInfoUtil", th);
                DebugUtil.outputError("DebugInfoUtil", th);
            }
            LIZ = linkedHashMap;
        }
        Map<String, String> map = LIZ;
        Intrinsics.checkNotNull(map);
        final HashMap map2 = new HashMap(map);
        String appId2 = appContext.getAppInfo().getAppId();
        if (appId2 == null) {
            appId2 = "";
        }
        map2.put("appId", appId2);
        map2.put("baseBundleVersion", ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).getBaseBundleVerString());
        try {
            tTRequestType = ((AppbrandNetConfigService) BdpManager.getInst().getService(AppbrandNetConfigService.class)).getTTRequestType(appContext.getApplicationContext(), appContext.getAppInfo().getAppId());
            Intrinsics.checkNotNullExpressionValue(tTRequestType, "service.getTTRequestType…text, appInfo.getAppId())");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.int4.biz.deb.int50", "usettnet1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("DebugInfoUtil", "get request type error:", th2);
        }
        if (tTRequestType == BdpRequestType.HOST) {
            z = true;
        } else {
            z = false;
        }
        map2.put("tn", String.valueOf(z));
        map2.put("newUserDir", String.valueOf(((PathService) appContext.getService(PathService.class)).getUserDirStrategy()));
        for (Map.Entry<String, PluginFileDao> entry : PluginSources.getAllCachedPluginFileDao().entrySet()) {
            map2.put(entry.getKey(), entry.getValue().metaInfo.getVersion());
        }
        map2.put("traceBdpPool", String.valueOf(BdpTrace.ENABLE));
        map2.put("traceWebView", String.valueOf(((MpTimeLineReporterService) appContext.getService(MpTimeLineReporterService.class)).isJsEnableTrace()));
        MetaInfo metaInfo = appContext.getAppInfo().getMetaInfo();
        if (metaInfo == null || !metaInfo.dependIndustrySdk) {
            z2 = false;
        }
        if (z2) {
            map2.put("industrySdkVersion", MiniAppIndustrySdkManager.getCurIndustrySdkDao().version);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(map2.keySet(), "\n", null, null, 0, null, new Function1<String, CharSequence>() { // from class: com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugInfoUtil$convertInfoMapToStr$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it);
                sb.append(": ");
                sb.append(map2.get(it));
                return StringBuilderCache.release(sb);
            }
        }, 30, null);
    }
}
