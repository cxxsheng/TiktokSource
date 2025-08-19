package com.bytedance.android.live.room.navi.tetris;

import X.C06EV;
import X.C06XK;
import X.C1528505rs;
import X.C1619206Fn;
import X.C1689206ch;
import X.C1699506eM;
import X.C1756906nc;
import X.InterfaceC1613830rzO;
import X.InterfaceC1631406Kf;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702406ep;
import X.InterfaceC1876707Go;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeRoomNavigatorTetris extends LiveTetris implements InterfaceC1631406Kf, InterfaceC1668106Yi {
    public ViewGroup o;
    public ViewGroup p;
    public TextView q;
    public TextView r;
    public MarqueeTextView s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6162t;
    public final LandscapeRoomNavigatorTetris$timerListener$1 u = new RoomTimer.Listener() { // from class: com.bytedance.android.live.room.navi.tetris.LandscapeRoomNavigatorTetris$timerListener$1
        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final String getTag() {
            return "MergedVsTitle";
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final boolean onTick(long j, long j2, int i) {
            long j3 = j * j2;
            if (j3 >= PageSessionHandleDelay.DEFAULT && i == 0) {
                LandscapeRoomNavigatorTetris landscapeRoomNavigatorTetris = this.LIZ;
                MarqueeTextView marqueeTextView = landscapeRoomNavigatorTetris.s;
                if (marqueeTextView != null) {
                    marqueeTextView.startMarqueeIfNeed(new ALambdaS887S0100000_3(landscapeRoomNavigatorTetris, 126));
                }
                return true;
            }
            if (j3 >= 103000 && i == 1) {
                LandscapeRoomNavigatorTetris landscapeRoomNavigatorTetris2 = this.LIZ;
                MarqueeTextView marqueeTextView2 = landscapeRoomNavigatorTetris2.s;
                if (marqueeTextView2 != null) {
                    marqueeTextView2.startMarqueeIfNeed(new ALambdaS887S0100000_3(landscapeRoomNavigatorTetris2, NitaOptAB.OPEN_ALL));
                }
                return true;
            }
            return false;
        }
    };

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C06EV.class);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1702406ep<RoomTimer> interfaceC1702406epLJIILJJIL;
        RoomTimer value;
        super.onDestroy();
        MarqueeTextView marqueeTextView = this.s;
        if (marqueeTextView != null) {
            marqueeTextView.cancelAnimation();
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIILJJIL = interfaceC1613830rzOLIZJ.LJIILJJIL()) != null && (value = interfaceC1702406epLJIILJJIL.getValue()) != null) {
            value.removeListener(this.u);
        }
        Disposable disposable = this.f6162t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String LJJJIL() {
        IRoom iRoomMiddlewareRoom;
        IEpisodeExtraInfo episodeExtra;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        IEpisodeExtraInfo episodeExtra2;
        VSCameraInfo vSCameraInfoLJIILLIIL2;
        String title;
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        String title2 = null;
        if (dataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        } else {
            iRoomMiddlewareRoom = null;
        }
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null && vSCameraInfoLJIILLIIL.cameraType == VSCameraType.CAMERA_TYPE_MATCH.getValue()) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 == null || (vSCameraInfoLJIILLIIL2 = interfaceC1876707GoLJIIJJI2.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) == null || (title = vSCameraInfoLJIILLIIL2.getTitle()) == null) {
                if (iRoomMiddlewareRoom != null && (episodeExtra2 = iRoomMiddlewareRoom.getEpisodeExtra()) != null) {
                    title2 = episodeExtra2.getTitle();
                }
                return String.valueOf(title2);
            }
            return title;
        }
        if (iRoomMiddlewareRoom != null && (episodeExtra = iRoomMiddlewareRoom.getEpisodeExtra()) != null) {
            title2 = episodeExtra.getTitle();
        }
        return String.valueOf(title2);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.tetris.LandscapeRoomNavigatorTetris.LJJIJLIJ():void");
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI());
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3dcc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._0sd_res_0x7f0aae5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.l2w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tv_title);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tv_desc);
        this.s = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.qjb);
        if (C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, viewLIZJ, this, PlayerViewControl.KEY.LandscapeRoomTitle, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.TOP, true, false, false);
        }
        return viewLIZJ;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C06EV) {
            boolean z = ((C06EV) event).LIZ;
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            int i = 0;
            if (interfaceC1613830rzOLIZJ == null || !interfaceC1613830rzOLIZJ.isInVrLandscape(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter()) ? !z : z) {
                i = 4;
            }
            ViewGroup viewGroup = this.o;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUserInfoLayout");
                viewGroup = null;
            }
            viewGroup.setVisibility(i);
        }
    }
}
