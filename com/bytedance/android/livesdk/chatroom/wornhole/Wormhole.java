package com.bytedance.android.livesdk.chatroom.wornhole;

import X.C04OU;
import X.C277150Ams;
import X.C630990OiE;
import X.C636820Ord;
import X.C908600Zdv;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import X.RunnableC908590Zdu;
import X.RunnableC908610Zdw;
import X.RunnableC908630Zdy;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.wornhole.Wormhole;
import com.bytedance.android.livesdk.config.LIVE_WORMHOLE_CONFIG;
import com.bytedance.android.livesdkapi.model.WormholeConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Wormhole {
    public C277150Ams LIZ;
    public boolean LIZJ;
    public InterfaceC282640Avj LIZLLL;
    public int LIZIZ = -1;
    public final C636820Ord LJ = new C636820Ord();
    public final C908600Zdv LJFF = new C908600Zdv(this);
    public final RunnableC908590Zdu LJI = new Runnable() { // from class: X.0Zdu
        public CallbackRunnable _d_p;

        /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
        
            if (r2 == com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO) goto L38;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 333
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC908590Zdu.run():void");
        }
    };
    public final RunnableC908610Zdw LJII = new Runnable() { // from class: X.0Zdw
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC275220Ajl realAction;
            this.a.getClass();
            if (Wormhole.LJII().LJIIIZ) {
                C04OU.LIZ("mTimeOutCheckTask run...");
                Wormhole wormhole = this.a;
                InterfaceC275220Ajl interfaceC275220AjlLJ = wormhole.LJ(wormhole.LIZIZ);
                if (interfaceC275220AjlLJ != null && (realAction = interfaceC275220AjlLJ.getRealAction()) != null && realAction.isInWormhole()) {
                    interfaceC275220AjlLJ.getRealAction().wormholeNoStreamCheck();
                }
            }
        }
    };
    public final RunnableC908630Zdy LJIIIIZZ = new Runnable() { // from class: X.0Zdy
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C04OU.LIZ("run mSurviveCheckTask");
            Wormhole wormhole = this.a;
            wormhole.LIZLLL(wormhole.LIZIZ);
            Wormhole wormhole2 = this.a;
            wormhole2.LIZIZ = -1;
            wormhole2.LIZJ = false;
        }
    };
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(471));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(470));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(472));

    public static WormholeConfig LJII() {
        WormholeConfig value = LIVE_WORMHOLE_CONFIG.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static long LJI() {
        long j = LIVE_WORMHOLE_CONFIG.INSTANCE.getValue().LIZJ;
        if (j < 0) {
            return 5000L;
        }
        return j;
    }

    public final int LJFF() {
        int i;
        InterfaceC275220Ajl interfaceC275220AjlLJ;
        C277150Ams c277150Ams = this.LIZ;
        if (c277150Ams != null && (i = this.LIZIZ) >= 0) {
            Intrinsics.checkNotNull(c277150Ams);
            if (i < c277150Ams.getCount() && (interfaceC275220AjlLJ = LJ(this.LIZIZ)) != null && interfaceC275220AjlLJ.getRealAction().isInWormhole()) {
                return this.LIZIZ;
            }
            return -1;
        }
        return -1;
    }

    public final void LJIIJ() {
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJI);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJIIIIZZ);
        LIZLLL(this.LIZIZ);
        this.LIZ = null;
        this.LIZLLL = null;
        this.LIZIZ = -1;
        this.LIZJ = false;
    }

    public static boolean LJIIIZ() {
        Integer num;
        LiveData factor$default;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "is_peak_time", -1, false, false, 12, null)) != null) {
            num = (Integer) factor$default.getValue();
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            C04OU.LIZ("is in limit stream time by factor...");
            return true;
        }
        if (num != null && num.intValue() == 0) {
            C04OU.LIZ("is not in limit stream time by factor...");
            return false;
        }
        if (LJII().mStreamLimitStartTime > 0 && LJII().mStreamLimitEndTime > 0) {
            int i = LJII().mStreamLimitStartTime;
            int i2 = LJII().mStreamLimitEndTime + 1;
            Calendar calendar = Calendar.getInstance();
            C630990OiE.LIZ.getClass();
            calendar.setTimeInMillis(C630990OiE.LIZIZ + System.currentTimeMillis());
            int i3 = (calendar.get(11) * 60) + calendar.get(12);
            if (i <= i3 && i3 < i2) {
                C04OU.LIZ("is in limit stream time...");
                return true;
            }
        }
        return false;
    }

    public final InterfaceC275220Ajl LJ(int i) {
        C277150Ams c277150Ams = this.LIZ;
        if (c277150Ams != null && i >= 0 && i < c277150Ams.getCount()) {
            return c277150Ams.LJJII(i);
        }
        return null;
    }

    public final void LIZJ(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJ;
        C277150Ams c277150Ams = this.LIZ;
        if (c277150Ams != null && i >= 0) {
            Intrinsics.checkNotNull(c277150Ams);
            if (i < c277150Ams.getCount() && (interfaceC275220AjlLJ = LJ(i)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exitWormhole ");
                sb.append(i);
                C04OU.LIZ(StringBuilderCache.release(sb));
                interfaceC275220AjlLJ.getRealAction().exitWormhole();
            }
        }
    }

    public final void LIZIZ(int i) {
        C277150Ams c277150Ams;
        InterfaceC275220Ajl interfaceC275220AjlLJ;
        if (!LIVE_WORMHOLE_CONFIG.INSTANCE.getValue().LIZ) {
            return;
        }
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJI);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJIIIIZZ);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJII);
        int i2 = this.LIZIZ;
        if (i2 > 0 && i != i2 && (c277150Ams = this.LIZ) != null) {
            Intrinsics.checkNotNull(c277150Ams);
            if (i2 < c277150Ams.getCount() && (interfaceC275220AjlLJ = LJ(i2)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exitWormhole ");
                sb.append(i2);
                C04OU.LIZ(StringBuilderCache.release(sb));
                InterfaceC275220Ajl realAction = interfaceC275220AjlLJ.getRealAction();
                if (realAction != null) {
                    realAction.exitWormhole();
                }
                InterfaceC275220Ajl realAction2 = interfaceC275220AjlLJ.getRealAction();
                if (realAction2 != null) {
                    realAction2.stopPlayerForNextRoomPrePullStream();
                }
            }
        }
        this.LIZIZ = -1;
        this.LIZJ = false;
    }

    public final void LIZLLL(int i) {
        InterfaceC275220Ajl interfaceC275220AjlLJ;
        C277150Ams c277150Ams = this.LIZ;
        if (c277150Ams != null && i >= 0) {
            Intrinsics.checkNotNull(c277150Ams);
            if (i < c277150Ams.getCount() && (interfaceC275220AjlLJ = LJ(i)) != null && !LJIIIIZZ(interfaceC275220AjlLJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exitWormhole ");
                sb.append(i);
                C04OU.LIZ(StringBuilderCache.release(sb));
                InterfaceC275220Ajl realAction = interfaceC275220AjlLJ.getRealAction();
                if (realAction != null) {
                    realAction.exitWormhole();
                }
                InterfaceC275220Ajl realAction2 = interfaceC275220AjlLJ.getRealAction();
                if (realAction2 != null) {
                    realAction2.stopPlayerForNextRoomPrePullStream();
                }
            }
        }
    }

    public final boolean LJIIIIZZ(InterfaceC275220Ajl interfaceC275220Ajl) {
        InterfaceC275220Ajl realAction;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        InterfaceC282640Avj realAction2;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext2;
        InterfaceC275220Ajl realAction3 = interfaceC275220Ajl.getRealAction();
        ILivePlayerClient iLivePlayerClientPlayer = null;
        if (realAction3 != null && realAction3.roomPlayerContext() != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && (iLivePlatformPlayerRoomPlayerContext = realAction.roomPlayerContext()) != null && iLivePlatformPlayerRoomPlayerContext.player() != null && this.LIZLLL != null) {
            InterfaceC275220Ajl realAction4 = interfaceC275220Ajl.getRealAction();
            if (realAction4 != null && (iLivePlatformPlayerRoomPlayerContext2 = realAction4.roomPlayerContext()) != null) {
                iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext2.player();
            }
            if (iLivePlayerClientPlayer != LivePlatformPlayerManager.getCurrentClient()) {
                InterfaceC282640Avj interfaceC282640Avj = this.LIZLLL;
                if (interfaceC282640Avj != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null && interfaceC275220Ajl == realAction2.getCurrentFragment()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJIIJJI(int i) {
        if (i >= 0 && i + 1 == this.LIZIZ && !this.LIZJ) {
            this.LIZJ = true;
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJI);
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJIIIIZZ);
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJII);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post mPrePullTask ");
            sb.append(this.LIZIZ);
            sb.append("; delay ");
            LIVE_WORMHOLE_CONFIG live_wormhole_config = LIVE_WORMHOLE_CONFIG.INSTANCE;
            long j = live_wormhole_config.getValue().LIZIZ;
            long j2 = 1000;
            if (j < 0) {
                j = 1000;
            }
            sb.append(j);
            C04OU.LIZ(StringBuilderCache.release(sb));
            Handler handlerLIZIZ = GlobalHandler.LIZIZ();
            RunnableC908590Zdu runnableC908590Zdu = this.LJI;
            long j3 = live_wormhole_config.getValue().LIZIZ;
            if (j3 >= 0) {
                j2 = j3;
            }
            handlerLIZIZ.postDelayed(runnableC908590Zdu, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r6, int r7) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.wornhole.Wormhole.LIZ(int, int):void");
    }
}
