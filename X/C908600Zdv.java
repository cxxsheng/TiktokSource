package X;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.wornhole.Wormhole;
import com.bytedance.android.livesdk.config.LIVE_WORMHOLE_CONFIG;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908600Zdv implements InterfaceC908650Ze0 {
    public final /* synthetic */ Wormhole LIZ;

    @Override // X.InterfaceC908650Ze0
    public final void LIZIZ() {
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZ.LJI);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZ.LJIIIIZZ);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZ.LJII);
        GlobalHandler.LIZIZ().postDelayed(this.LIZ.LJI, Wormhole.LJI());
    }

    @Override // X.InterfaceC908650Ze0
    public final void LIZ() {
        int i;
        LiveRoomState curState;
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        InterfaceC282640Avj realAction3;
        InterfaceC275220Ajl currentFragment2;
        InterfaceC275220Ajl realAction4;
        ILivePlayerClient currentClient;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPredictEnter ");
        sb.append(this.LIZ.LIZIZ);
        C04OU.LIZ(StringBuilderCache.release(sb));
        Wormhole wormhole = this.LIZ;
        C277150Ams c277150Ams = wormhole.LIZ;
        if (c277150Ams != null && (i = wormhole.LIZIZ) >= 0) {
            Intrinsics.checkNotNull(c277150Ams);
            if (i < c277150Ams.getCount()) {
                this.LIZ.getClass();
                if (Wormhole.LJIIIZ()) {
                    return;
                }
                C277150Ams c277150Ams2 = this.LIZ.LIZ;
                Intrinsics.checkNotNull(c277150Ams2);
                InterfaceC275220Ajl interfaceC275220AjlLJJII = c277150Ams2.LJJII(this.LIZ.LIZIZ);
                if (((Boolean) this.LIZ.LJIIIZ.getValue()).booleanValue() && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && !currentClient.getHasFirstFrame()) {
                    C04OU.LIZ("isFirstFrameLimit");
                    return;
                }
                InterfaceC282640Avj interfaceC282640Avj2 = this.LIZ.LIZLLL;
                if (interfaceC282640Avj2 != null && (realAction3 = interfaceC282640Avj2.getRealAction()) != null && (currentFragment2 = realAction3.getCurrentFragment()) != null && (realAction4 = currentFragment2.getRealAction()) != null) {
                    curState = realAction4.getCurState();
                } else {
                    curState = null;
                }
                if (((Boolean) this.LIZ.LJIIJ.getValue()).booleanValue() && curState != LiveRoomState.LIVE_STARTED && curState != LiveRoomState.PREPARED) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isEnterSuccessLimit,CurState:");
                    sb2.append(curState);
                    C04OU.LIZ(StringBuilderCache.release(sb2));
                    return;
                }
                if (((Boolean) this.LIZ.LJIIJJI.getValue()).booleanValue() && (interfaceC282640Avj = this.LIZ.LIZLLL) != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null && !realAction2.isAllWidgetLoaded()) {
                    C04OU.LIZ("isWidgetLoadLimit,");
                    return;
                }
                if (interfaceC275220AjlLJJII != null && !this.LIZ.LJIIIIZZ(interfaceC275220AjlLJJII)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("enterWormhole ");
                    sb3.append(this.LIZ.LIZIZ);
                    C04OU.LIZ(StringBuilderCache.release(sb3));
                    InterfaceC275220Ajl realAction5 = interfaceC275220AjlLJJII.getRealAction();
                    this.LIZ.getClass();
                    realAction5.enterWormhole(LIVE_WORMHOLE_CONFIG.INSTANCE.getValue().LJ);
                    QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZ.LJI);
                    GlobalHandler.LIZIZ().postDelayed(this.LIZ.LJII, Wormhole.LJII().LJIIJ);
                    QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LIZ.LJIIIIZZ);
                    GlobalHandler.LIZIZ().postDelayed(this.LIZ.LJIIIIZZ, Wormhole.LJI());
                    return;
                }
                C04OU.LIZ("task end, next fragment == null or isCurrentFragment");
                Wormhole wormhole2 = this.LIZ;
                wormhole2.LIZIZ = -1;
                wormhole2.LIZJ = false;
                return;
            }
        }
        Wormhole wormhole3 = this.LIZ;
        wormhole3.LIZIZ = -1;
        wormhole3.LIZJ = false;
    }

    public C908600Zdv(Wormhole wormhole) {
        this.LIZ = wormhole;
    }
}
