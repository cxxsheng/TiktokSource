package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.lynx.ILynxDelegateProvider;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.service.base.IKitConfig;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.IReporter;
import com.bytedance.ies.bullet.service.base.ISchemaService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaConfig;
import com.bytedance.ies.bullet.service.schema.SchemaModelTransformer;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.SchemaService;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.lynx.LynxDelegateBridgeModule;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.ILuckyCatBehaviorCreator;
import com.bytedance.ug.sdk.luckycat.lynx.service.LuckyCatResourceLoaderService;
import com.bytedance.ug.sdk.luckycat.lynx.service.ResourceLoaderDepender;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.Behavior;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158500g8z implements InterfaceC1150110fvS {
    public static ResourceLoaderConfig a;
    public static final HandlerC1150100fvR b;
    public static final C1158500g8z c;

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
    }

    static {
        C1158500g8z c1158500g8z = new C1158500g8z();
        c = c1158500g8z;
        HandlerC1150100fvR handlerC1150100fvR = new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), c1158500g8z);
        QmiHandler.setName2(handlerC1150100fvR, "LuckyCatLynxInitManager_<clinit>");
        b = handlerC1150100fvR;
    }

    public final void LIZ() {
        List<String> prefix;
        C1156270g5O defaultGeckoConfigInfo;
        List<String> listLJI;
        ResourceLoaderConfig resourceLoaderConfig = a;
        if (resourceLoaderConfig != null && (prefix = resourceLoaderConfig.getPrefix()) != null && (defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo()) != null && (listLJI = defaultGeckoConfigInfo.LJI()) != null && !listLJI.isEmpty()) {
            for (String str : listLJI) {
                if (str != null && !StringsKt__StringsKt.isBlank(str) && !prefix.contains(str) && TypeIntrinsics.isMutableList(prefix)) {
                    prefix.add(str);
                }
            }
        }
    }

    public static void LIZIZ() {
        String str;
        List<String> arrayList;
        String str2;
        String deviceId;
        List<String> listLJI;
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        Context appContext = luckyCatConfigManager.getAppContext();
        if (appContext != null) {
            ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
            Application application = luckyCatConfigManager2.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application, "LuckyCatConfigManager.getInstance().application");
            LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
            resourceLoader.init(application, luckyCatConfigManager3.isDebug());
            C1156280g5P c1156280g5P = C1156280g5P.b;
            String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
            if (StringsKt__StringsKt.isBlank(defaultGeckoKey)) {
                LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager4.isDebug()) {
                    defaultGeckoKey = "790726a9aad935da182d7f2de6d4140e";
                } else {
                    defaultGeckoKey = "5732db7721bbec6f51a3dde6714837a2";
                }
            }
            GeckoConfig geckoConfig = new GeckoConfig(defaultGeckoKey, c1156280g5P.getGeckoBaseDir(appContext), new ResourceLoaderDepender(appContext), false, false);
            LuckyCatConfigManager luckyCatConfigManager5 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager5, "LuckyCatConfigManager.getInstance()");
            C1156550g5q appInfo = luckyCatConfigManager5.getAppInfo();
            C1156270g5O defaultGeckoConfigInfo = c1156280g5P.getDefaultGeckoConfigInfo();
            if (defaultGeckoConfigInfo != null && (listLJI = defaultGeckoConfigInfo.LJI()) != null) {
                String.valueOf(listLJI.size());
            }
            String str3 = "";
            if (appInfo == null || (str = appInfo.LJFF) == null) {
                str = "";
            }
            C1156270g5O defaultGeckoConfigInfo2 = c1156280g5P.getDefaultGeckoConfigInfo();
            if (defaultGeckoConfigInfo2 == null || (arrayList = defaultGeckoConfigInfo2.LJI()) == null) {
                arrayList = new ArrayList<>();
            }
            if (appInfo == null || (str2 = appInfo.LIZJ) == null) {
                str2 = "";
            }
            try {
                deviceId = LuckyCatConfigManager.getInstance().getDidOrCacheDid(appContext);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.se.LuckyCatLynxResourceConfig", "gdid", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyCatConfigManager luckyCatConfigManager6 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager6, "LuckyCatConfigManager.getInstance()");
                deviceId = luckyCatConfigManager6.getDeviceId();
            }
            if (deviceId == null) {
                deviceId = "";
            }
            a = new ResourceLoaderConfig("gecko.zijieapi.com", "CN", arrayList, str, str2, deviceId, geckoConfig, new LinkedHashMap(), new DownloaderDepend(), null, null, false);
            ResourceLoader resourceLoader2 = ResourceLoader.INSTANCE;
            LuckyCatResourceLoaderService luckyCatResourceLoaderService = new LuckyCatResourceLoaderService();
            ResourceLoaderConfig resourceLoaderConfig = a;
            if (resourceLoaderConfig == null) {
                Intrinsics.throwNpe();
            }
            resourceLoader2.register("luckycat", luckyCatResourceLoaderService, resourceLoaderConfig);
            ServiceMap.Builder builder = new ServiceMap.Builder();
            SchemaConfig.Builder builder2 = new SchemaConfig.Builder();
            c.getClass();
            builder2.setPrefixList(new ArrayList());
            builder.register(ISchemaService.class, new SchemaService(builder2.build()));
            builder.register(ILynxKitService.class, new LynxKitService(new IKitConfig() { // from class: X.0g91
            }, new ILynxDelegateProvider() { // from class: X.0gDA
                @Override // com.bytedance.ies.bullet.lynx.ILynxDelegateProvider
                public final AbstractC1526910pjC LIZ(final BaseBulletService baseBulletService, final IServiceToken iServiceToken) {
                    return new AbstractC1526910pjC(baseBulletService, iServiceToken) { // from class: X.0piY
                        public C1526580pif LIZ;
                        public final IServiceToken LIZIZ;

                        @Override // X.AbstractC1526910pjC
                        public final Map<String, C1527340pjt> createLynxModule() {
                            C1160410gC4.LIZJ("LuckyLynxDelegate", "createLynxModule");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("bridge", new C1527340pjt(LynxDelegateBridgeModule.class, null));
                            return linkedHashMap;
                        }

                        @Override // X.AbstractC1526910pjC
                        public final Map<String, Object> generateGlobalProps() {
                            C1160410gC4.LIZJ("LuckyLynxDelegate", "generateGlobalProps");
                            if (this.LIZIZ.getServiceContext().LIZ().LIZ(AbstractC1525370pgi.class) != null) {
                                return new LinkedHashMap();
                            }
                            return new LinkedHashMap();
                        }

                        @Override // X.AbstractC1526910pjC
                        public final C1527310pjq provideRenderCallback() {
                            C1160410gC4.LIZJ("LuckyLynxDelegate", "provideRenderCallback");
                            AbstractC1525370pgi abstractC1525370pgi = (AbstractC1525370pgi) this.LIZIZ.getServiceContext().LIZ().LIZ(AbstractC1525370pgi.class);
                            if (abstractC1525370pgi != null) {
                                return abstractC1525370pgi.LJFF();
                            }
                            return null;
                        }

                        @Override // X.AbstractC1526910pjC
                        public final List<Behavior> provideBehavior() {
                            boolean z;
                            C1160410gC4.LIZJ("LuckyLynxDelegate", "create behavior start");
                            AbstractC1525370pgi abstractC1525370pgi = (AbstractC1525370pgi) this.LIZIZ.getServiceContext().LIZ().LIZ(AbstractC1525370pgi.class);
                            if (abstractC1525370pgi != null) {
                                if (C818870Vxa.LIZ.LIZ() && abstractC1525370pgi.n.LIZ) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Activity activity = abstractC1525370pgi.k;
                                C1160410gC4.LIZ("luckycat_lynx", "get behaviors ");
                                List<String> list = C2388601IVr.LIZ;
                                C1156620g5x c1156620g5x = new C1156620g5x(activity, "luckycat", z);
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it = ((ArrayList) list).iterator();
                                while (it.hasNext()) {
                                    String str4 = (String) it.next();
                                    try {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("start create ");
                                        sb.append(str4);
                                        C1160410gC4.LIZJ("luckycat_lynx", StringBuilderCache.release(sb));
                                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str4).newInstance();
                                        if (objNewInstance instanceof ILuckyCatBehaviorCreator) {
                                            for (Object obj : ((ILuckyCatBehaviorCreator) objNewInstance).create(c1156620g5x)) {
                                                if (obj instanceof Behavior) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("create behavior ");
                                                    sb2.append(((Behavior) obj).getName());
                                                    C1160410gC4.LIZJ("luckycat_lynx", StringBuilderCache.release(sb2));
                                                    arrayList2.add(obj);
                                                }
                                            }
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("end create ");
                                        sb3.append(str4);
                                        C1160410gC4.LIZJ("luckycat_lynx", StringBuilderCache.release(sb3));
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.ly.beh.LuckyCatBehaviorManager", "gbeh1", "java/lang/Throwable", ProfileManager.VERSION);
                                        C1160410gC4.LIZIZ("luckycat_lynx", th2.getMessage());
                                    }
                                }
                                return arrayList2;
                            }
                            return new ArrayList();
                        }

                        @Override // X.AbstractC1526910pjC
                        public final C1526580pif provideLynxInitParams() {
                            C1526580pif c1526580pif;
                            C1526580pif c1526580pif2;
                            C1526580pif c1526580pif3;
                            C1160410gC4.LIZJ("LuckyLynxDelegate", "create behavior start");
                            C1526580pif c1526580pif4 = this.LIZ;
                            if (c1526580pif4 != null) {
                                return c1526580pif4;
                            }
                            this.LIZ = new C1526580pif();
                            AbstractC1525370pgi abstractC1525370pgi = (AbstractC1525370pgi) this.LIZIZ.getServiceContext().LIZ().LIZ(AbstractC1525370pgi.class);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("create behavior == ");
                            sb.append(abstractC1525370pgi);
                            C1160410gC4.LIZJ("LuckyLynxDelegate", StringBuilderCache.release(sb));
                            if (abstractC1525370pgi != null) {
                                C1526580pif c1526580pif5 = this.LIZ;
                                if (c1526580pif5 != null) {
                                    C1527070pjS c1527070pjS = new C1527070pjS();
                                    c1527070pjS.LIZIZ = Integer.valueOf(abstractC1525370pgi.n.LIZLLL);
                                    c1526580pif5.LIZ = c1527070pjS;
                                }
                                if (C818870Vxa.LIZ.LIZ() && abstractC1525370pgi.n.LIZ && 1 != 0 && (c1526580pif3 = this.LIZ) != null) {
                                    C1158480g8x c1158480g8x = abstractC1525370pgi.n;
                                    String groupName = c1158480g8x.LIZIZ;
                                    boolean z = c1158480g8x.LIZJ;
                                    Intrinsics.checkNotNullParameter(groupName, "groupName");
                                    c1526580pif3.LIZIZ(groupName, z, true, null, false);
                                }
                                LynxViewClient lynxViewClientLJ = abstractC1525370pgi.LJ();
                                if (lynxViewClientLJ != null && (c1526580pif2 = this.LIZ) != null) {
                                    ((ArrayList) c1526580pif2.LJJIJIIJI).add(lynxViewClientLJ);
                                }
                            }
                            this.LIZIZ.getServiceContext().LIZ().LIZJ(C1526580pif.class, this.LIZ);
                            LuckyCatConfigManager luckyCatConfigManager7 = LuckyCatConfigManager.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager7, "LuckyCatConfigManager.getInstance()");
                            Context appContext2 = luckyCatConfigManager7.getAppContext();
                            Intrinsics.checkExpressionValueIsNotNull(appContext2, "LuckyCatConfigManager.getInstance().appContext");
                            C0BUU c0buuLIZ = C0BUT.LIZ(appContext2);
                            if (c0buuLIZ != null && (c1526580pif = this.LIZ) != null) {
                                c1526580pif.LJJI = c0buuLIZ.LIZ;
                                c1526580pif.LJJ = c0buuLIZ.LIZIZ;
                            }
                            C1526580pif c1526580pif6 = this.LIZ;
                            if (c1526580pif6 == null) {
                                Intrinsics.throwNpe();
                            }
                            return c1526580pif6;
                        }

                        {
                            this.LIZIZ = iServiceToken;
                        }

                        @Override // X.AbstractC1526910pjC
                        public final SchemaModelUnion parseSchema(String str4, String str5) {
                            Uri uri = Uri.parse(str4);
                            if (uri != null) {
                                SchemaService.Companion companion = com.bytedance.ies.bullet.service.sdk.SchemaService.Companion;
                                SchemaModelUnion schemaModelUnion = new SchemaModelUnion(companion.getInstance().generateSchemaData(null, uri));
                                BDXContainerModel bDXContainerModel = (BDXContainerModel) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXContainerModel.class);
                                if (bDXContainerModel != null) {
                                    SchemaModelTransformer.INSTANCE.transform(bDXContainerModel);
                                }
                                BDXPageModel bDXPageModel = (BDXPageModel) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXPageModel.class);
                                if (bDXPageModel != null) {
                                    SchemaModelTransformer.INSTANCE.transform(bDXPageModel);
                                }
                                ISchemaModel iSchemaModelGenerateSchemaModel = companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, BDXLynxKitModel.class);
                                schemaModelUnion.LIZIZ = bDXContainerModel;
                                schemaModelUnion.LIZJ = bDXPageModel;
                                schemaModelUnion.LIZLLL = iSchemaModelGenerateSchemaModel;
                                return schemaModelUnion;
                            }
                            com.bytedance.ies.bullet.service.sdk.SchemaService companion2 = com.bytedance.ies.bullet.service.sdk.SchemaService.Companion.getInstance();
                            String bid = getService().getBid();
                            Uri uri2 = Uri.parse(str4);
                            Intrinsics.checkExpressionValueIsNotNull(uri2, "Uri.parse(url)");
                            return new SchemaModelUnion(companion2.generateSchemaData(bid, uri2));
                        }
                    };
                }
            }));
            LuckyCatConfigManager luckyCatConfigManager7 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager7, "LuckyCatConfigManager.getInstance()");
            Application application2 = luckyCatConfigManager7.getApplication();
            Intrinsics.checkExpressionValueIsNotNull(application2, "LuckyCatConfigManager.getInstance().application");
            C1531750pr0 c1531750pr0 = new C1531750pr0(application2);
            builder.register(InterfaceC1157760g7n.class, c1531750pr0);
            UgServiceMgr.set(InterfaceC1157750g7m.class, c1531750pr0);
            IReporter iReporter = new IReporter() { // from class: X.0g90
                @Override // com.bytedance.ies.bullet.service.base.IReporter
                public final void report(String str4, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                    Object objCreateFailure;
                    Object objCreateFailure2;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    JSONObject jSONObjectOptJSONObject;
                    try {
                        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        objCreateFailure = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.ly.LuckyCatLynxInitManager$getMonitorReportService$reporter$1", "r", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = jSONObject3;
                    }
                    JSONObject jSONObject4 = (JSONObject) objCreateFailure;
                    C1158560g95.onMonitorEvent(str4, i, null, null, jSONObject, jSONObject2);
                    try {
                        C1158500g8z.c.getClass();
                        C1158500g8z.LIZJ(i, jSONObject4);
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.ug.sd.lu.ly.LuckyCatLynxInitManager$getMonitorReportService$reporter$1", "r", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                    }
                }
            };
            LuckyCatConfigManager luckyCatConfigManager8 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager8, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager8.getAppInfo() != null) {
                str3 = "luckycat_lynxview";
            }
            MonitorConfig.Builder builder3 = new MonitorConfig.Builder();
            builder3.virtualAID("666");
            builder3.bizTag(str3);
            builder.register(IMonitorReportService.class, new MonitorReportService(iReporter, builder3.build()));
            ServiceCenter.Companion.instance().bind("luckycat", builder.build());
        }
    }

    public static void LIZJ(int i, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("client_extra")) != null) {
            JSONObject jSONObject2 = null;
            String strOptString = jSONObjectOptJSONObject.optString("event_name", null);
            if (strOptString != null) {
                jSONObjectOptJSONObject.remove("event_name");
                jSONObjectOptJSONObject.remove("sdk_version");
                String strOptString2 = jSONObject.optString("url");
                String strOptString3 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("client_category");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.put("url", strOptString2);
                    jSONObjectOptJSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strOptString3);
                    jSONObjectOptJSONObject2.put("virtual_aid", jSONObject.remove("virtual_aid"));
                    jSONObject2 = jSONObjectOptJSONObject2;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("client_metric");
                jSONObject.remove("client_extra");
                jSONObject.remove("client_category");
                jSONObject.remove("client_metric");
                jSONObject.remove(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                jSONObject.remove("url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString);
                sb.append(", category = ");
                sb.append(jSONObject2);
                sb.append(", metric = ");
                sb.append(jSONObjectOptJSONObject3);
                sb.append(", logExtra = ");
                sb.append(jSONObject2);
                C1160410gC4.LIZ("LuckyCatLynxInitManager", StringBuilderCache.release(sb));
                C1158560g95.onMonitorEvent(strOptString, i, null, jSONObject2, jSONObjectOptJSONObject3, jSONObject);
            }
        }
    }
}
