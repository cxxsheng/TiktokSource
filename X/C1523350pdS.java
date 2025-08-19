package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.ICJPreRenderCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo;
import com.bytedance.caijing.sdk.infra.base.api.container.IHostJSWorker;
import com.bytedance.caijing.sdk.infra.base.api.container.ILivePluginHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.ILivePluginListener;
import com.bytedance.caijing.sdk.infra.base.api.container.IPolarisHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.SilentType;
import com.bytedance.caijing.sdk.infra.base.api.container.bean.BtmInfo;
import com.bytedance.caijing.sdk.infra.base.api.container.jsworker.CJJSWorkerModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostExternalStorageDepend;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.security.android.polaris.PolarisFile;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.overrideurl.CJPayOverrideUrlLoading;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523350pdS implements IHostContainerInfo {
    public final HashMap<Function1<JSONObject, Unit>, TTWebSdk.SpecificEventListener> a = new HashMap<>();

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final IHostBulletHelper getBulletHelper() {
        return new IHostBulletHelper() { // from class: X.0pdV
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostBulletHelper
            public final Object getDefaultWebGlobalConfigService() {
                return new C1534600pvb();
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final ILivePluginHelper getLivePluginHelper() {
        return new ILivePluginHelper() { // from class: X.1G0r
            public final InterfaceC2329571G0q LIZ;

            {
                C2329561G0p c2329561G0p;
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.LLIILZL();
                    c2329561G0p = C2329561G0p.LIZ;
                } else {
                    c2329561G0p = null;
                }
                this.LIZ = c2329561G0p;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.ILivePluginHelper
            public final boolean hasPluginInstalled() {
                Boolean boolValueOf;
                InterfaceC2329571G0q interfaceC2329571G0q = this.LIZ;
                if (interfaceC2329571G0q != null) {
                    boolValueOf = Boolean.valueOf(interfaceC2329571G0q.hasPluginInstalled());
                } else {
                    boolValueOf = null;
                }
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hasInstalled: ");
                sb.append(boolValueOf);
                aLogServiceLIZJ.i("CJPayHostContainerInfo", StringBuilderCache.release(sb));
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                return true;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.ILivePluginHelper
            public final boolean hasPluginLoaded() {
                Boolean boolValueOf;
                InterfaceC2329571G0q interfaceC2329571G0q = this.LIZ;
                if (interfaceC2329571G0q != null) {
                    boolValueOf = Boolean.valueOf(interfaceC2329571G0q.hasPluginLoaded());
                } else {
                    boolValueOf = null;
                }
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hasLoaded: ");
                sb.append(boolValueOf);
                aLogServiceLIZJ.i("CJPayHostContainerInfo", StringBuilderCache.release(sb));
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                return true;
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.ILivePluginHelper
            public final void checkLiveAvailableAndInstall(final ILivePluginListener pluginListener, SilentType silentType) {
                Intrinsics.checkNotNullParameter(pluginListener, "pluginListener");
                Intrinsics.checkNotNullParameter(silentType, "silentType");
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkLiveAvailableAndInstall SilentType: ");
                sb.append(silentType.getType());
                aLogServiceLIZJ.i("CJPayHostContainerInfo", StringBuilderCache.release(sb));
                InterfaceC2329571G0q interfaceC2329571G0q = this.LIZ;
                if (interfaceC2329571G0q != null) {
                    interfaceC2329571G0q.LJFF(new InterfaceC2270251Dmm() { // from class: X.1G0s
                        @Override // X.InterfaceC2270251Dmm
                        public final void onDownloadProgressUpdate(int i) {
                            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onDownloadProgressUpdate: ");
                            sb2.append(i);
                            aLogServiceLIZJ2.i("CJPayHostContainerInfo", StringBuilderCache.release(sb2));
                            pluginListener.onDownloadProgressUpdate(i);
                        }
                    }, new InterfaceC2270331Dmu() { // from class: X.1G0t
                        @Override // X.InterfaceC2270331Dmu
                        public final void onSuccess() {
                            CJHelper.LIZJ().i("CJPayHostContainerInfo", "checkLiveAvailableAndInstall success!");
                            pluginListener.onSuccess();
                        }

                        @Override // X.InterfaceC2270331Dmu
                        public final void onFail(int i) {
                            CJHelper.LIZJ().i("CJPayHostContainerInfo", "checkLiveAvailableAndInstall fail!");
                            pluginListener.onFail(i);
                        }
                    }, silentType.getType(), new String[]{"m.l.lynx.svs.impl"});
                }
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final IPolarisHelper getPolarisHelper() {
        return new IPolarisHelper() { // from class: X.0pdT
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IPolarisHelper
            public final boolean isFileInAppSandbox(String uriPath) {
                Intrinsics.checkNotNullParameter(uriPath, "uriPath");
                try {
                    return PolarisFile.LJ(AppContextManager.INSTANCE.getApplicationContext(), uriPath);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.CJPayHostContainerInfo$getPolarisHelper$1", "isFileInAppSandbox", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return false;
                }
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final IHostJSWorker getHostJSWorker(CJJSWorkerModel cjJSWorkerModel) {
        Intrinsics.checkNotNullParameter(cjJSWorkerModel, "cjJSWorkerModel");
        return C1522010pbI.LIZ(cjJSWorkerModel);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final JSONObject getH5Perfermance(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        try {
            if (TTWebSdk.isTTWebView()) {
                return new JSONObject(new TTWebViewExtension(webView).getPerformanceMetrics("{}"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjp3", "gh5per19", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new JSONObject();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final String getHostUA(Context context, WebView webView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webView, "webView");
        return BulletService.createIBulletServicebyMonsterPlugin(false).getDefaultUA(context, webView);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final boolean openSchema(String schema, Context context) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (context != null) {
            return ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(context, schema);
        }
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, schema);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final void registerSpecificEventListener(String eventName, final Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            CJHelper.LIZJ().i("CJPayHostContainerInfo", O.C("registerSpecificEventListener, eventName: ", eventName));
            TTWebSdk.SpecificEventListener specificEventListener = new TTWebSdk.SpecificEventListener() { // from class: X.0pdU
                @Override // com.bytedance.lynx.webview.TTWebSdk.SpecificEventListener
                public final void onEvent(JSONObject jSONObject) {
                    callback.invoke(jSONObject);
                }
            };
            this.a.put(callback, specificEventListener);
            TTWebSdk.registerSpecificEventListener(eventName, specificEventListener);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjp3", "regspe3elis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final Object getStorageItem(String key, String biz) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext == null || key.length() == 0) {
            return null;
        }
        if (biz.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(applicationContext);
            if (biz.length() != 0 && (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn)) {
                return ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZ(biz, key, "", "");
            }
            return iNativeStorageProviderNativeStorage.getStorageItem(key, "", "");
        }
        Object storageItem = NativeProviderFactory.providerNativeStorage(applicationContext).getStorageItem(key, "", "");
        if (storageItem == null) {
            IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
            if (iHostExternalStorageDependLIZIZ == null) {
                return null;
            }
            return iHostExternalStorageDependLIZIZ.readStorageValue(key);
        }
        return storageItem;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final void unregisterSpecificEventListener(String eventName, Function1<? super JSONObject, Unit> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            CJHelper.LIZJ().i("CJPayHostContainerInfo", O.C("unregisterSpecificEventListener, eventName: ", eventName));
            TTWebSdk.SpecificEventListener specificEventListenerRemove = this.a.remove(callback);
            if (specificEventListenerRemove != null) {
                TTWebSdk.unRegisterSpecificEventListener(eventName, specificEventListenerRemove);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjp3", "unr1spe3elis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final boolean shouldOverrideUrlLoading(WebView webView, String str, Function0<Unit> function0) {
        return new CJPayOverrideUrlLoading().LIZLLL(webView, str, function0);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final String appendSourceBtmTokenToSchema(Activity activity, String schema, BtmInfo btmInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        String str = btmInfo.btm;
        if (str != null && str.length() != 0) {
            Map<String, ? extends Object> map = btmInfo.bcm;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm(str);
            PageFinder pageFinderVia = PageFinder.via(activity);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(BcmParams.Companion.fromMap(map));
            btmModel.setUseTopPageWhenNotFindPage(true);
            String strCreateJumpSourceBtmTokenForJSB = btmSDK.createJumpSourceBtmTokenForJSB(btmModel);
            if (strCreateJumpSourceBtmTokenForJSB != null && strCreateJumpSourceBtmTokenForJSB.length() != 0) {
                Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmTokenForJSB);
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return schema;
        }
        return schema;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final boolean setStorageItem(String key, Object data, String biz) {
        boolean storageItem;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext == null || key.length() == 0) {
            return false;
        }
        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(applicationContext);
        if (biz.length() != 0 && (iNativeStorageProviderNativeStorage instanceof InterfaceC525700Kcn)) {
            storageItem = ((InterfaceC525700Kcn) iNativeStorageProviderNativeStorage).LIZIZ(biz, key, data, "", "");
        } else {
            storageItem = iNativeStorageProviderNativeStorage.setStorageItem(key, data, null, "", "");
        }
        if (biz.length() == 0 && (data instanceof String)) {
            IHostExternalStorageDepend iHostExternalStorageDependLIZIZ = C0KVJ.LIZIZ();
            if ((iHostExternalStorageDependLIZIZ == null || !iHostExternalStorageDependLIZIZ.setStorageValue(key, data)) && !storageItem) {
                return false;
            }
            return true;
        }
        return storageItem;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IHostContainerInfo
    public final void preRender(Uri schema, Context context, long j, final ICJPreRenderCallback callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get("default_bid", IPreRenderService.class);
        if (iPreRenderService != null) {
            iPreRenderService.preRender(schema, context, j, new IPreRenderCallback() { // from class: X.0pdX
                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onSuccess(String sessionId) {
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    callback.onSuccess(sessionId);
                }

                @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                public final void onFailed(PoolResult result, String str) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    int i = C1532900psr.LIZ[result.ordinal()];
                    int i2 = 1;
                    if (i != 1) {
                        i2 = 2;
                        if (i != 2) {
                            i2 = 3;
                            if (i != 3) {
                                i2 = 4;
                                if (i != 4) {
                                    i2 = 5;
                                    if (i != 5) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                            }
                        }
                    }
                    callback.onFailed(i2, str);
                }
            });
        }
    }
}
