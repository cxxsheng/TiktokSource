package X;

import android.app.Application;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.aweme.open.commonbasic.IMiniGameModuleService;
import com.bytedance.bdp.app.miniapp.module.CommonBasicModule;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.module.BdpInfrastructureModule;
import com.bytedance.bdp.appbase.module.EcoCoreMiscModule;
import com.bytedance.bdp.appbase.module.ExtModule;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.module.MiniGameBasicAppbaseModule;
import com.bytedance.minigame.merge.appbase.module.MiniGameBasicModule;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.open.common.cpapi.CommonApiModule;
import com.minigame.merge.miniapp.base.MiniGamePreloadAB;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapphost.game.GameModuleController;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0Iso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484670Iso extends BdpAppContext {
    public final Application a;
    public volatile LifecycleRegistry b;
    public String c = "";
    public final GameModuleController d = new GameModuleController(this);
    public final GameAppInfo e = new GameAppInfo();
    public boolean f = false;

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final IAppInfo getAppInfo() {
        return this.e;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final Application getApplicationContext() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final FragmentActivity getCurrentActivity() {
        return ((MiniAppStatusService) getService(MiniAppStatusService.class)).getCurrentActivity();
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void initServiceMap() {
        registerService(IGameModuleManagerService.class, this.d);
        this.d.initServiceMap(this);
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext, androidx.lifecycle.LifecycleOwner
    public final LifecycleRegistry getLifecycle() {
        Lifecycle lifecycle = super.getLifecycle();
        if (lifecycle instanceof LifecycleRegistry) {
            this.b = (LifecycleRegistry) lifecycle;
        }
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new LifecycleRegistry(this);
                }
            }
        }
        return this.b;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final List<AppBaseModule> getDependAppBaseModules() {
        ArrayList arrayList = new ArrayList();
        List<AppBaseModule> expandAppBaseModuleList = ((IMiniGameModuleService) BdpManager.getInst().getService(IMiniGameModuleService.class)).getExpandAppBaseModuleList();
        if (expandAppBaseModuleList != null) {
            arrayList.addAll(expandAppBaseModuleList);
        }
        AppBaseModule[] dependAppBaseModule = this.d.getDependAppBaseModule();
        if (dependAppBaseModule != null) {
            arrayList.addAll(Arrays.asList(dependAppBaseModule));
        }
        arrayList.add(new MiniGameBasicAppbaseModule());
        arrayList.add(new MiniGameBasicModule());
        arrayList.add(new EcoCoreMiscModule());
        arrayList.add(new BdpInfrastructureModule());
        arrayList.add(new CommonBasicModule());
        arrayList.add(new CommonApiModule());
        arrayList.add(new ExtModule());
        IBdpScGameService iBdpScGameService = (IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class);
        if (iBdpScGameService != null) {
            arrayList.addAll(iBdpScGameService.getScModule());
        }
        return arrayList;
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void init() {
        boolean z;
        super.init();
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_merge_game_duration_experiment");
        if (settingJson != null && settingJson.optInt("enable", 1) == 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            BdpLogger.d("MiniAppContext", "MergeGame register status service");
            ((MiniAppStatusService) getService(MiniAppStatusService.class)).onCreate();
        } else {
            BdpLogger.d("MiniAppContext", "MergeGame not register status service");
        }
    }

    public C484670Iso(Application application) {
        this.a = application;
        dispatchLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void finishApp(int i) {
        LaunchInfo launchInfoLJIIIIZZ;
        if (isDestroyed()) {
            return;
        }
        String appId = this.e.getAppId();
        if (appId != null && (launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(appId)) != null) {
            if (i != 4) {
                launchInfoLJIIIIZZ.release();
            } else {
                launchInfoLJIIIIZZ.releaseContextAndRestStatus();
            }
        }
        super.finishApp(i);
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void setSchemaInfo(SchemaInfo schemaInfo) {
        SchemaInfo schemeInfo = this.e.getSchemeInfo();
        this.e.setSchemeInfo(schemaInfo);
        if (schemeInfo == null) {
            setStartUpTimeMs(Long.valueOf(SystemClock.elapsedRealtime()));
            BdpPool.runOnMain(new Runnable() { // from class: X.0Isp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iOrdinal = this.a.getLifecycle().getCurrentState().ordinal();
                    Lifecycle.Event event = Lifecycle.Event.ON_START;
                    if (iOrdinal < event.ordinal()) {
                        this.a.dispatchLifecycleEvent(event);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdp.appbase.context.BdpAppContext
    public final void preloadContext(String str, String str2, ExtraParams extraParams) {
        if (MiniGamePreloadAB.LIZ()) {
            ((PreloadManager) getService(PreloadManager.class)).preloadOnProcessInit(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        }
    }
}
