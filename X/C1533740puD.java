package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.locallife.aweme.groupon.api.IGuessLikeSaasPreloadHandleService;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.GuessLikeSaasPreloadService;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.model.DecodeInfo;
import com.bytedance.locallife.cube.api.model.GeckoInfo;
import com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.UIImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.bullet.experiment.PoiBulletImageAsyncCreateExperiment;
import com.ss.android.ugc.aweme.poi.bullet.experiment.PoiDirectTemplateBundlePassAB;
import com.ss.android.ugc.aweme.poi.service.ILifeLynxTemplateDataConfigService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0puD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533740puD extends BaseLynxGlobalConfigService {
    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IBulletLoadLifeCycle.Base() { // from class: X.0cEJ
            public WeakReference<IKitViewService> a;

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) {
                IKitViewService iKitViewService;
                Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
                WeakReference<IKitViewService> weakReference = this.a;
                if (weakReference != null && (iKitViewService = weakReference.get()) != null) {
                    iKitViewService.sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(final Uri uri, final IKitViewService iKitViewService) {
                IGuessLikeSaasPreloadHandleService iGuessLikeSaasPreloadHandleServiceLIZ;
                View viewRealView;
                LynxView lynxView;
                LynxContext lynxContext;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (iKitViewService != null) {
                    this.a = new WeakReference<>(iKitViewService);
                }
                EventBusWrapper.register(this);
                if (C1020003s3.LIZ(uri.getQueryParameter("preload_dyncomponent"), ProfileManager.VERSION)) {
                    ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
                    final C1533740puD c1533740puD = this.b;
                    backgroundExecutor.execute(new Runnable() { // from class: X.02hP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewRealView2;
                            C1533740puD c1533740puD2 = c1533740puD;
                            Uri uri2 = uri;
                            IKitViewService iKitViewService2 = iKitViewService;
                            c1533740puD2.getClass();
                            JsonObject jsonObjectLIZ = null;
                            if (iKitViewService2 != null) {
                                viewRealView2 = iKitViewService2.realView();
                            } else {
                                viewRealView2 = null;
                            }
                            if (!(viewRealView2 instanceof LynxView)) {
                                C1533740puD.LJJLIL(uri2, "view is not LynxView", false);
                                return;
                            }
                            C02IF c02if = (C02IF) SettingsManager.getInstance().getValueSafely("poi_dito_preload", C02IF.class, null);
                            if (c02if != null && c02if.LIZIZ() == 1) {
                                C1533740puD.LJJLIL(uri2, "useGecko is true", false);
                                return;
                            }
                            try {
                                LynxView lynxView2 = (LynxView) viewRealView2;
                                C02IF c02if2 = (C02IF) SettingsManager.getInstance().getValueSafely("poi_dito_preload", C02IF.class, null);
                                if (c02if2 != null) {
                                    jsonObjectLIZ = c02if2.LIZ();
                                }
                                C1533740puD.LJJLIIJ(uri2, lynxView2, jsonObjectLIZ);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.bul.poi81", "repredycom2", "java/lang/Throwable", ProfileManager.VERSION);
                                ALog.e("POILynxGlobalConfigService", th);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("error:");
                                sb.append(th);
                                C1533740puD.LJJLIL(uri2, StringBuilderCache.release(sb), false);
                            }
                        }
                    });
                }
                if (C1020003s3.LIZ(uri.getQueryParameter("enable_image_load_opt"), ProfileManager.VERSION)) {
                    View viewRealView2 = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (lynxContext = lynxView.getLynxContext()) != null) {
                        lynxContext.setPrefetchImageOnCreate(true);
                        lynxContext.setEnableAsyncImageCallback(true);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("It should be LynxView,but is ");
                        if (iKitViewService != null) {
                            viewRealView2 = iKitViewService.realView();
                        }
                        sb.append(viewRealView2);
                        Ensure.ensureNotReachHere(new RuntimeException(StringBuilderCache.release(sb)));
                    }
                }
                C1533740puD c1533740puD2 = this.b;
                ContextProviderFactory contextProviderFactory = providerFactory;
                c1533740puD2.getClass();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGuessLikeSaasPreloadHandleService.class, false);
                if (serviceFromMap != null) {
                    iGuessLikeSaasPreloadHandleServiceLIZ = (IGuessLikeSaasPreloadHandleService) serviceFromMap;
                } else {
                    iGuessLikeSaasPreloadHandleServiceLIZ = GuessLikeSaasPreloadService.LIZ();
                }
                iGuessLikeSaasPreloadHandleServiceLIZ.handle(contextProviderFactory, uri);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                WeakReference<IKitViewService> weakReference = this.a;
                if (weakReference != null) {
                    weakReference.clear();
                }
                EventBusWrapper.unregister(this);
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final List<?> createBehaviors(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Lazy lazy = PoiBulletImageAsyncCreateExperiment.LIZ;
        if (((Boolean) PoiBulletImageAsyncCreateExperiment.LIZ.getValue()).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Behavior() { // from class: X.0qs8
                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new AutoSizeImage();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                    return new FlattenUIImage(lynxContext);
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new UIImage(lynxContext);
                }
            });
            return arrayList;
        }
        return super.createBehaviors(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Map<String, Object> defaultCommonProps = BulletService.createIBulletServicebyMonsterPlugin(false).getDefaultCommonProps(providerFactory);
        if (defaultCommonProps != null) {
            try {
                LJJLIIIJLLLLLLLZ(providerFactory, TypeIntrinsics.asMutableMap(defaultCommonProps));
                Result.m1866constructorimpl(Unit.INSTANCE);
                return defaultCommonProps;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.bul.poi81", "gcon50", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return defaultCommonProps;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService
    public final TemplateData getTemplateDataByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Set services = ServiceManager.get().getServices(ILifeLynxTemplateDataConfigService.class);
        Intrinsics.checkNotNull(services);
        Iterator it = services.iterator();
        while (it.hasNext()) {
            TemplateData templateDataByUrl = ((ILifeLynxTemplateDataConfigService) it.next()).getTemplateDataByUrl(url);
            if (templateDataByUrl instanceof TemplateData) {
                return templateDataByUrl;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService
    public final TemplateBundle getTemplateBundleByUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C8287035m c8287035m = (C8287035m) PoiDirectTemplateBundlePassAB.LIZIZ.getValue();
        if (!c8287035m.LIZIZ()) {
            return null;
        }
        List<C784200Uil> listLIZ = c8287035m.LIZ();
        boolean z = false;
        if (listLIZ == null || listLIZ.isEmpty()) {
            return null;
        }
        C1GFA.LIZ.getClass();
        GeckoInfo geckoInfo = GeckoInfo.Companion.parse(url);
        if (geckoInfo == null || geckoInfo.getChannel().length() == 0 || geckoInfo.getBundle().length() == 0) {
            return null;
        }
        for (C784200Uil c784200Uil : listLIZ) {
            if (Intrinsics.areEqual(c784200Uil.LIZIZ(), geckoInfo.getChannel()) && Intrinsics.areEqual(c784200Uil.LIZ(), geckoInfo.getBundle())) {
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        DecodeInfo templateBundleByUrl = LynxTemplateDecodeImpl.INSTANCE.getTemplateBundleByUrl(geckoInfo.getChannel(), geckoInfo.getBundle());
        if (templateBundleByUrl == null) {
            return null;
        }
        return templateBundleByUrl.getBundle();
    }

    public final void LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, Map<String, Object> map) {
        ComponentCallbacks2 activity;
        AVPublishInfo aVPublishInfoN;
        Context context = (Context) contextProviderFactory.provideInstance(Context.class);
        IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) contextProviderFactory.provideInstance(IBulletActivityWrapper.class);
        if (iBulletActivityWrapper == null || (activity = iBulletActivityWrapper.getActivity()) == null) {
            if (context != null && (context instanceof Activity)) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if ((activity instanceof C0KLP) && (aVPublishInfoN = ((C0KLP) activity).N()) != null && aVPublishInfoN.isCreationIdUpdated()) {
            map.put("to_comment_id", aVPublishInfoN.getCreationId());
        }
    }

    public static void LJJLIL(Uri uri, String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("success", str2);
        map.put("url", uri.toString());
        if (str == null) {
            str = "";
        }
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        C1002310c54.LIZJ("poi_preload_dynamic_component_result", map);
    }

    public static void LJJLIIJ(Uri uri, LynxView lynxView, JsonObject jsonObject) {
        JsonElement jsonElement;
        JsonArray asJsonArray;
        JsonArray asJsonArray2;
        JsonElement jsonElement2;
        JsonArray asJsonArray3;
        boolean zContains;
        if (jsonObject == null) {
            LJJLIL(uri, "dynamic_component_config is null", false);
            return;
        }
        String queryParameter = uri.getQueryParameter("channel");
        if (queryParameter != null && (jsonElement = jsonObject.get(queryParameter)) != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
            int size = asJsonArray.size();
            int i = 0;
            while (i < size) {
                JsonObject asJsonObject = asJsonArray.get(i).getAsJsonObject();
                i++;
                JsonElement jsonElement3 = asJsonObject.get("conditions");
                if (jsonElement3 != null && (asJsonArray2 = jsonElement3.getAsJsonArray()) != null && (jsonElement2 = asJsonObject.get("components")) != null && (asJsonArray3 = jsonElement2.getAsJsonArray()) != null) {
                    int size2 = asJsonArray2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        JsonObject asJsonObject2 = asJsonArray2.get(i2).getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                        C699302hQ c699302hQ = new C699302hQ(asJsonObject2);
                        String queryParameter2 = uri.getQueryParameter(c699302hQ.LIZ);
                        if (queryParameter2 == null) {
                            queryParameter2 = "null";
                        }
                        String str = c699302hQ.LIZIZ;
                        if (Intrinsics.areEqual(str, "=")) {
                            zContains = ((ArrayList) c699302hQ.LIZJ).contains(queryParameter2);
                        } else if (Intrinsics.areEqual(str, "!=") && ((ArrayList) c699302hQ.LIZJ).contains(queryParameter2)) {
                            zContains = false;
                        } else {
                            zContains = true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("检查预取条件, key: ");
                        sb.append(c699302hQ.LIZ);
                        sb.append(", query: ");
                        sb.append(queryParameter2);
                        sb.append(", value: ");
                        sb.append(c699302hQ.LIZJ);
                        sb.append(", result: ");
                        sb.append(zContains);
                        ALog.i("POILynxGlobalConfigService", StringBuilderCache.release(sb));
                        if (zContains) {
                        }
                    }
                    int size3 = asJsonArray3.size();
                    String[] strArr = new String[size3];
                    for (int i3 = 0; i3 < size3; i3++) {
                        String asString = asJsonArray3.get(i3).getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                        strArr[i3] = asString;
                    }
                    lynxView.preloadDynamicComponents(strArr);
                    LJJLIL(uri, null, true);
                    return;
                }
            }
            LJJLIL(uri, "no match condition", false);
        }
    }
}
