package X;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.app.minigame.lynx.bdpservice.impl.BdpGameBulletServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.lynx.service.LynxServiceInitializer;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.network.DefaultPrefetchProcessor;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* renamed from: X.0qgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563900qgr extends BdpGameBulletServiceImpl {
    public final String c = "BdpGameBulletServiceImpl";
    public volatile boolean d;

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final Class<? extends Activity> getBulletContainerActivityClass() {
        return BulletService.createIBulletServicebyMonsterPlugin(false).getBulletContainerActivityClass();
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final String getGeckoAccessKey() {
        GeckoGlobalConfig.ENVType eNVType;
        boolean zAreEqual = Intrinsics.areEqual("online", GeckoUtils.getGeckoXDeployment());
        if (GeckoUtils.isLocalTestChannel() && !zAreEqual) {
            eNVType = GeckoGlobalConfig.ENVType.DEV;
        } else {
            eNVType = GeckoGlobalConfig.ENVType.PROD;
        }
        if (eNVType != GeckoGlobalConfig.ENVType.PROD) {
            return "36723dc3e85a23e701d1697d57de07ed";
        }
        return "5fb33cde3ebff01c8433ddc22aac0816";
    }

    @Override // com.bytedance.bdp.app.minigame.lynx.bdpservice.impl.BdpGameBulletServiceImpl, com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final void ensureEnvInit(Application applicationContext) {
        Object objCreateFailure;
        IMiniAppDependService iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin;
        ILocalTestDepend localTestDepend;
        ILynxService iLynxServiceLIZLLL;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (this.d) {
            return;
        }
        synchronized (this) {
            if (this.d) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            BdpLogger.i(this.c, "miniapp bullet init start");
            if (ProcessUtils.isMiniGameProcess()) {
                try {
                    BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
                    LynxServiceConfig.Builder builder = new LynxServiceConfig.Builder(applicationContext);
                    String appId = hostInfo.getAppId();
                    Intrinsics.checkNotNullExpressionValue(appId, "getAppId(...)");
                    builder.LJ = appId;
                    String versionCode = hostInfo.getVersionCode();
                    Intrinsics.checkNotNullExpressionValue(versionCode, "getVersionCode(...)");
                    builder.LJFF = versionCode;
                    String deviceId = hostInfo.getDeviceId("");
                    Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                    builder.LIZIZ(deviceId);
                    hostInfo.isDebugMode();
                    String updateVersionCode = hostInfo.getUpdateVersionCode();
                    Intrinsics.checkNotNullExpressionValue(updateVersionCode, "getUpdateVersionCode(...)");
                    builder.LJII = updateVersionCode;
                    String channel = hostInfo.getChannel();
                    Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
                    builder.LJI = channel;
                    C1532150pre.LJ.getClass();
                    String str = C1532120prb.LIZ;
                    builder.LIZIZ = "gecko.zijieapi.com";
                    String accessKey = getGeckoAccessKey();
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    LynxServiceInitializer.INSTANCE.initialize(builder.LIZ());
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.bd.se.bul.BdpGameBulletServiceImpl", "ensureEnvInit", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    String str2 = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miniapp bullet LynxServiceInitializer init fail: ");
                    sb.append(thM1869exceptionOrNullimpl);
                    BdpLogger.e(str2, StringBuilderCache.release(sb));
                }
                BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
                super.ensureEnvInit(applicationContext);
                PrefetchV2.INSTANCE.initialize(applicationContext, new DefaultPrefetchProcessor());
                if (!LynxEnv.inst().hasInited() && (iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL()) != null && !iLynxServiceLIZLLL.LIZ()) {
                    iLynxServiceLIZLLL.LIZIZ(applicationContext, null);
                }
                if (DebugUtil.DEBUG && ProcessUtils.isMiniGameProcess() && (iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false)) != null && (localTestDepend = iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin.getLocalTestDepend()) != null) {
                    localTestDepend.initHbridDevTool();
                }
                String str3 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("miniapp bullet init done: dur ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                BdpLogger.i(str3, StringBuilderCache.release(sb2));
                this.d = true;
                return;
            }
            BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
            super.ensureEnvInit(applicationContext);
            PrefetchV2.INSTANCE.initialize(applicationContext, new DefaultPrefetchProcessor());
            if (!LynxEnv.inst().hasInited()) {
                iLynxServiceLIZLLL.LIZIZ(applicationContext, null);
            }
            if (DebugUtil.DEBUG) {
                localTestDepend.initHbridDevTool();
            }
            String str32 = this.c;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("miniapp bullet init done: dur ");
            sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
            BdpLogger.i(str32, StringBuilderCache.release(sb22));
            this.d = true;
            return;
        }
    }

    @Override // com.minigame.merge.miniapp.lynx.BdpGameBulletService
    public final void handleBulletCardTagClick(ViewGroup containerView, View view) {
        ILocalTestDepend localTestDepend;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        IMiniAppDependService iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false);
        if (iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin != null && (localTestDepend = iMiniAppDependServiceCreateIMiniAppDependServicebyMonsterPlugin.getLocalTestDepend()) != null) {
            localTestDepend.handleBulletCardTagClick(containerView, view);
        }
    }
}
