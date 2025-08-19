package Y;

import X.C1529710pni;
import X.C1529720pnj;
import X.C1529780pnp;
import X.C1529900po1;
import X.C1531650pqq;
import X.C1534550pvW;
import X.InterfaceC1529930po4;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.PreLoadResult;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.PreloadJsConfig;
import com.bytedance.ies.bullet.service.base.PreloadStrategy;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS16S1300000_31 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS16S1300000_31 aCallableS16S1300000_31) throws Throwable {
        LynxKitView lynxKitView = (LynxKitView) aCallableS16S1300000_31.l1;
        Uri uri = (Uri) aCallableS16S1300000_31.l2;
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        lynxKitView.LJII(uri, aCallableS16S1300000_31.s0, (IBulletLifeCycle) aCallableS16S1300000_31.l3);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS16S1300000_31 aCallableS16S1300000_31) {
        C1534550pvW c1534550pvW = ((MonitorCenter) aCallableS16S1300000_31.l1).LIZIZ.get(aCallableS16S1300000_31.s0);
        if (c1534550pvW != null) {
            MonitorCenter monitorCenter = (MonitorCenter) aCallableS16S1300000_31.l1;
            Map<String, String> map = (Map) aCallableS16S1300000_31.l2;
            Map<String, String> map2 = (Map) aCallableS16S1300000_31.l3;
            monitorCenter.getClass();
            c1534550pvW.LIZIZ.onEvent(c1534550pvW.LIZ, map, map2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS16S1300000_31 aCallableS16S1300000_31) {
        AnnieX annieX = AnnieX.INSTANCE;
        String str = aCallableS16S1300000_31.s0;
        annieX.getClass();
        IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, str);
        if (iAnnieXLatchService != null) {
            iAnnieXLatchService.LJIJJ((Uri) aCallableS16S1300000_31.l2, ((UIShowConfig) aCallableS16S1300000_31.l3).getSessionId(), (Context) aCallableS16S1300000_31.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$4(ACallableS16S1300000_31 aCallableS16S1300000_31) {
        try {
            String filePath = ((ResourceInfo) aCallableS16S1300000_31.l1).getFilePath();
            if (filePath == null) {
                filePath = null;
            }
            FileInputStream fileInputStream = new FileInputStream(new File(filePath));
            if ((!((List) aCallableS16S1300000_31.l2).isEmpty()) && fileInputStream.available() == ((List) aCallableS16S1300000_31.l2).size()) {
                if (!Intrinsics.areEqual(((ResourceInfo) aCallableS16S1300000_31.l1).getMemoryCachePriority(), "high")) {
                    C1529710pni c1529710pni = ((C1529780pnp) aCallableS16S1300000_31.l3).LIZIZ;
                    if (c1529710pni != null) {
                        c1529710pni.put(aCallableS16S1300000_31.s0, CollectionsKt___CollectionsKt.toByteArray((List) aCallableS16S1300000_31.l2));
                    }
                } else {
                    C1529720pnj c1529720pnj = ((C1529780pnp) aCallableS16S1300000_31.l3).LIZ;
                    if (c1529720pnj != null) {
                        c1529720pnj.put(aCallableS16S1300000_31.s0, CollectionsKt___CollectionsKt.toByteArray((List) aCallableS16S1300000_31.l2));
                    }
                }
            }
            fileInputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.mem.MemoryManager$updateByteArrayCache$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS16S1300000_31 aCallableS16S1300000_31) throws JSONException {
        String str;
        RLReportInfo performanceInfo = ((ResourceInfo) aCallableS16S1300000_31.l1).getPerformanceInfo();
        JSONObject jSONObject = new JSONObject();
        ResourceInfo resourceInfo = (ResourceInfo) aCallableS16S1300000_31.l1;
        String str2 = aCallableS16S1300000_31.s0;
        TaskConfig taskConfig = (TaskConfig) aCallableS16S1300000_31.l3;
        jSONObject.put("res_url", resourceInfo.getSrcUri().toString());
        jSONObject.put("res_state", str2);
        if (taskConfig.isPreload()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("preload", str);
        performanceInfo.LIZLLL = jSONObject;
        if (((ResourceInfo) aCallableS16S1300000_31.l1).getPerformanceInfo().getMetrics() != null) {
            InterfaceC1529930po4 commonService = ((ResourceLoaderConfig) aCallableS16S1300000_31.l2).getCommonService();
            TaskConfig taskConfig2 = (TaskConfig) aCallableS16S1300000_31.l3;
            RLReportInfo performanceInfo2 = ((ResourceInfo) aCallableS16S1300000_31.l1).getPerformanceInfo();
            ResourceLoaderConfig resourceLoaderConfig = (ResourceLoaderConfig) aCallableS16S1300000_31.l2;
            String string = ((ResourceInfo) aCallableS16S1300000_31.l1).getSrcUri().toString();
            Intrinsics.checkNotNullExpressionValue(string, "resInfo.srcUri.toString()");
            performanceInfo2.LJ = Boolean.valueOf(C1529900po1.LIZ(string, resourceLoaderConfig));
            commonService.LIZ(taskConfig2, performanceInfo2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS16S1300000_31 aCallableS16S1300000_31) {
        String string;
        PreLoadService preLoadService = (PreLoadService) aCallableS16S1300000_31.l1;
        Object obj = preLoadService.mLock;
        String str = aCallableS16S1300000_31.s0;
        Function2 function2 = (Function2) aCallableS16S1300000_31.l2;
        PreloadStrategy preloadStrategy = (PreloadStrategy) aCallableS16S1300000_31.l3;
        synchronized (obj) {
            SchemaService companion = SchemaService.Companion.getInstance();
            String bid = preLoadService.getBid();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
            ISchemaData iSchemaDataGenerateSchemaData = companion.generateSchemaData(bid, uri);
            String str2 = iSchemaDataGenerateSchemaData.getQueryItems().get("url");
            if (str2 == null && (str2 = iSchemaDataGenerateSchemaData.getQueryItems().get("surl")) == null) {
                str2 = "";
            }
            Uri uri2 = Uri.parse(str2);
            if (uri2 != null && (string = uri2.toString()) != null && string.length() != 0) {
                String string2 = uri2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
                preLoadService.preloadTemplate(string2, preloadStrategy);
                ConcurrentHashMap<String, PreloadConfig> concurrentHashMap = preLoadService.mPreloadConfigs;
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    C1531650pqq c1531650pqq = preLoadService.mCache;
                    if (c1531650pqq != null) {
                        c1531650pqq.LIZJ();
                    }
                    RLChannelBundleModel channelBundle = ResourceLoader.INSTANCE.with(preLoadService.getBid(), "default_bid").parseChannelBundle(ExtKt.getCDN(uri2, "default_bid"));
                    if (channelBundle == null) {
                        channelBundle = new RLChannelBundleModel("", "", false);
                    }
                    if (!channelBundle.getValid()) {
                        if (function2 != null) {
                            function2.invoke(Boolean.FALSE, PreLoadResult.ERR_GET_CONFIG_FAILED);
                        }
                    } else if (preLoadService.mPreloadConfigs.containsKey(channelBundle.getChannel())) {
                        PreloadConfig preloadConfig = preLoadService.mPreloadConfigs.get(channelBundle.getChannel());
                        if (preloadConfig != null) {
                            preLoadService.preloadWithConfig(preloadConfig, preloadStrategy);
                            List<PreloadJsConfig> js = preloadConfig.getJs();
                            if (js != null) {
                                for (PreloadJsConfig preloadJsConfig : js) {
                                    if (preloadJsConfig.getPriority() >= preloadStrategy.getPriority()) {
                                        preLoadService.preloadJs(preloadJsConfig);
                                    }
                                }
                            }
                        }
                        preLoadService.printInfo("preload configs success");
                        if (function2 != null) {
                            function2.invoke(Boolean.TRUE, PreLoadResult.SUCCESS);
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload configs not container ");
                        sb.append(channelBundle.getChannel());
                        preLoadService.printError(StringBuilderCache.release(sb));
                        if (function2 != null) {
                            function2.invoke(Boolean.FALSE, PreLoadResult.ERR_GET_CONFIG_FAILED);
                        }
                    }
                } else {
                    preLoadService.printInfo("preloadConfigs isNullOrEmpty on #preload");
                    if (function2 != null) {
                        function2.invoke(Boolean.FALSE, PreLoadResult.ERR_CONFIG_EMPTY);
                    }
                }
            } else if (function2 != null) {
                function2.invoke(Boolean.FALSE, PreLoadResult.ERR_URL_EMPTY);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS16S1300000_31(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
    }
}
