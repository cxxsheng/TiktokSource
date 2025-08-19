package com.byted.mgl.minigame.merge.interaction;

import X.C482310Ip0;
import X.C484670Iso;
import X.InterfaceC482100Iof;
import com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionGameLaunchScheduler implements InterfaceC482100Iof {
    public static final Companion Companion = new Companion();
    public final Lazy launchScheduler$delegate;
    public final Lazy loadStateManager$delegate;
    public final C484670Iso mApp;

    public static final class Companion {
    }

    @Override // X.InterfaceC482100Iof
    public String getLaunchType() {
        return "interaction_game";
    }

    @Override // X.InterfaceC482100Iof
    public Chain<MiniAppFileDao> waitMetaResult() {
        return null;
    }

    public final C484670Iso getMApp() {
        return this.mApp;
    }

    public final LaunchScheduler getLaunchScheduler() {
        return (LaunchScheduler) this.launchScheduler$delegate.getValue();
    }

    public final LoadStateManager getLoadStateManager() {
        return (LoadStateManager) this.loadStateManager$delegate.getValue();
    }

    public final void updateSettingsWithMeta() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(5000L);
        builder.runnable(new ALambdaS842S0100000_11(this, 2));
        builder.start();
    }

    public final void onRemoteDebugFinish() {
        BdpAppHistoryService bdpAppHistoryService = (BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class);
        C484670Iso c484670Iso = this.mApp;
        bdpAppHistoryService.addToRecentApps(c484670Iso.e, c484670Iso);
        ((SuffixMetaServiceInterface) this.mApp.getService(SuffixMetaServiceInterface.class)).requestSuffixMeta();
        MetaInfo metaInfo = this.mApp.e.getMetaInfo();
        if (metaInfo != null && metaInfo.isAdSite) {
            getLaunchScheduler().showNotSupportView();
        }
    }

    public final void updateRequestMetaSuccess() {
        Chain<N> map = ((PkgSources) this.mApp.getService(PkgSources.class)).loadMiniGameFileDao().map(new ALambdaS948S0100000_11(this, 1));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        map.postOnTask(builder);
        map.map(new ALambdaS948S0100000_11(this, 2)).start();
    }

    public InteractionGameLaunchScheduler(C484670Iso mApp) {
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        this.mApp = mApp;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.launchScheduler$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 0));
        this.loadStateManager$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 1));
    }

    private final void requestGameMeta(SchemaInfo schemaInfo) {
        getLoadStateManager().setLoadState("meta_requesting");
        MiniAppFileDao fileDao = MiniAppSources.getFileDao(MiniAppSources.getFileDaoCacheId(schemaInfo));
        String schema = null;
        if (fileDao != null && fileDao.metaInfo.isLatestMeta()) {
            getLoadStateManager().setPkgSourceState(RequestType.preload);
        }
        InteractionMetaController interactionMetaController = InteractionMetaController.INSTANCE;
        SchemaInfo schemeInfo = this.mApp.e.getSchemeInfo();
        if (schemeInfo != null) {
            schema = schemeInfo.toSchema();
        }
        interactionMetaController.requestMeta(schema, new IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent>() { // from class: com.byted.mgl.minigame.merge.interaction.InteractionGameLaunchScheduler.requestGameMeta.1
            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void requestAppInfoFail(ErrorCodeEvent code) {
                Intrinsics.checkNotNullParameter(code, "code");
                InteractionGameLaunchScheduler.this.getLaunchScheduler().requestAppInfoFail(code.errorCode, code.detailMsg);
                InteractionGameLaunchScheduler.this.getLaunchScheduler().startUpError(code);
            }

            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void requestAppInfoSuccess(MiniAppMetaInfo metaInfo) {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                InteractionGameLaunchScheduler.this.onRemoteDebugFinish();
                InteractionGameLaunchScheduler.this.asyncUpdateGameMeta(metaInfo);
                InteractionGameLaunchScheduler.this.updateRequestMetaSuccess();
                ((LaunchInfoService) InteractionGameLaunchScheduler.this.getMApp().getService(LaunchInfoService.class)).initColdLaunchOption(null);
                ((JscCoreService) InteractionGameLaunchScheduler.this.getMApp().getService(JscCoreService.class)).loadStartAppLaunchTask();
            }

            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void onAppInfoInvalid(MiniAppMetaInfo metaInfo, MetaInvalidEvent event) {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                Intrinsics.checkNotNullParameter(event, "event");
                InteractionGameLaunchScheduler.this.getLaunchScheduler().startUpError(new ErrorCodeEvent(event.errorCode, event.detailMsg, event.origin, null));
                MiniAppSettingsHelper.updateSettings("miniapp_meta_invalid", false, false);
            }
        });
    }

    public final void asyncUpdateGameMeta(MiniAppMetaInfo miniAppMetaInfo) {
        SchemaInfo schemeInfo = this.mApp.e.getSchemeInfo();
        Intrinsics.checkNotNull(schemeInfo);
        if (schemeInfo.isLocalTest()) {
            return;
        }
        if (Intrinsics.areEqual(miniAppMetaInfo.source, MetaSource.Net.INSTANCE)) {
            C484670Iso c484670Iso = this.mApp;
            C482310Ip0.LJJJJLI(c484670Iso, true, c484670Iso.e.getVersion(), this.mApp.e.getVersionCode());
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO(5000L);
        Chain map = chainCreate.join(new ALambdaS587S0200000_11(this, schemeInfo, 0)).map(new ALambdaS587S0200000_11(miniAppMetaInfo, this, 1));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 0);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.byted.mgl.minigame.merge.interaction.InteractionGameLaunchScheduler$asyncUpdateGameMeta$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    @Override // X.InterfaceC482100Iof
    public void handleStartLaunch(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        this.mApp.getLog().i("InteractionGameLaunchScheduler", "#handleStartLaunch");
        getLaunchScheduler().updateStartLaunchStatus(true);
        requestGameMeta(schemaInfo);
    }
}
