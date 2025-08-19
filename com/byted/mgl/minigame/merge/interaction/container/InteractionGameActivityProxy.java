package com.byted.mgl.minigame.merge.interaction.container;

import X.C0IZ9;
import X.C457000HpH;
import X.C473260IaP;
import X.C492890JEm;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.minigame.merge.interaction.context.InteractionAppContext;
import com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.byted.mgl.minigame.merge.interaction.view.InteractionLaunchViewManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.api.container.IGameContainerDelegate;
import com.bytedance.interaction.game.api.container.IInteractionAppService;
import com.bytedance.interaction.game.api.container.IMergeInteractionAppService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractionGameActivityProxy extends BaseAppbrandGameActivity implements IGameContainer {
    public static final Companion Companion = new Companion();
    public final IGameContainerDelegate delegate;
    public LaunchLoadingView mLaunchLoadingView;
    public final SchemaInfo schemaInfo;

    public static final class Companion {
    }

    public /* bridge */ /* synthetic */ void addKeyBoardTextChangeListener(TextWatcher textWatcher) {
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ ApplicationInfo getApplicationInfo() {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ File getCacheDir() {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ int getEngineCode() {
        return 0;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ File getExternalCacheDir() {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ File getExternalFilesDir(String str) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ File getFilesDir() {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ String getPackageCodePath() {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ String getSharedPreferencesName(String str) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ Resources.Theme getTheme(Resources.Theme theme) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ boolean interceptIntentData(Intent intent, BdpAppContext bdpAppContext) {
        return false;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ Boolean onKeyUp(int i, KeyEvent keyEvent) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ void onLowMemory() {
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ Boolean onTouchEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public /* bridge */ /* synthetic */ void onTrimMemory(int i) {
    }

    public final IGameContainerDelegate getDelegate() {
        return this.delegate;
    }

    public final SchemaInfo getSchemaInfo() {
        return this.schemaInfo;
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public void removeLoadingView() {
        removeLoadingLayout();
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public void attachTitleBar() {
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.attachTitleBar(this.mGameTitleBar);
        }
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public ViewGroup getRootView() {
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            return iGameContainerDelegate.getRootView();
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public boolean isFullScreen() {
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            return iGameContainerDelegate.isFullScreen();
        }
        return false;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void noPermission() {
        super.noPermission();
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.noPermission();
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void offline() {
        super.offline();
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.offline();
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void showNotSupportView() {
        super.showNotSupportView();
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.showNotSupportView();
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public View getLoadingView() {
        LaunchLoadingView launchLoadingView = this.mLaunchLoadingView;
        if (launchLoadingView == null) {
            return ((MiniGameLaunchViewService) getAppContext().getService(MiniGameLaunchViewService.class)).createLoadingView();
        }
        return launchLoadingView;
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public void initLoadingLayout() {
        AppBrandLogger.d("InteractionGameActivityProxy", "initLoadingLayout ");
        InteractionLaunchViewManager interactionLaunchViewManager = InteractionLaunchViewManager.INSTANCE;
        SchemaInfo schemaEntity = getSchemaEntity();
        Intrinsics.checkNotNull(schemaEntity);
        this.mLaunchLoadingView = (LaunchLoadingView) interactionLaunchViewManager.getLoadView(schemaEntity);
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.byted.mgl.minigame.merge.interaction.container.InteractionGameActivityProxy.initLoadingLayout.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContext appContext = InteractionGameActivityProxy.this.getAppContext();
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                C492890JEm c492890JEmLIZ = C457000HpH.LIZ(appContext);
                InteractionGameActivityProxy interactionGameActivityProxy = InteractionGameActivityProxy.this;
                if (interactionGameActivityProxy.isShowingLoadingView && c492890JEmLIZ != null) {
                    MiniGameLaunchViewService miniGameLaunchViewService = interactionGameActivityProxy.mMiniGameLaunchViewService;
                    FragmentActivity mActivity = interactionGameActivityProxy.mActivity;
                    Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                    miniGameLaunchViewService.showRightAgeImgTips(mActivity, c492890JEmLIZ);
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onDestroy() {
        super.onDestroy();
        InteractionMetaController.INSTANCE.onDestroy();
        ((InteractionSdkService) getAppContext().getService(InteractionSdkService.class)).unRegisterDelegate();
        InteractionServiceManager interactionServiceManager = InteractionServiceManager.INSTANCE;
        IInteractionAppService iInteractionAppService = (IInteractionAppService) interactionServiceManager.getService(IInteractionAppService.class);
        if (iInteractionAppService != null) {
            iInteractionAppService.removeInteractionGame(this.schemaInfo.getAppId());
        }
        IMergeInteractionAppService iMergeInteractionAppService = (IMergeInteractionAppService) interactionServiceManager.getService(IMergeInteractionAppService.class);
        if (iMergeInteractionAppService != null) {
            iMergeInteractionAppService.removeInteractionGame(this.schemaInfo.getAppId());
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean setRequestedOrientation(int i) {
        return Boolean.FALSE;
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public void doPause(int i) {
        super.doPause(i);
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.doPause(i);
        }
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public void doResume(int i) {
        super.doResume(i);
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.doResume(i);
        }
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity, X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoSuccess(IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        super.requestAppInfoSuccess(appInfo);
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.requestAppInfoSuccess();
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public void updateLoadingState(int i) {
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).miniAppDownloadInstallProgress(i);
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public void onInteractionGameSucceed(long j) {
        this.isFirstFramePaint = true;
        statShowFirstPageEvent(getSchemaEntity());
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnGameFirstPaint();
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).stopRenderTime();
        preloadMenuDialogRes();
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 3));
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public void createJsContext(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createJsContext, napiEnv: ");
        sb.append(j);
        BdpLogger.i("InteractionGameActivityProxy", StringBuilderCache.release(sb));
        TMIRuntime tMIRuntime = (TMIRuntime) ((JsRuntimeService) getMiniAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && tMIRuntime != null) {
            AbsentValue<Handler> mLynxJsHandler = tMIRuntime.getMLynxJsHandler();
            if (mLynxJsHandler != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                QmiHandler.setName2(transmitHandler, "InteractionGameActivityProxy_createJsContext");
                mLynxJsHandler.setValueIfAbsent(transmitHandler);
            }
            AbsentValue<Long> mNapiEnvValue = tMIRuntime.getMNapiEnvValue();
            if (mNapiEnvValue != null) {
                mNapiEnvValue.setValueIfAbsent(Long.valueOf(j));
            }
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public void onInteractionGameFail(Integer num, String str) {
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).stopRenderTime();
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainer
    public void event(String eventKey, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(params, "params");
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(eventKey, getAppContext(), null, null);
        c473260IaPLIZ.LIZ.addKVJsonObject(params);
        c473260IaPLIZ.LIZ();
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity
    public void realFinishApp(int i, int i2) {
        super.realFinishApp(i, i2);
        BdpLogger.i("InteractionGameActivityProxy", "interaction finish app");
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoFail(ErrorCode errorCode, String str) {
        String code;
        super.requestAppInfoFail(errorCode, str);
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            if (errorCode == null || (code = errorCode.getCode()) == null) {
                code = "";
            }
            iGameContainerDelegate.requestAppInfoFail(code, str);
        }
    }

    @Override // com.bytedance.interaction.game.api.lifecycle.IGameLifecycleService
    public void onCreate(Bundle extra, String schema) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
        if (schemaInfo != null) {
            onCreate(schemaInfo, LaunchData.Companion.createLaunchData(false, new SafeBundle(extra)));
        }
    }

    @Override // com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity, X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onCreate(SchemaInfo schemaEntity, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.onCreate(schemaEntity, launchData);
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLoadState("rendering");
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).startRenderTime();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnActivityReady(activity);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionGameActivityProxy(FragmentActivity activity, IGameContainerDelegate iGameContainerDelegate, SchemaInfo schemaInfo) {
        super(InteractionAppContext.INSTANCE.getOrCreateAppContext(schemaInfo, schemaInfo.getAppId()), activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        this.delegate = iGameContainerDelegate;
        this.schemaInfo = schemaInfo;
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setCurrentActivity(activity);
        ((InteractionSdkService) getAppContext().getService(InteractionSdkService.class)).registerDelegate(iGameContainerDelegate);
    }
}
