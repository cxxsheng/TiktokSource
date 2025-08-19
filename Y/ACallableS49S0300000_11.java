package Y;

import X.ActivityC489520J1n;
import X.C0J1U;
import X.C1HBJ;
import X.C485060ItR;
import X.C491450J8y;
import android.content.Intent;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CatchChain;
import com.bytedance.bdp.appbase.chain.CertainChain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.LaunchStatus;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ACallableS49S0300000_11 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        return ((CatchChain) aCallableS49S0300000_11.l0).LIZ.invoke((Flow) aCallableS49S0300000_11.l1, (Throwable) aCallableS49S0300000_11.l2);
    }

    public static final Object call$0(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        int i;
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("root", ((MiniAppPkgInfo) aCallableS49S0300000_11.l0).root);
        if (((Ref.BooleanRef) aCallableS49S0300000_11.l1).element) {
            i = 2;
        } else {
            i = 0;
        }
        extraBuilder.kv("pkg_type", Integer.valueOf(i));
        extraBuilder.kv("meta_type", Integer.valueOf(((MiniAppFileDao) aCallableS49S0300000_11.l2).metaInfo.fromType));
        return extraBuilder.build();
    }

    public static final Object call$1(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        int i;
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("root", ((MiniAppPkgInfo) aCallableS49S0300000_11.l0).root);
        if (((Ref.BooleanRef) aCallableS49S0300000_11.l1).element) {
            i = 2;
        } else {
            i = 0;
        }
        extraBuilder.kv("pkg_type", Integer.valueOf(i));
        extraBuilder.kv("meta_type", Integer.valueOf(((MiniAppFileDao) aCallableS49S0300000_11.l2).metaInfo.fromType));
        return extraBuilder.build();
    }

    public static final Object call$3(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        C1HBJ c1hbj = (C1HBJ) aCallableS49S0300000_11.l0;
        if (c1hbj != null) {
            Object objInvoke = ((CertainChain) aCallableS49S0300000_11.l1).LJIIJ.invoke((Flow) aCallableS49S0300000_11.l2, null, c1hbj.LIZ);
            ((Flow) aCallableS49S0300000_11.l2).LJ = null;
            return objInvoke;
        }
        Function3<Flow, T, Throwable, R> function3 = ((CertainChain) aCallableS49S0300000_11.l1).LJIIJ;
        Flow flow = (Flow) aCallableS49S0300000_11.l2;
        return function3.invoke(flow, flow.LIZLLL, null);
    }

    public static final Object call$5(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        C485060ItR c485060ItR = ((C0J1U) aCallableS49S0300000_11.l0).d;
        if (c485060ItR != null) {
            String[] permissions = (String[]) aCallableS49S0300000_11.l1;
            int[] grantResults = (int[]) aCallableS49S0300000_11.l2;
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            c485060ItR.LIZ.getClass();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$6(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        InteractLaunchSchedulerService interactLaunchSchedulerService;
        LaunchInfo launchInfoLIZLLL = InteractLaunchInfoPool.LIZLLL(((SchemaInfo) aCallableS49S0300000_11.l0).getAppId());
        if (launchInfoLIZLLL != null) {
            boolean booleanExtra = false;
            if (launchInfoLIZLLL.curStatus().compareTo(LaunchStatus.Ready.INSTANCE) < 0) {
                BdpLogger.e("InteractGameXProcessActivity", "checkStartupEnable no double ready!");
            } else {
                C485060ItR c485060ItR = ((C0J1U) aCallableS49S0300000_11.l1).d;
                if (c485060ItR != null) {
                    SchemaInfo schemaInfo = (SchemaInfo) aCallableS49S0300000_11.l0;
                    LaunchData launchData = (LaunchData) aCallableS49S0300000_11.l2;
                    Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
                    Intrinsics.checkNotNullParameter(launchData, "launchData");
                    InnerInteractAppView innerInteractAppView = c485060ItR.LIZ;
                    innerInteractAppView.getClass();
                    BdpLogger.i("InnerInteractAppView", "Interact view onNewIntent");
                    BdpAppContext bdpAppContext = innerInteractAppView.d;
                    if (bdpAppContext != null && (interactLaunchSchedulerService = (InteractLaunchSchedulerService) bdpAppContext.getService(InteractLaunchSchedulerService.class)) != null) {
                        interactLaunchSchedulerService.restartOnNewIntent(schemaInfo, launchData);
                    }
                }
                C0J1U c0j1u = (C0J1U) aCallableS49S0300000_11.l1;
                Intent intent = c0j1u.getIntent();
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("MoveActivityToFrontSilent", false);
                }
                c0j1u.overrideActivityInAnimation(booleanExtra, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS49S0300000_11 aCallableS49S0300000_11) {
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(((SchemaInfo) aCallableS49S0300000_11.l0).getAppId());
        if (launchInfoLJIIIIZZ == null) {
            return null;
        }
        boolean booleanExtra = false;
        if (launchInfoLJIIIIZZ.curStatus().level < LaunchStatus.Ready.INSTANCE.level) {
            ((GameTimeline) ((ActivityC489520J1n) aCallableS49S0300000_11.l2).e.getService(GameTimeline.class)).collectEndOfNotReady(((LaunchData) aCallableS49S0300000_11.l1).routeId, ((SchemaInfo) aCallableS49S0300000_11.l0).getAppId(), "no double ready!");
            BdpLogger.e("MiniGameContainerActivity", "checkStartupEnable no double ready!");
            return null;
        }
        ((MiniGameViewService) ((ActivityC489520J1n) aCallableS49S0300000_11.l2).e.getService(MiniGameViewService.class)).onNewIntent((SchemaInfo) aCallableS49S0300000_11.l0, (LaunchData) aCallableS49S0300000_11.l1, (ActivityC489520J1n) aCallableS49S0300000_11.l2);
        if (((FeedDirectPlayCardService) ((ActivityC489520J1n) aCallableS49S0300000_11.l2).e.getService(FeedDirectPlayCardService.class)).useLandscapeRotationAnimation()) {
            C491450J8y.LIZJ(((ActivityC489520J1n) aCallableS49S0300000_11.l2).e.getCurrentActivity());
            return null;
        }
        ActivityC489520J1n activityC489520J1n = (ActivityC489520J1n) aCallableS49S0300000_11.l2;
        Intent intent = activityC489520J1n.getIntent();
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("MoveActivityToFrontSilent", false);
        }
        activityC489520J1n.overrideActivityInAnimation(booleanExtra, true);
        return null;
    }

    public ACallableS49S0300000_11(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ACallableS49S0300000_11(C0J1U c0j1u, int i, String[] strArr, int[] iArr, int i2) {
        this.$t = i2;
        this.l0 = c0j1u;
        this.l1 = strArr;
        this.l2 = iArr;
    }
}
