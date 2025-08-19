package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.IDynamicHandler;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.behavior.ui.background.BackgroundImageLoader;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.provider.ResProvider;
import com.lynx.tasm.ui.image.FrescoBackgroundImageLoader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229741C8r implements OneCardLynxInitConfigService {
    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final IDynamicHandler getDynamicHandler() {
        return null;
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final boolean useLynxImage() {
        return true;
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final BehaviorBundle behaviorBundle() {
        return new BehaviorBundle() { // from class: X.0eUJ
            @Override // com.lynx.tasm.behavior.BehaviorBundle
            public final List<Behavior> create() {
                return new ArrayList();
            }
        };
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final INativeLibraryLoader nativeLibraryLoader() {
        return new INativeLibraryLoader() { // from class: X.1C8t
            @Override // com.lynx.tasm.INativeLibraryLoader
            public final void loadLibrary(String str) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.one1.ini.ly.OneCardLynxInitConfigServiceImpl$DefaultNativeLibraryLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final AbsTemplateProvider templateProvider() {
        return new AbsTemplateProvider() { // from class: X.1C8q
            @Override // com.lynx.tasm.provider.AbsTemplateProvider
            public final void loadTemplate(String str, AbsTemplateProvider.Callback callback) {
                BdpContextService bdpContextService = (BdpContextService) BdpManager.getInst().getService(BdpContextService.class);
                if (bdpContextService == null) {
                    if (callback != null) {
                        callback.onFailed("application is null, see BdpContextService");
                    }
                } else {
                    Application hostApplication = bdpContextService.getHostApplication();
                    Intrinsics.checkExpressionValueIsNotNull(hostApplication, "appService.hostApplication");
                    BdpThreadUtil.runOnWorkIO(new RunnableC2229721C8p(this, hostApplication.getApplicationContext(), callback, str));
                }
            }
        };
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final boolean isEnableDebug() {
        BdpManager inst = BdpManager.getInst();
        Intrinsics.checkExpressionValueIsNotNull(inst, "BdpManager.getInst()");
        return inst.isDebugMode();
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final Application getApplication() {
        IBdpService service = BdpManager.getInst().getService(BdpContextService.class);
        Intrinsics.checkExpressionValueIsNotNull(service, "BdpManager.getInst().get…ntextService::class.java)");
        return ((BdpContextService) service).getHostApplication();
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final BackgroundImageLoader getBackgroundImageLoader() {
        try {
            return new FrescoBackgroundImageLoader();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.one1.ini.ly.OneCardLynxInitConfigServiceImpl", "getBackgroundImageLoader", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService
    public final ResProvider getResProvider(final Context context) {
        return new ResProvider(context) { // from class: X.1C3e
            public final Context a;

            {
                this.a = context;
            }

            @Override // com.lynx.tasm.provider.ResProvider
            public final void request(LynxResRequest lynxResRequest, final LynxResCallback lynxResCallback) {
                Map<String, String> headers = lynxResRequest.getHeaders();
                String url = lynxResRequest.getUrl();
                Intrinsics.checkExpressionValueIsNotNull(url, "requestParams.url");
                String method = lynxResRequest.getMethod();
                String extraData = lynxResRequest.getExtraData();
                Charset charsetForName = Charset.forName("UTF-8");
                byte[] bytes = null;
                if (charsetForName != null && extraData != null) {
                    bytes = extraData.getBytes(charsetForName);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setMethod(method);
                if (headers == null) {
                    headers = new LinkedHashMap<>();
                }
                bdpRequest.setHeaders(headers);
                bdpRequest.setUrl(url);
                bdpRequest.setData(bytes);
                ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).request(this.a, bdpRequest, new BdpResponseListener() { // from class: X.0qsP
                    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
                    public final void onResponse(BdpResponse resp) {
                        Intrinsics.checkExpressionValueIsNotNull(resp, "resp");
                        Map<String, String> headers2 = resp.getHeaders();
                        Intrinsics.checkExpressionValueIsNotNull(headers2, "resp.headers");
                        String str = headers2.get("Content-Type");
                        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(headers2.size()));
                        Iterator<T> it = headers2.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            linkedHashMap.put(entry.getKey(), CollectionsKt__CollectionsJVMKt.listOf(entry.getValue()));
                        }
                        LynxResResponse lynxResResponse = new LynxResResponse();
                        lynxResResponse.setStatusCode(resp.getCode());
                        lynxResResponse.setMimeType(str);
                        lynxResResponse.setEncoding("UTF-8");
                        lynxResResponse.setResponseHeaders(linkedHashMap);
                        lynxResResponse.setInputStream(resp.getBody());
                        if (resp.isSuccessful()) {
                            LynxResCallback lynxResCallback2 = lynxResCallback;
                            if (lynxResCallback2 != null) {
                                lynxResCallback2.onSuccess(lynxResResponse);
                                return;
                            }
                            return;
                        }
                        LynxResCallback lynxResCallback3 = lynxResCallback;
                        if (lynxResCallback3 == null) {
                            return;
                        }
                        lynxResCallback3.onFailed(lynxResResponse);
                    }
                });
            }
        };
    }
}
