package com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton;

import X.AbstractC19782212Lh;
import X.C0IQF;
import X.C0X5B;
import X.C11UB;
import X.C12BW;
import X.C12CK;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19619511ig;
import X.C19631211kZ;
import X.C19634211l3;
import X.C19641711mG;
import X.InterfaceC19618211iT;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.filter.GameInfoFilter;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudPlayButtonEffect extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final Context e;
    public final String f;
    public boolean g;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        this.d.LIZ();
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZIZ() {
        long jLIZ = C19641711mG.LIZ.getValue().LIZ();
        if (jLIZ > 0) {
            String str = this.f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initCloudGame lazy ");
            sb.append(jLIZ);
            GameCPLogger.LIZJ(str, StringBuilderCache.release(sb));
            UtilityKotlinExtentionsKt.LJI(jLIZ, false, false, new ALambdaS870S0100000_39(this, 83));
            return;
        }
        LJI();
    }

    public final String LJ() {
        String str = "";
        try {
            String str2 = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJJIJ;
            if (str2 != null) {
                str = str2;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.clo12.clo29", "gtraid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public final void LJI() {
        try {
            if (this.g) {
                GameCPLogger.LIZJ(this.f, "initCloudGame already click return");
                return;
            }
            GameCPLogger.LIZJ(this.f, "initCloudGame now");
            String strLJ = LJ();
            FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), strLJ, "cg_init_begin", "cg_init_duration", true);
            IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
            if (iXPlayApiForLiveLJJIII != null) {
                if (!iXPlayApiForLiveLJJIII.isPluginInstalled()) {
                    iXPlayApiForLiveLJJIII.installPlugin(true, null);
                    GameCPLogger.LIZJ(this.f, "install cloud plugin silent");
                } else {
                    GameCPLogger.LIZJ(this.f, "cloud plugin already install");
                }
            }
            GameCPLogger.LIZJ(this.f, "pre-connect init");
            IXPlayApiForLive iXPlayApiForLiveLJJIII2 = HostProxy.getHostService().getCloudGameService().LJJIII();
            if (iXPlayApiForLiveLJJIII2 == null) {
                GameCPLogger.LIZJ(this.f, "pre-connect init failed, fail to get xplayApi");
            } else {
                iXPlayApiForLiveLJJIII2.preConnectInit(this.e, "promote_detail");
            }
            FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), strLJ, "cg_init_begin");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.clo12.clo29", "inclo2ganow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19631211kZ) {
            this.g = true;
            if (HostProxy.getHostService().getUserService().user().isLogin()) {
                LJFF((C19631211kZ) action);
                return;
            }
            Disposable disposableSubscribe = HostProxy.getHostService().getUserService().user().LIZIZ(this.e, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, action, 28), 31), new AConsumerS126S0100000_39((Function1) new ALambdaS904S0100000_20(this, 15), 31));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
    }

    public final void LJFF(C19631211kZ c19631211kZ) {
        String str;
        int iLIZLLL;
        Disposable disposableSubscribe;
        GameInfoFilter gameInfoFilter;
        String str2 = c19631211kZ.LIZ;
        if (str2 != null) {
            HostProxy.getHostService().getHostAction().smartRouterJump(this.e, str2);
        }
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", c19619511ig.LIZLLL);
        if (TextUtils.isEmpty(c19619511ig.LJ)) {
            str = "0";
        } else {
            str = c19619511ig.LJ;
        }
        linkedHashMap.put("room_id", str);
        linkedHashMap.put("game_id", c19619511ig.LIZ);
        String strValueOf = "3";
        linkedHashMap.put("upload_type", "3");
        String realNickName = HostProxy.getHostService().getUserService().user().getCurrentUser().getRealNickName();
        if (realNickName == null) {
            realNickName = "";
        }
        linkedHashMap.put("user_nick_name", realNickName);
        int i = c19619511ig.LJIIJ;
        if (i != 2) {
            strValueOf = String.valueOf(i);
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, strValueOf);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        C0IQF c0iqfLJIIIIZZ = GamecpTracker.LJIIIIZZ(C11UB.class);
        if ((c0iqfLJIIIIZZ instanceof GameInfoFilter) && (gameInfoFilter = (GameInfoFilter) c0iqfLJIIIIZZ) != null) {
            iLIZLLL = gameInfoFilter.LIZLLL(c19619511ig.LIZ, GamePlatformType.MOBILE_GAME.toTrackString());
        } else {
            iLIZLLL = 0;
        }
        linkedHashMap.put("biz_type", String.valueOf(iLIZLLL));
        linkedHashMap.put("video_id", c19619511ig.LJIIL);
        Observable<AbstractC19782212Lh<Object>> observableLogDownloadAction = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).logDownloadAction(linkedHashMap);
        if (observableLogDownloadAction != null && (disposableSubscribe = observableLogDownloadAction.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS904S0100000_20(this, 13), 31), new AConsumerS126S0100000_39((Function1) new ALambdaS904S0100000_20(this, 14), 31))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudPlayButtonEffect(Context ctx, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = ctx;
        this.f = "CloudPlayButtonEffect";
    }
}
