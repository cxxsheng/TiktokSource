package X;

import android.app.Application;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12K9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12K9 implements BdpDevToolService {
    public volatile boolean a;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean skipLiveCastWhiteCheck() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final void initCoverage() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean skipFeedPlayScene() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean isUseWebLivePlayer() {
        ILocalTestDepend localTestDepend;
        if (!DebugUtil.isLocalTest() || (localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend()) == null) {
            return false;
        }
        return localTestDepend.enableUseWebLivePlayerTool();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean isUseWebVideo() {
        ILocalTestDepend localTestDepend;
        if (!DebugUtil.isLocalTest() || (localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend()) == null) {
            return false;
        }
        return localTestDepend.enableUseWebVideoTool();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean boeSkipDomainCheck() {
        ILocalTestDepend localTestDepend;
        if (!DebugUtil.isLocalTest() || (localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend()) == null || !localTestDepend.enableBoeSkipDomainCheck()) {
            return false;
        }
        return DebugUtil.getDevEnvEntity().isBoe();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean boeSkipHttpCheck() {
        ILocalTestDepend localTestDepend;
        if (!DebugUtil.isLocalTest() || (localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend()) == null || !localTestDepend.enableBoeSkipHttpCheck()) {
            return false;
        }
        return DebugUtil.getDevEnvEntity().isBoe();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final BdpDevToolService.DevEnvEntity getDevEnvEntity() {
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null && baseLibDepend.isMainProcess()) {
            BdpLogger.i(FunctoolsKt.LIZIZ(this), "fetch DevEnvEntity in main process");
            LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
            if (localTestApi.enableBoe()) {
                String boeLane = localTestApi.getBoeLane();
                Intrinsics.checkNotNullExpressionValue(boeLane, "getBoeLane(...)");
                return new BdpDevToolService.DevEnvEntity(true, false, boeLane);
            }
            if (localTestApi.enablePpe()) {
                String ppeLane = localTestApi.getPpeLane();
                Intrinsics.checkNotNullExpressionValue(ppeLane, "getPpeLane(...)");
                return new BdpDevToolService.DevEnvEntity(false, true, ppeLane);
            }
            return new BdpDevToolService.DevEnvEntity(false, false, "prod");
        }
        BdpLogger.i(FunctoolsKt.LIZIZ(this), "failed, fetching DevEnvEntity in child process is not allowed");
        return new BdpDevToolService.DevEnvEntity(false, false, "prod");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final BdpDevToolService.ReflectResult reflectInChildProcess(JSONObject model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new BdpDevToolService.ReflectResult(1000, "env error");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final BdpDevToolService.ReflectResult reflectInMainProcess(JSONObject model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new BdpDevToolService.ReflectResult(1000, "env error");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService
    public final boolean initWrangler(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (!Intrinsics.areEqual(BdpAppInfoUtil.getInstance().getChannel(), "local_test") || (!ProcessUtil.isMiniAppProcess(application) && !ProcessUtil.isMiniGameProcess(application))) {
            BdpLogger.e(FunctoolsKt.LIZIZ(this), "wrangler must init in local_test channel and child process");
            return false;
        }
        if (!this.a) {
            synchronized (Boolean.valueOf(this.a)) {
                if (this.a) {
                    BdpLogger.d(FunctoolsKt.LIZIZ(this), "wrangler already init");
                    return true;
                }
                try {
                    ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).initWranglerInChildProcess(application);
                    this.a = true;
                    BdpLogger.d(FunctoolsKt.LIZIZ(this), "wrangler init successfully");
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.dev3.BdpDevToolServiceImpl", "initWrangler", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        }
        BdpLogger.d(FunctoolsKt.LIZIZ(this), "wrangler already init");
        return true;
    }
}
