package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.service.SimplePanelStateDispatchService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.GameCastStrategy;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$getGameCastAbility$1$1;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicMethodManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS7S0110100_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467150oAo implements InterfaceC1466640o9z, InterfaceC1466740oA9 {
    public final PluginContext a;
    public final ILivePluginInstanceLauncher<?, ?> b;
    public final InterfaceC1467300oB3 c;
    public final Handler d;
    public final RunnableC1467210oAu e;

    @Override // X.InterfaceC1466740oA9
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1466740oA9
    public final void onEnterBackground() {
    }

    @Override // X.InterfaceC1466740oA9
    public final void onEnterForeground() {
    }

    @Override // X.InterfaceC1466740oA9
    public final void LIZIZ() {
        if (!this.a.getPluginInfo().LJIILLIIL) {
            return;
        }
        ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).resumeCast(0);
    }

    @Override // X.InterfaceC1466640o9z
    public final void LJIIIIZZ() {
        if (!this.a.getPluginInfo().LJIILLIIL) {
            return;
        }
        ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).minimizeCast();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cast_scene", "single");
        linkedHashMap.put("cast_biz_value", "mini_game");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenprojection_cancel_button_click", linkedHashMap, Room.class);
    }

    @Override // X.InterfaceC1466640o9z
    public final void LIZ(boolean z) {
        C1465310o7q.LJFF("GameCastAbility", "start to stop single game cast");
        if (z) {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).stopCastWithDialog(this.a.getContext(), "more_panel");
        } else {
            ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).stopCast(0);
        }
    }

    @Override // X.InterfaceC1466640o9z
    public final void LJII(boolean z) {
        C1465310o7q.LJFF("GameCastAbility", "start single game cast");
        if (this.a.getPluginInfo().LJIILLIIL) {
            C1465310o7q.LJIIJ("GameCastAbility", "game is casting, can't start again");
            return;
        }
        PluginContext pluginContext = this.a;
        if (pluginContext.getCurrentGameCastStrategy(pluginContext.isSingleGameCastEnabled()) != GameCastStrategy.VIDEO_SINGLE) {
            C1465310o7q.LJIIJ("GameCastAbility", "game cast is not supported");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PanelType panelType = this.a.getPanelType();
        if (panelType == null) {
            panelType = PanelType.PANEL_TYPE_X_SCREEN;
        }
        SonicMethodManager.INSTANCE.screenshot(this.a.getPluginInfo().LIZIZ, panelType.getWidth(), panelType.getHeight(), new ALambdaS7S0110100_30(jCurrentTimeMillis, this, z, 1), new ALambdaS54S0210000_30(this, panelType, z, 5));
    }

    public final void LIZLLL(final Bitmap bitmap, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final PanelType panelType = this.a.getPanelType();
        if (panelType == null) {
            panelType = PanelType.PANEL_TYPE_X_SCREEN;
        }
        this.d.post(new Runnable() { // from class: X.0oAm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                new Canvas(bitmap).drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f06214e));
                C639220OvV c639220OvV = new C639220OvV();
                final C1467150oAo c1467150oAo = this;
                PanelType panelType2 = panelType;
                final Bitmap bitmap2 = bitmap;
                final long j = jCurrentTimeMillis;
                final boolean z2 = z;
                c639220OvV.LIZ = 1;
                c639220OvV.LIZJ = c1467150oAo.a.getPluginInfo().LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("小玩法：");
                String strLIZ = c1467150oAo.a.getPluginInfo().LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                sb.append(strLIZ);
                c639220OvV.LIZLLL = StringBuilderCache.release(sb);
                c639220OvV.LJII = panelType2.getWidth();
                c639220OvV.LJI = panelType2.getHeight();
                c639220OvV.LJIIIIZZ = c1467150oAo.a.getContext();
                c639220OvV.LJIIJ = bitmap2;
                Object obj = c1467150oAo.a.getPluginInfo().LIZLLL.get("OPEN_APP_ICON_URL");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                c639220OvV.LJIIJJI = str;
                c639220OvV.LJIIIZ = new InterfaceC639290Ovc(j, c1467150oAo, z2, bitmap2) { // from class: X.0oAn
                    public final /* synthetic */ long LIZ;
                    public final /* synthetic */ C1467150oAo LIZIZ;
                    public final /* synthetic */ Bitmap LIZJ;

                    @Override // X.InterfaceC639290Ovc
                    public final void LIZLLL(String str2) {
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void LJFF() {
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void LIZJ() {
                        this.LIZIZ.a.getRuntime().LJIIIZ(null);
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void LJI() {
                        this.LIZIZ.a.getRuntime().LIZ();
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void LIZIZ() {
                        C1465310o7q.LJFF("GameCastAbility", "real start cast, duration=", Long.valueOf(System.currentTimeMillis() - this.LIZ));
                        C1467150oAo c1467150oAo2 = this.LIZIZ;
                        Bitmap bitmap3 = this.LIZJ;
                        c1467150oAo2.getClass();
                        C1465310o7q.LJFF("GameCastAbility", "on start single game cast");
                        ToastUtil.centerToast(c1467150oAo2.a.getContext().getString(R.string.__res_0x7f11a931));
                        c1467150oAo2.a.getPluginInfo().LJIILLIIL = true;
                        System.currentTimeMillis();
                        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).sendGameCastStatusSEI(true, null);
                        InteractGameLocalStatusUtils.LIZJ("in_game_cast", String.valueOf(true));
                        c1467150oAo2.d.postDelayed(c1467150oAo2.e, 6000L);
                        c1467150oAo2.c.LIZIZ(bitmap3);
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void LJ() {
                        C1465310o7q.LJFF("GameCastAbility", "real stop cast");
                        C1467150oAo c1467150oAo2 = this.LIZIZ;
                        c1467150oAo2.getClass();
                        C1465310o7q.LJFF("GameCastAbility", "on stop single game cast");
                        c1467150oAo2.a.getPluginInfo().LJIILLIIL = false;
                        ILivePluginInstanceLauncher<?, ?> iLivePluginInstanceLauncher = c1467150oAo2.b;
                        if (iLivePluginInstanceLauncher != null) {
                            iLivePluginInstanceLauncher.setSurface(c1467150oAo2.a.getPluginInfo().LIZIZ, null);
                        }
                        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).sendGameCastStatusSEI(false, null);
                        InteractGameLocalStatusUtils.LIZJ("in_game_cast", String.valueOf(false));
                        QmiHandler.removeCallbacks2(c1467150oAo2.d, c1467150oAo2.e);
                        c1467150oAo2.c.LIZJ();
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void LIZ(IInputVideoStream stream) {
                        Intrinsics.checkNotNullParameter(stream, "stream");
                        this.LIZIZ.c.LIZ(stream);
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void setSurface(Surface surface) {
                        C1467150oAo c1467150oAo2 = this.LIZIZ;
                        ILivePluginInstanceLauncher<?, ?> iLivePluginInstanceLauncher = c1467150oAo2.b;
                        if (iLivePluginInstanceLauncher != null) {
                            iLivePluginInstanceLauncher.setSurface(c1467150oAo2.a.getPluginInfo().LIZIZ, surface);
                        }
                    }

                    @Override // X.InterfaceC639290Ovc
                    public final void onFrameAvailable(int i, int i2, int i3, long j2) {
                        this.LIZIZ.c.onFrameAvailable();
                    }

                    {
                        this.LIZJ = bitmap2;
                    }
                };
                ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startCast(c639220OvV);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0oAu] */
    public C1467150oAo(PluginContext pluginContext, ILivePluginInstanceLauncher iLivePluginInstanceLauncher, SonicGamePlugin$getGameCastAbility$1$1 listener) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = pluginContext;
        this.b = iLivePluginInstanceLauncher;
        this.c = listener;
        Handler handlerLIZIZ = GlobalHandler.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(handlerLIZIZ, "getMainHandler(...)");
        this.d = handlerLIZIZ;
        this.e = new Runnable() { // from class: X.0oAu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1467150oAo c1467150oAo = this.a;
                c1467150oAo.getClass();
                double streamRealFps = ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getStreamRealFps();
                if (streamRealFps > 0.0d) {
                    ((OpenPlatformMonitorService) c1467150oAo.a.getService(OpenPlatformMonitorService.class)).LJFF(streamRealFps);
                }
                c1467150oAo.d.postDelayed(c1467150oAo.e, 6000L);
            }
        };
        SimplePanelStateDispatchService simplePanelStateDispatchService = (SimplePanelStateDispatchService) pluginContext.getService(SimplePanelStateDispatchService.class);
        simplePanelStateDispatchService.getClass();
        ((ArrayList) simplePanelStateDispatchService.c).add(this);
    }
}
