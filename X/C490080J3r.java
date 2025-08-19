package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService.BdpAnnieXLynxModelBuilder;
import com.bytedance.bdp.app.miniapp.anniex.lynxViewComponent.LynxViewComponent;
import com.bytedance.bdp.app.miniapp.anniex.runtime.TMALynxBackgroundRuntime;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleModel;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.annie.callback.IAnnieLynxViewLifeCycle;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.container.listeners.IBdpActivityResultListener;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.lynx.BdpBulletService;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* renamed from: X.0J3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490080J3r implements BdpAnnieContainerService, com.tt.miniapp.annie.BdpAnnieContainerService {
    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final BaseAppComponent createLynxViewComponent(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (appContext instanceof MiniAppContext) {
            return new LynxViewComponent((MiniAppContext) appContext);
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final JSONObject getAppLaunchData(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (appContext instanceof MiniAppContext) {
            return ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).getAppLaunchData();
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void sendAppEnterBackground(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (appContext instanceof MiniAppContext) {
            ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).sendAppEnterBackground();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final String findEmbedIdByContainer(BdpAppContext appContext, String containerId) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        if (appContext instanceof MiniAppContext) {
            return ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).findEmbedIdByContainerId(containerId);
        }
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void operateLynxViewComponent(BaseAppComponent component, JSONObject data) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(data, "data");
        if (component instanceof LynxViewComponent) {
            ((LynxViewComponent) component).LIZ(data);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void sendAppEnterForeground(BdpAppContext appContext, SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (appContext instanceof MiniAppContext) {
            ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).sendAppEnterForeground(schemaInfo, false);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void sendOnAppRouteFromWebView(BdpAppContext appContext, JSONObject data) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(data, "data");
        if (appContext instanceof MiniAppContext) {
            ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).sendOnAppRouteFromWebView(data);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void setActivityResultListener(Activity activity, IBdpActivityResultListener iBdpActivityResultListener) {
        MiniAppBaseContainerActivity miniAppBaseContainerActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof MiniAppBaseContainerActivity) && (miniAppBaseContainerActivity = (MiniAppBaseContainerActivity) activity) != null) {
            miniAppBaseContainerActivity.setActivityResultListener(iBdpActivityResultListener);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final BaseRenderView getAnnieRenderViewById(BdpAppContext appContext, int i) {
        Object next;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Iterator<T> it = ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).getRenderViewList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((BaseRenderView) next).getRenderViewId() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (BaseRenderView) next;
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void refreshLynxBackgroundWithBaseBundle(final String from, final IBaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(new Runnable() { // from class: X.0IYI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application = C0IYJ.LIZ;
                String from2 = from;
                IBaseBundleModel baseBundle2 = baseBundle;
                Intrinsics.checkNotNullParameter(from2, "from");
                Intrinsics.checkNotNullParameter(baseBundle2, "baseBundle");
                boolean z = true;
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#refreshLynxJsRuntimeByBaseBundle, baseBundle=");
                sb.append(baseBundle2.getVersionInfo().getUpdateVersionInt());
                sb.append(", hasCache=");
                if (C0IYJ.LIZIZ == null) {
                    z = false;
                }
                sb.append(z);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("LynxJsRuntimeCache", objArr);
                if (C0IYJ.LIZIZ != null) {
                    C0IYJ.LIZIZ("", from2, baseBundle2);
                }
            }
        });
        builder.start();
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void preloadLynxPage(String lynxSchema, boolean z) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        Uri uri = Uri.parse(lynxSchema);
        LynxViewBuilderParams lynxViewBuilderParams = new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, true, null, false, 1.0f);
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpBulletService.ensureEnvInit(application);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload LynxPage enable_prefetch: ");
        sb.append(z);
        sb.append(" : ");
        sb.append(StringsKt___StringsKt.take(lynxSchema, CameraPositionSearchWaitTime.DEFAULT));
        sb.append(' ');
        BdpLogger.i("BdpAnnieContainerServiceImpl", StringBuilderCache.release(sb));
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("miniapp", MapsKt__MapsKt.emptyMap(), lynxViewBuilderParams, false);
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        annieXLynxModelBuilder.build(uri, true, (TemplateData) null, (Map<String, ? extends Object>) null, false, "annieXCard", z);
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void onAppHotLaunch(BdpAppContext appContext, boolean z, String routeID) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(routeID, "routeID");
        if (appContext instanceof MiniAppContext) {
            ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).onAppHotLaunch(z, routeID);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService, com.tt.miniapp.annie.BdpAnnieContainerService
    public final void sendMsgToLynxTmaCore(BdpAppContext appContext, String event, JSONObject data) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (appContext instanceof MiniAppContext) {
            ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).sendMsgToLynxTmaCore(event, data, null);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void sendMsgToLynxTmaCoreSync(BdpAppContext appContext, String event, JSONObject data) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (appContext instanceof MiniAppContext) {
            ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).sendMsgToLynxTmaCoreSync(event, data, null);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final void preloadLynxRuntime(final String appID, final String from, final IBaseBundleModel iBaseBundleModel, final String str, final PreloadEntryType entryType) {
        Intrinsics.checkNotNullParameter(appID, "appID");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(new Runnable() { // from class: X.0IXJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
                Intrinsics.checkNotNullExpressionValue(application, "application");
                bdpBulletService.ensureEnvInit(application);
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadLynxRuntime: ");
                    sb.append(appID);
                    sb.append(", ");
                    sb.append(str);
                    sb.append(", ");
                    sb.append(entryType);
                    BdpLogger.i("BdpAnnieContainerServiceImpl", StringBuilderCache.release(sb));
                }
                Lazy lazy = BdpAnnieConfig.LIZ;
                if (BdpAnnieConfig.LIZ(appID)) {
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    JsRuntimeCache.preloadIdleJsc(str2, TMARuntime.JsRuntimeType.MERGELYNX, entryType);
                    return;
                }
                Application application2 = C0IYJ.LIZ;
                C0IYJ.LIZIZ(appID, from, iBaseBundleModel);
            }
        });
        builder.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final TMARuntime createLynxMergeRuntime(boolean z, boolean z2, BaseBundleModel baseBundle, PreloadEntryType preloadEntryType, String preloadId) {
        InterfaceC490160J3z c0iyg;
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(preloadEntryType, "preloadEntryType");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpBulletService.ensureEnvInit(application);
        Application application2 = C0IYJ.LIZ;
        Application applicationContext = C0IYJ.LIZ;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        C490150J3y c490150J3y = new C490150J3y(applicationContext);
        c490150J3y.LJFF = true;
        c490150J3y.LIZIZ = true;
        c490150J3y.LIZJ = true;
        c490150J3y.LJI = z;
        c490150J3y.LJII = z2;
        c490150J3y.LIZLLL = baseBundle;
        c490150J3y.LJ = true;
        c490150J3y.LJIIIIZZ = !Intrinsics.areEqual(preloadEntryType, PreloadEntryType.Launch.INSTANCE);
        LynxGroup.LynxGroupBuilder lynxGroupBuilder = new LynxGroup.LynxGroupBuilder();
        lynxGroupBuilder.setGroupName("miniapp");
        lynxGroupBuilder.setPreloadJSPaths(null);
        lynxGroupBuilder.setEnableDynamicV8(c490150J3y.LIZIZ);
        lynxGroupBuilder.setEnableJSGroupThread(Boolean.valueOf(c490150J3y.LIZJ));
        lynxGroupBuilder.setEnableCanvas(true);
        LynxGroup lynxGroupBuild = lynxGroupBuilder.build();
        BaseBundleModel baseBundleModel = c490150J3y.LIZLLL;
        Intrinsics.checkNotNull(baseBundleModel);
        long updateVersionInt = baseBundleModel.getBaseBundleModel().getVersionInfo().getUpdateVersionInt();
        LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions = new LynxBackgroundRuntimeOptions();
        lynxBackgroundRuntimeOptions.setLynxGroup(lynxGroupBuild);
        lynxBackgroundRuntimeOptions.setPendingCoreJsLoad(c490150J3y.LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLynxJSRuntime lynxGroup：");
        sb.append(lynxGroupBuild.hashCode());
        sb.append(' ');
        sb.append(lynxGroupBuild.getID());
        sb.append(", baseBundle:");
        sb.append(updateVersionInt);
        sb.append(" enableV8:");
        sb.append(c490150J3y.LIZIZ);
        sb.append(" uniqueThread:");
        sb.append(c490150J3y.LIZJ);
        sb.append(' ');
        sb.append(c490150J3y.LJIIIIZZ);
        BdpLogger.i("LynxJsRuntimeCache", StringBuilderCache.release(sb));
        if (c490150J3y.LJFF) {
            Context context = c490150J3y.LIZ;
            BaseBundleModel baseBundleModel2 = c490150J3y.LIZLLL;
            Intrinsics.checkNotNull(baseBundleModel2);
            String id = lynxGroupBuild.getID();
            Intrinsics.checkNotNullExpressionValue(id, "lynxGroup.id");
            c0iyg = new TMALynxBackgroundRuntime(context, lynxBackgroundRuntimeOptions, baseBundleModel2, id, c490150J3y.LJI, c490150J3y.LJII, c490150J3y.LJIIIIZZ);
        } else {
            Context context2 = c490150J3y.LIZ;
            String id2 = lynxGroupBuild.getID();
            Intrinsics.checkNotNullExpressionValue(id2, "lynxGroup.id");
            c0iyg = new C0IYG(context2, lynxBackgroundRuntimeOptions, id2, updateVersionInt);
        }
        c0iyg.LIZ(preloadEntryType.name);
        Intrinsics.checkNotNull(c0iyg, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.anniex.runtime.TMALynxBackgroundRuntime");
        return (TMARuntime) c0iyg;
    }

    @Override // com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService
    public final View createAnnieLynxView(BdpAppContext appContext, String url, String templateDataJson, Map<String, ? extends Object> globalProps, String str, final IAnnieLynxViewLifeCycle lifeCycle) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(templateDataJson, "templateDataJson");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        if (appContext instanceof MiniAppContext) {
            ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).ensureEnvInit(appContext.getApplicationContext());
            final AnnieContainerContextService annieContainerContextService = (AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class);
            AnnieContainerContextService.BdpAnnieXLynxModelBuilder bdpAnnieXLynxModelBuilder = annieContainerContextService.new BdpAnnieXLynxModelBuilder();
            bdpAnnieXLynxModelBuilder.LIZ = url;
            TemplateData templateDataFromString = TemplateData.fromString(templateDataJson);
            Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(jsonString)");
            templateDataFromString.updateWithTemplateData(bdpAnnieXLynxModelBuilder.LIZIZ);
            bdpAnnieXLynxModelBuilder.LIZIZ = templateDataFromString;
            bdpAnnieXLynxModelBuilder.LIZIZ(globalProps);
            final AnnieXLynxModel annieXLynxModelLIZ = bdpAnnieXLynxModelBuilder.LIZ();
            if (str != null) {
                annieContainerContextService.addContainerId2EmbedId(annieXLynxModelLIZ.getSessionId(), str);
            }
            C490090J3s c490090J3sCreateAnnieLynxView = annieContainerContextService.createAnnieLynxView(annieXLynxModelLIZ, new C894320Yvz() { // from class: X.0J3w
                @Override // X.C894320Yvz
                public final void onDestroy() {
                    annieContainerContextService.removeContainerId2EmbedId(annieXLynxModelLIZ.getSessionId());
                }

                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                    lifeCycle.onLoadSuccess(annieXLynxView);
                }

                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str2) {
                    IAnnieLynxViewLifeCycle iAnnieLynxViewLifeCycle = lifeCycle;
                    if (str2 == null) {
                        str2 = "";
                    }
                    iAnnieLynxViewLifeCycle.onLoadFail(str2);
                }

                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    lifeCycle.onLoadStart();
                }

                @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onLoadFail(uri, e);
                    IAnnieLynxViewLifeCycle iAnnieLynxViewLifeCycle = lifeCycle;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    iAnnieLynxViewLifeCycle.onLoadFail(message);
                }
            });
            c490090J3sCreateAnnieLynxView.LIZIZ();
            return c490090J3sCreateAnnieLynxView.LJII;
        }
        return null;
    }
}
