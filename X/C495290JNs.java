package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495290JNs extends AbsApiPreHandler {
    public final String LIZ;
    public volatile boolean LIZIZ;
    public final List<AbsApiPreHandler.BlockHandleApiInfo> LIZJ;
    public final ForeBackgroundService LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C495290JNs(IApiRuntime apiRuntime, C495330JNw c495330JNw) {
        super(apiRuntime, c495330JNw);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.LIZ = "ForeBackgroundPreHandler";
        this.LIZJ = new ArrayList();
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) getContext().getService(ForeBackgroundService.class);
        this.LIZLLL = foreBackgroundService;
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<String>>() { // from class: com.bytedance.bdp.appbase.cpapi.impl.common.prehandler.ForeBackgroundPreHandler$getBulletBackgroundInvokeApiConfigs$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArrayList<String> invoke() throws JSONException {
                JSONArray jSONArrayOptJSONArray;
                String str;
                ArrayList<String> arrayList = new ArrayList<>();
                try {
                    JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_background_invoke_api_config");
                    if (miniAppSettings != null && (jSONArrayOptJSONArray = miniAppSettings.optJSONArray("bullet_allow_api_list")) != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            Object obj = jSONArrayOptJSONArray.get(i);
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            arrayList.add(str);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.com.prehandler.ForeBackgroundPreHandler$getBulletBackgroundInvokeApiConfigs$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.this$0.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBulletBackgroundInvokeApiConfigs:");
                    sb.append(e.getMessage());
                    BdpLogger.e(str2, StringBuilderCache.release(sb));
                }
                return arrayList;
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<String>>() { // from class: com.bytedance.bdp.appbase.cpapi.impl.common.prehandler.ForeBackgroundPreHandler$getBackgroundInvokeApiConfigs$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArrayList<String> invoke() throws JSONException {
                JSONArray jSONArrayOptJSONArray;
                String str;
                ArrayList<String> arrayList = new ArrayList<>();
                try {
                    JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_background_invoke_api_config");
                    if (miniAppSettings != null && (jSONArrayOptJSONArray = miniAppSettings.optJSONArray("allow_api_list")) != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            Object obj = jSONArrayOptJSONArray.get(i);
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            arrayList.add(str);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.com.prehandler.ForeBackgroundPreHandler$getBackgroundInvokeApiConfigs$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.this$0.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBackgroundInvokeApiConfigs:");
                    sb.append(e.getMessage());
                    BdpLogger.e(str2, StringBuilderCache.release(sb));
                }
                return arrayList;
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, ArrayList<String>>>() { // from class: com.bytedance.bdp.appbase.cpapi.impl.common.prehandler.ForeBackgroundPreHandler$getBackgroundInvokeApiConfigsForSpecialMiniApp$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, ArrayList<String>> invoke() throws JSONException {
                JSONObject jSONObjectOptJSONObject;
                String str;
                HashMap<String, ArrayList<String>> map = new HashMap<>();
                try {
                    JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_background_invoke_api_config");
                    if (miniAppSettings != null && (jSONObjectOptJSONObject = miniAppSettings.optJSONObject("allow_api_list_for_special_miniapp")) != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(key);
                            if (jSONArrayOptJSONArray != null) {
                                ArrayList<String> arrayList = new ArrayList<>();
                                int length = jSONArrayOptJSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    Object obj = jSONArrayOptJSONArray.get(i);
                                    if (obj instanceof String) {
                                        str = (String) obj;
                                    } else {
                                        str = null;
                                    }
                                    arrayList.add(str);
                                }
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                map.put(key, arrayList);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.com.prehandler.ForeBackgroundPreHandler$getBackgroundInvokeApiConfigsForSpecialMiniApp$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.this$0.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBackgroundInvokeApiConfigs:");
                    sb.append(e.getMessage());
                    BdpLogger.e(str2, StringBuilderCache.release(sb));
                }
                return map;
            }
        });
        this.LJII = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<String>>() { // from class: com.bytedance.bdp.appbase.cpapi.impl.common.prehandler.ForeBackgroundPreHandler$getInteractiveBlockApiConfigs$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArrayList<String> invoke() throws JSONException {
                JSONArray jSONArrayOptJSONArray;
                ArrayList<String> arrayList = new ArrayList<>();
                try {
                    JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_background_invoke_api_config");
                    if (miniAppSettings != null && (jSONArrayOptJSONArray = miniAppSettings.optJSONArray("interactive_plugin_block_api_list")) != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (jSONArrayOptJSONArray.get(i) != null) {
                                Object obj = jSONArrayOptJSONArray.get(i);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                arrayList.add((String) obj);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.com.prehandler.ForeBackgroundPreHandler$getInteractiveBlockApiConfigs$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    String str = this.this$0.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getInteractiveBlockApiConfigs:");
                    sb.append(e.getMessage());
                    BdpLogger.e(str, StringBuilderCache.release(sb));
                }
                BdpLogger.i(this.this$0.LIZ, "getInteractiveBlockApiConfigs:" + arrayList);
                return arrayList;
            }
        });
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ForeBackgroundPreHandler", "ForeBackgroundPreHandler init");
        }
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.0JNt
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onBackground() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.LIZ.LIZ, "onBackground");
                }
                if (!this.LIZ.LIZIZ) {
                    C495290JNs c495290JNs = this.LIZ;
                    synchronized (c495290JNs) {
                        c495290JNs.LIZIZ = true;
                    }
                }
                if (DebugUtil.DEBUGLOG) {
                    C495290JNs c495290JNs2 = this.LIZ;
                    BdpLogger.d(c495290JNs2.LIZ, "mIsInBackground", Boolean.valueOf(c495290JNs2.LIZIZ));
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public final void onForeground() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.LIZ.LIZ, "onForeground");
                }
                if (this.LIZ.LIZIZ) {
                    C495290JNs c495290JNs = this.LIZ;
                    synchronized (c495290JNs) {
                        c495290JNs.LIZIZ = false;
                        Iterator it = ((ArrayList) c495290JNs.LIZJ).iterator();
                        while (it.hasNext()) {
                            AbsApiPreHandler.BlockHandleApiInfo blockHandleApiInfo = (AbsApiPreHandler.BlockHandleApiInfo) it.next();
                            blockHandleApiInfo.getMApiInvokeInfo().setBackFgTs(System.currentTimeMillis());
                            c495290JNs.continuePreHandleApi(blockHandleApiInfo);
                        }
                        ((ArrayList) c495290JNs.LIZJ).clear();
                    }
                }
                if (DebugUtil.DEBUGLOG) {
                    C495290JNs c495290JNs2 = this.LIZ;
                    BdpLogger.d(c495290JNs2.LIZ, "mIsInBackground", Boolean.valueOf(c495290JNs2.LIZIZ));
                }
            }
        });
        synchronized (this) {
            this.LIZIZ = foreBackgroundService.isBackground();
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
    public final ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        ApiInfoEntity apiInfoEntity = apiHandler.getApiInfoEntity();
        if (apiInfoEntity.syncCall) {
            if (apiInfoEntity.getForeBackStrategyInfo().getInterceptWhenBackgroundOverLimitTime() && this.LIZLLL.isStayBackgroundOverLimitTime()) {
                if (Intrinsics.areEqual("bullet", apiInvokeInfo.getParam("__from___", String.class))) {
                    if (Intrinsics.areEqual(apiInvokeInfo.getParam("__container_type___", String.class), "lynx_page") || ((ArrayList) this.LJ.getValue()).contains(apiInvokeInfo.getApiName())) {
                        return null;
                    }
                } else if (getContext().getAppInfo().isLiveInteractTool()) {
                    if (((BdpMiniAppCardService) BdpManager.getInst().getService(BdpMiniAppCardService.class)).hasResumedCard(getContext().getAppInfo().getAppId()) && !((ArrayList) this.LJII.getValue()).contains(apiInvokeInfo.getApiName())) {
                        return null;
                    }
                } else {
                    if (((ArrayList) this.LJFF.getValue()).contains(apiInvokeInfo.getApiName())) {
                        return null;
                    }
                    ArrayList arrayList = (ArrayList) ((HashMap) this.LJI.getValue()).get(getContext().getAppInfo().getAppId());
                    if (arrayList != null && arrayList.contains(apiInvokeInfo.getApiName())) {
                        return null;
                    }
                }
                return new ApiInvokeResult(true, apiHandler.buildAppInBackground());
            }
        } else if (this.LIZIZ && !apiInfoEntity.getForeBackStrategyInfo().getNotBlockWhenBackground()) {
            if (Intrinsics.areEqual("bullet", apiInvokeInfo.getParam("__from___", String.class))) {
                if (!Intrinsics.areEqual(apiInvokeInfo.getParam("__container_type___", String.class), "lynx_page")) {
                    ((ArrayList) this.LJ.getValue()).contains(apiInvokeInfo.getApiName());
                }
                return null;
            }
            if (getContext().getAppInfo().isLiveInteractTool()) {
                if (!((BdpMiniAppCardService) BdpManager.getInst().getService(BdpMiniAppCardService.class)).hasResumedCard(getContext().getAppInfo().getAppId()) || !((ArrayList) this.LJII.getValue()).contains(apiInvokeInfo.getApiName())) {
                    return null;
                }
                synchronized (this) {
                    if (this.LIZIZ) {
                        ((ArrayList) this.LIZJ).add(new AbsApiPreHandler.BlockHandleApiInfo(this, apiInvokeInfo, apiHandler));
                        return ApiInvokeResult.ASYNC_HANDLE;
                    }
                }
            } else {
                if (((ArrayList) this.LJFF.getValue()).contains(apiInvokeInfo.getApiName())) {
                    return null;
                }
                ArrayList arrayList2 = (ArrayList) ((HashMap) this.LJI.getValue()).get(getContext().getAppInfo().getAppId());
                if (arrayList2 != null && arrayList2.contains(apiInvokeInfo.getApiName())) {
                    return null;
                }
                synchronized (this) {
                    if (!this.LIZIZ) {
                        return null;
                    }
                    ((ArrayList) this.LIZJ).add(new AbsApiPreHandler.BlockHandleApiInfo(this, apiInvokeInfo, apiHandler));
                    return ApiInvokeResult.ASYNC_HANDLE;
                }
            }
        }
        return null;
    }
}
