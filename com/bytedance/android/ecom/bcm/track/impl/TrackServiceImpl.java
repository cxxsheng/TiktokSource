package com.bytedance.android.ecom.bcm.track.impl;

import O.O;
import X.C14S2;
import X.C2302091Ex2;
import X.C2303171Eym;
import X.C2303371Ez6;
import X.C2303401Ez9;
import X.C2303441EzD;
import X.C2303451EzE;
import X.InterfaceC1292380jcv;
import X.InterfaceC2303061Eyb;
import android.net.Uri;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.btm.api.provider.BtmDefaultConfigProvider;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.api.tool.ISettingHandler;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.ecom.bcm.track.api.TrackHostDependManager;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.TrackServiceImpl;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.spi.BcmConfigBusinessProviderImpl;
import com.bytedance.android.ecom.bcm.track.impl.spi.BcmExtraCheckerProviderImpl;
import com.bytedance.android.ecom.bcm.track.impl.spi.EcomConfigForBtmImpl;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import com.bytedance.android.ecom.bcm.track.impl.util.CompressUtil;
import com.bytedance.android.ecom.bcm.track.impl.virtual.DeepLinkParser;
import com.bytedance.android.ecom.bcm.track.impl.virtual.VirtualNodeSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS47S2000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class TrackServiceImpl implements C14S2 {
    public static volatile boolean isInitialized;
    public static final TrackServiceImpl INSTANCE = new TrackServiceImpl();
    public static final Lazy l$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(218));

    private final ReentrantLock getL() {
        return (ReentrantLock) l$delegate.getValue();
    }

    @Override // X.C14S2
    public Map<String, Object> appendEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
        return map;
    }

    private final void checkInit() {
        lazyInit();
    }

    private final JSONObject fakeNullBcmChain() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.optString("bcm_chain_id", UUID.randomUUID().toString());
        jSONObject.optString(PushMessageHelper.ERROR_MESSAGE, "Bcm_chain is null");
        return jSONObject;
    }

    public boolean enableAddCompressedBcmChain() {
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LIZJ().LIZLLL() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C14S2
    public InterfaceC1292380jcv getBcmChainInvalidChecker() {
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LIZIZ().LIZLLL() == 1) {
            return new InterfaceC1292380jcv() { // from class: X.0jgl
                @Override // X.InterfaceC1292380jcv
                public final boolean LIZ(String str, String str2, String str3, TypedOutput typedOutput, List<Header> list) {
                    try {
                        return C2302771Ey8.LIZ(str, str2, str3, typedOutput, list);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.TrackServiceImpl$getBcmChainInvalidChecker$1", "ch", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            };
        }
        return null;
    }

    public void lazyInit() {
        if (isInitialized) {
            return;
        }
        getL().lock();
        try {
            if (!isInitialized) {
                C2303371Ez6 c2303371Ez6 = Setting.LIZ;
                AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(219);
                AFLambdaS348S0000000_50 aFLambdaS348S0000000_502 = AFLambdaS348S0000000_50.get$arr$(220);
                Setting.LIZ();
                if (aFLambdaS348S0000000_50 != null) {
                    aFLambdaS348S0000000_50.invoke();
                }
                TrackHostDependManager trackHostDependManager = TrackHostDependManager.LIZLLL;
                trackHostDependManager.getClass();
                ISettingDepend iSettingDepend = (ISettingDepend) TrackHostDependManager.LIZIZ.getValue(trackHostDependManager, TrackHostDependManager.LIZ[0]);
                if (iSettingDepend != null) {
                    iSettingDepend.registerUpdateCallback(new C2303401Ez9(aFLambdaS348S0000000_502));
                }
                BtmDebugTool.INSTANCE.initBcmSettingAbility(new ISettingHandler() { // from class: X.1Eyc
                    @Override // com.bytedance.android.btm.api.tool.ISettingHandler
                    public final String query() {
                        String setting;
                        TrackHostDependManager trackHostDependManager2 = TrackHostDependManager.LIZLLL;
                        trackHostDependManager2.getClass();
                        ISettingDepend iSettingDepend2 = (ISettingDepend) TrackHostDependManager.LIZIZ.getValue(trackHostDependManager2, TrackHostDependManager.LIZ[0]);
                        if (iSettingDepend2 != null && (setting = iSettingDepend2.getSetting()) != null) {
                            return setting;
                        }
                        return "";
                    }

                    @Override // com.bytedance.android.btm.api.tool.ISettingHandler
                    public final void mock(String str) {
                        C2303371Ez6 c2303371Ez62 = Setting.LIZ;
                        try {
                            Object objFromJson = ((Gson) Setting.LIZIZ.getValue()).fromJson(str, C2303371Ez6.class);
                            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(json, TrackSettingModel::class.java)");
                            c2303371Ez62 = (C2303371Ez6) objFromJson;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.set.Setting$init$2", "moc", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        Setting.LIZ = c2303371Ez62;
                    }
                });
                isInitialized = true;
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // X.C14S2
    public void init() {
        MessageQueue queue;
        if (!BtmDefaultConfigProvider.INSTANCE.isLazyOpt()) {
            for (Map.Entry entry : ((LinkedHashMap) BcmConfigBusinessProviderImpl.LIZ.LIZ()).entrySet()) {
                BcmSDK.LIZ.configBusiness((String) entry.getKey(), (C2303171Eym) entry.getValue());
            }
            BstGroupTypeChecker bstGroupTypeChecker = BstGroupTypeChecker.LIZ;
            bstGroupTypeChecker.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bstGroupTypeCheckPages:");
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            sb.append(btmSetting.LIZIZ().LIZJ().LJI());
            String strRelease = StringBuilderCache.release(sb);
            ALogger aLogger = ALogger.INSTANCE;
            aLogger.bcm("BstGroupTypeChecker", false, new ALambdaS137S1000000_50(strRelease, 44));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateBstGroupTypeCheck:");
            sb2.append(btmSetting.LIZIZ().LIZJ().LJJIZ());
            aLogger.bcm("BstGroupTypeChecker", false, new ALambdaS137S1000000_50(StringBuilderCache.release(sb2), 44));
            if (btmSetting.LIZIZ().LIZJ().LJJIZ() == 1) {
                boolean z = BtmPageLifecycleCallbackV2.LIZ;
                BstGroupTypeChecker bstGroupTypeCheckerLIZ = EcomConfigForBtmImpl.LIZ.LIZ();
                if (bstGroupTypeCheckerLIZ != null) {
                    bstGroupTypeChecker = bstGroupTypeCheckerLIZ;
                }
                BtmPageLifecycleCallbackV2.LIZ().add(bstGroupTypeChecker);
            }
            BcmExtraCheckerProviderImpl.LIZ.getClass();
            BcmSDK.LIZ.registerExtraChecker(new C2302091Ex2());
            ArrayList<EventChecker> arrayListLIZIZ = EcomConfigForBtmImpl.LIZ.LIZIZ();
            if (arrayListLIZIZ != null) {
                Iterator<EventChecker> it = arrayListLIZIZ.iterator();
                while (it.hasNext()) {
                    BtmSDK.INSTANCE.registerEventChecker(it.next());
                }
            }
        }
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            BtmSDK.INSTANCE.getThreadExecutor().submitCPUTask(new Runnable() { // from class: X.02P4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ecom.bcm.track.devtool.BcmTrackDevTool");
                        Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                        Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance(new Object[0]);
                        Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("init", new Class[0]);
                        Intrinsics.checkExpressionValueIsNotNull(method, "method");
                        method.setAccessible(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, objNewInstance, new Object[0]);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.TrackServiceImpl$init$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }, true);
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJJJI().LIZJ()) {
            TrackHostDependManager trackHostDependManager = TrackHostDependManager.LIZLLL;
            trackHostDependManager.getClass();
            InterfaceC2303061Eyb interfaceC2303061Eyb = (InterfaceC2303061Eyb) TrackHostDependManager.LIZJ.getValue(trackHostDependManager, TrackHostDependManager.LIZ[1]);
            if (interfaceC2303061Eyb == null || !interfaceC2303061Eyb.LIZ()) {
                Setting.LIZ();
            }
        }
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null && (queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue()) != null) {
            queue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.1EzB
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    BtmSDK.INSTANCE.getThreadExecutor().submitCPUTask(new Runnable() { // from class: X.1EzC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TrackServiceImpl.INSTANCE.lazyInit();
                        }
                    }, true);
                    return false;
                }
            });
        }
    }

    @Override // X.C14S2
    public BcmParams parseBcmParamsFromLink(String str) {
        return DeepLinkParser.LIZ(str);
    }

    @Override // X.C14S2
    public String getBcmChainWithStandardContent(IBtmModel iBtmModel) {
        ChainUtils.LIZ.getClass();
        return ChainUtils.LIZJ(iBtmModel, null);
    }

    private final JSONObject fakeErrorBcmChain(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.optString("bcm_chain_id", UUID.randomUUID().toString());
        if (str == null) {
            str = "Error message is empty";
        }
        jSONObject.optString(PushMessageHelper.ERROR_MESSAGE, str);
        return jSONObject;
    }

    @Override // X.C14S2
    public String getBcmChainWithStandardContent(PageFinder pageFinder) {
        ChainUtils chainUtils = ChainUtils.LIZ;
        BtmModel btmModel = new BtmModel();
        if (pageFinder == null) {
            pageFinder = btmModel.getPageFinder();
        }
        btmModel.setPageFinder(pageFinder);
        chainUtils.getClass();
        return ChainUtils.LIZJ(btmModel, null);
    }

    @Override // X.C14S2
    public String extractRealUrl(String str) {
        boolean z;
        Object obj;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJJJI().LIZJ()) {
            Iterator<T> it = VirtualNodeSetting.LIZ().LIZIZ().iterator();
            while (true) {
                z = false;
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ((C2303451EzE) next).LIZIZ(), false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            C2303451EzE c2303451EzE = (C2303451EzE) obj;
            if (c2303451EzE != null) {
                try {
                    String queryParameter = Uri.parse(str).getQueryParameter(c2303451EzE.LIZ());
                    if (queryParameter == null || queryParameter.length() == 0) {
                        z = true;
                    }
                    if (!z) {
                        str = URLDecoder.decode(queryParameter);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.virtual.DeepLinkParser", "extractRealUrl", "java/lang/Exception", ProfileManager.VERSION);
                }
                Intrinsics.checkExpressionValueIsNotNull(str, "try {\n                va…  originUrl\n            }");
            }
        }
        return str;
    }

    @Override // X.C14S2
    public String getBcmChainForGlobalProps(Map<String, Object> map) {
        Object next;
        Object obj;
        checkInit();
        Object obj2 = null;
        if (Setting.LIZ.LJIILIIL() == 1 && Setting.LIZ.LJII().LIZJ() == 1 && map != null && !map.isEmpty()) {
            Object obj3 = map.get("location");
            if (!(obj3 instanceof String)) {
                obj3 = null;
            }
            String str = (String) obj3;
            if (str != null) {
                Iterator<T> it = Setting.LIZ.LJII().LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ((C2303441EzD) next).LIZIZ(), false, 2, (Object) null)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2303441EzD c2303441EzD = (C2303441EzD) next;
                if (c2303441EzD != null) {
                    Object obj4 = map.get("queryItems");
                    if (!(obj4 instanceof Map)) {
                        obj4 = null;
                    }
                    Map map2 = (Map) obj4;
                    if (map2 != null) {
                        obj = map2.get("source_btm_token");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        obj2 = obj;
                    }
                    String str2 = (String) obj2;
                    ChainUtils chainUtils = ChainUtils.LIZ;
                    TokenModel tokenModel = new TokenModel(str2);
                    ALambdaS174S1100000_50 aLambdaS174S1100000_50 = new ALambdaS174S1100000_50(str2, c2303441EzD, 3);
                    chainUtils.getClass();
                    return ChainUtils.LIZJ(tokenModel, aLambdaS174S1100000_50);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    @Override // X.C14S2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject getBcmInfoForGlobalProps(java.util.Map<java.lang.String, java.lang.Object> r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.TrackServiceImpl.getBcmInfoForGlobalProps(java.util.Map):org.json.JSONObject");
    }

    @Override // X.C14S2
    public void appendPageParams(PageFinder pageFinder, BcmParams bcmParams) {
        checkInit();
        BcmSDK.appendPageParams(pageFinder, "ecom_entrance", bcmParams);
    }

    public void appendUnitParams(PageFinder pageFinder, BcmParams bcmParams) {
        checkInit();
        BcmSDK.LIZ.appendUnitParams(pageFinder, "ecom_entrance", bcmParams);
    }

    @Override // X.C14S2
    public void setPageParams(PageFinder pageFinder, BcmParams bcmParams) {
        checkInit();
        BcmSDK.setPageParams(pageFinder, "ecom_entrance", bcmParams);
    }

    @Override // X.C14S2
    public void setUnitParams(PageFinder pageFinder, BcmParams bcmParams) {
        checkInit();
        BcmSDK.setUnitParams(pageFinder, "ecom_entrance", bcmParams);
    }

    @Override // X.C14S2
    public JSONObject appendEntranceInfo(IBtmModel iBtmModel, JSONObject jSONObject, AppendScene appendScene) {
        checkInit();
        if (Setting.LIZ.LJIILIIL() != 1) {
            return jSONObject;
        }
        return TrackerManager.LIZ(iBtmModel, jSONObject, appendScene).LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    @Override // X.C14S2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String appendEntranceInfo(com.bytedance.android.btm.api.model.IBtmModel r6, java.lang.String r7, com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene r8) {
        /*
            r5 = this;
            r5.checkInit()
            X.1Ez6 r0 = com.bytedance.android.ecom.bcm.track.impl.setting.Setting.LIZ
            X.1Ez6 r0 = com.bytedance.android.ecom.bcm.track.impl.setting.Setting.LIZ
            int r0 = r0.LJIILIIL()
            r1 = 1
            if (r0 == r1) goto Lf
            return r7
        Lf:
            r2 = 0
            if (r7 == 0) goto L34
            int r0 = r7.length()     // Catch: java.lang.Exception -> L27
            if (r0 > 0) goto L19
            r1 = 0
        L19:
            if (r1 == 0) goto L1f
            r1 = r7
        L1c:
            if (r1 == 0) goto L34
            goto L21
        L1f:
            r1 = r2
            goto L1c
        L21:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L27
            r0.<init>(r1)     // Catch: java.lang.Exception -> L27
            goto L35
        L27:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.eco.bc.tr.im.TrackServiceImpl"
            java.lang.String r0 = "appendEntranceInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r7
        L34:
            r0 = r2
        L35:
            org.json.JSONObject r0 = r5.appendEntranceInfo(r6, r0, r8)
            if (r0 == 0) goto L3f
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L3f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.TrackServiceImpl.appendEntranceInfo(com.bytedance.android.btm.api.model.IBtmModel, java.lang.String, com.bytedance.android.ecom.bcm.track.api.const.AppendScene):java.lang.String");
    }

    @Override // X.C14S2
    public Map<String, String> getExtraLogParamsForSendLogV3(String str, Map<String, String> map, View view) {
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LJIILL().LIZ() == 1 && CollectionsKt___CollectionsKt.contains(Setting.LIZ.LJIILL().LIZJ(), str) && map != null && view != null) {
            if (CollectionsKt___CollectionsKt.contains(Setting.LIZ.LJIILL().LIZIZ(), map.get("btm"))) {
                String str2 = map.get("entrance_info");
                BtmModel btmModel = new BtmModel();
                PageFinder pageFinderVia = PageFinder.via(view);
                Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(view)");
                btmModel.setPageFinder(pageFinderVia);
                String strAppendEntranceInfo = appendEntranceInfo(btmModel, str2, AppendScene.UnKnown);
                if (strAppendEntranceInfo != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_info", strAppendEntranceInfo));
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // X.C14S2
    public String getCompressedBcmChain(String str, Boolean bool, String str2) {
        if (Setting.LIZ.LIZJ().LIZLLL() == 1) {
            List<String> listLIZ = Setting.LIZ.LIZJ().LIZ();
            boolean z = false;
            if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                if (Setting.LIZ.LIZJ().LIZJ() == 1) {
                    new EventModelV3("ec_btm_network_path", new JSONObject().putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str)).send();
                }
                try {
                    BtmModel btmModel = new BtmModel();
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    Object lastCreatedPage = btmSDK.getLastCreatedPage();
                    if (lastCreatedPage == null) {
                        lastCreatedPage = btmSDK.getCurrentResumedPage();
                    }
                    PageFinder pageFinderVia = PageFinder.via(lastCreatedPage);
                    Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(BtmSDK.ge….getCurrentResumedPage())");
                    btmModel.setPageFinder(pageFinderVia);
                    BcmRawChain bcmChainByBtmModel = BcmSDK.LIZ.getBcmChainByBtmModel(btmModel, CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance"), 20, true);
                    if (bcmChainByBtmModel == null) {
                        bcmChainByBtmModel = new BcmRawChain();
                    }
                    CompressUtil.LIZ(bcmChainByBtmModel, str, bool, str2);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(bcmChainByBtmModel.toJSON());
                    Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "fallbackBcmChain.toJSON().toString()");
                    ALogger.INSTANCE.btm("Compressed_bcm_chain", false, new ALambdaS47S2000000_39(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, 2));
                    return CompressUtil.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.TrackServiceImpl", "getCompressedBcmChain", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.INSTANCE.btm("Compressed_bcm_chain", false, new ALambdaS190S1100000_14(e, str, 8));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(fakeErrorBcmChain(e.getMessage()));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(fakeErrorBcmChain(O.C("Custom compress error：", e.getMessage())));
                    try {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = CompressUtil.LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.eco.bc.tr.im.uti.CompressUtil", "compressSafe", "java/lang/Exception", ProfileManager.VERSION);
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
                    }
                }
            }
        }
        return null;
    }
}
