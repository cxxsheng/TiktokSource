package Y;

import X.C1031970cqu;
import X.C11M2;
import X.C12IV;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteCommentAnchorImpl;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.GameCenterLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.InitGameCenterTask;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2;
import com.ss.android.ugc.aweme.ad_xplayer_impl.viewmodel.AdXPlayerViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ACallableS132S0200000_39 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS132S0200000_39 aCallableS132S0200000_39) {
        ((XGroundPlayer) aCallableS132S0200000_39.l0).stop();
        ((XGroundPlayer) aCallableS132S0200000_39.l0).reset();
        ((XGroundPlayer) aCallableS132S0200000_39.l0).enableAudio(false);
        ((AdXPlayerContainerV2) aCallableS132S0200000_39.l1).e = null;
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS132S0200000_39 aCallableS132S0200000_39) {
        ((XGroundPlayer) aCallableS132S0200000_39.l0).stop();
        ((XGroundPlayer) aCallableS132S0200000_39.l0).reset();
        ((XGroundPlayer) aCallableS132S0200000_39.l0).enableAudio(false);
        ((AdXPlayerViewModel) aCallableS132S0200000_39.l1).h = null;
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS132S0200000_39 aCallableS132S0200000_39) {
        Object objCreateFailure;
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl = (GamePromoteCommentAnchorImpl) aCallableS132S0200000_39.l0;
        C1031970cqu c1031970cqu = (C1031970cqu) aCallableS132S0200000_39.l1;
        try {
            ((C12IV) gamePromoteCommentAnchorImpl.LIZLLL.getValue()).LIZ(gamePromoteCommentAnchorImpl.LJIILIIL(c1031970cqu), gamePromoteCommentAnchorImpl.LJIILJJIL(c1031970cqu.LIZJ), "promote_icon");
            C12IV c12iv = (C12IV) gamePromoteCommentAnchorImpl.LIZLLL.getValue();
            Aweme awemeLJIILIIL = gamePromoteCommentAnchorImpl.LJIILIIL(c1031970cqu);
            c12iv.getClass();
            C12IV.LIZIZ(awemeLJIILIIL);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.GamePromoteCommentAnchorImpl$sendClickEventSync$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        GamePromoteCommentAnchorImpl gamePromoteCommentAnchorImpl2 = (GamePromoteCommentAnchorImpl) aCallableS132S0200000_39.l0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendClickEventSync Exception=");
            sb.append(thM1869exceptionOrNullimpl);
            String strRelease = StringBuilderCache.release(sb);
            gamePromoteCommentAnchorImpl2.getClass();
            GamePromoteCommentAnchorImpl.LJIJ(strRelease);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$1(ACallableS132S0200000_39 aCallableS132S0200000_39) {
        try {
            C12IV c12iv = (C12IV) ((GamePromoteFeedAnchorImpl) aCallableS132S0200000_39.l0).k.getValue();
            Aweme aweme = ((VideoItemParams) aCallableS132S0200000_39.l1).getAweme();
            String eventType = ((VideoItemParams) aCallableS132S0200000_39.l1).getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c12iv.LIZ(aweme, eventType, "promote_icon");
            C12IV c12iv2 = (C12IV) ((GamePromoteFeedAnchorImpl) aCallableS132S0200000_39.l0).k.getValue();
            Aweme aweme2 = ((VideoItemParams) aCallableS132S0200000_39.l1).getAweme();
            c12iv2.getClass();
            C12IV.LIZIZ(aweme2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$sendClickEventSync$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aCallableS132S0200000_39.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendClickEventSync Exception=");
            sb.append(e);
            gamePromoteFeedAnchorImpl.LJJIIZI(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS132S0200000_39 aCallableS132S0200000_39) {
        Boolean bool;
        Map<String, Object> liveSettings;
        Object obj;
        Boolean bool2;
        Map<String, Object> liveSettings2;
        InitGameCenterTask initGameCenterTask = (InitGameCenterTask) aCallableS132S0200000_39.l0;
        Context context = (Context) aCallableS132S0200000_39.l1;
        initGameCenterTask.getClass();
        Object obj2 = null;
        try {
            GameCenterServiceImpl.LJ(context);
            IGameCPService gameCPService = GameCPManager.getGameCPService();
            if (gameCPService != null && (liveSettings2 = gameCPService.getLiveSettings()) != null) {
                obj = liveSettings2.get("close_request");
            } else {
                obj = null;
            }
            if ((!(obj instanceof Boolean) || (bool2 = (Boolean) obj) == null || !bool2.booleanValue()) && AccountProxyService.userService().isLogin()) {
                new C11M2(context).LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini3", "ingace", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            IGameCPService gameCPService2 = GameCPManager.getGameCPService();
            if (gameCPService2 != null) {
                gameCPService2.prepareGameCenterBridge(context);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ini3", "ingace", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        try {
            IGameCPService gameCPService3 = GameCPManager.getGameCPService();
            if (gameCPService3 != null && (liveSettings = gameCPService3.getLiveSettings()) != null) {
                obj2 = liveSettings.get("open_log");
            }
            if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null && bool.booleanValue()) {
                GameCenterLog.LIZ = true;
            }
            if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                IGameCPService gameCPService4 = GameCPManager.getGameCPService();
                if (gameCPService4 != null) {
                    gameCPService4.LLZLL();
                }
            } else {
                GAppOrderDownloader.getInstance().start();
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ini3", "ingace", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
        }
        try {
            IGameCPService gameCPService5 = GameCPManager.getGameCPService();
            if (gameCPService5 != null) {
                gameCPService5.LLZZLLIL();
            }
            IGameCPService gameCPService6 = GameCPManager.getGameCPService();
            if (gameCPService6 != null) {
                gameCPService6.Z();
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ini3", "ingace", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
        }
        return Unit.INSTANCE;
    }

    public ACallableS132S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
