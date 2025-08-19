package X;

import Y.AObserverS391S0200000_22;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.xlive.XLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.xlive.XLivePlayerViewConfig;
import com.bytedance.ies.xelement.live.ILynxLiveLight;
import com.bytedance.ies.xelement.live.ILynxLiveLightExitRoomListener;
import com.bytedance.ies.xelement.live.ILynxLiveLightPlayer;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.lynx.tasm.behavior.LynxContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943820aYj implements ILynxLiveLightPlayer {
    public final C943830aYk LIZ = new C943830aYk();
    public LynxLiveLight LIZIZ;
    public boolean LIZJ;
    public InterfaceC943840aYl LIZLLL;
    public LynxContext LJ;
    public ILynxLiveLight LJFF;
    public AObserverS391S0200000_22 LJI;

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final C943830aYk config() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final Object getPlayable() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LJII() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.LJII();
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void onAttach() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.onAttach();
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void onDetach() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.onDetach();
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void pause() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.pause();
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void play() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.play();
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void stop() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.stop();
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final View LIZ() {
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            return interfaceC943840aYl.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final boolean LJIIIIZZ() {
        ILynxLiveLight iLynxLiveLight;
        if (this.LIZJ || ((iLynxLiveLight = this.LJFF) != null && iLynxLiveLight.isShared(this.LIZLLL))) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void destroy() {
        InterfaceC943840aYl interfaceC943840aYl;
        ILynxLiveLight iLynxLiveLight;
        InterfaceC943840aYl interfaceC943840aYl2 = this.LIZLLL;
        if (interfaceC943840aYl2 != null) {
            interfaceC943840aYl2.destroy();
        }
        AObserverS391S0200000_22 aObserverS391S0200000_22 = this.LJI;
        if (aObserverS391S0200000_22 != null && (interfaceC943840aYl = this.LIZLLL) != null && (iLynxLiveLight = this.LJFF) != null) {
            iLynxLiveLight.removeSceneObserve(interfaceC943840aYl, aObserverS391S0200000_22);
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final View LJI() {
        LivePlayerView livePlayerViewLJI;
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            livePlayerViewLJI = interfaceC943840aYl.LJI();
        } else {
            livePlayerViewLJI = null;
        }
        InterfaceC943840aYl interfaceC943840aYl2 = this.LIZLLL;
        if (interfaceC943840aYl2 != null) {
            if (this.LIZ.LJI) {
                if (this.LJI == null) {
                    AObserverS391S0200000_22 aObserverS391S0200000_22 = new AObserverS391S0200000_22(interfaceC943840aYl2, this, 0);
                    this.LJI = aObserverS391S0200000_22;
                    ILynxLiveLight iLynxLiveLight = this.LJFF;
                    if (iLynxLiveLight != null) {
                        Intrinsics.checkNotNull(aObserverS391S0200000_22);
                        iLynxLiveLight.addSceneObserve(interfaceC943840aYl2, aObserverS391S0200000_22);
                    }
                }
            } else {
                AObserverS391S0200000_22 aObserverS391S0200000_222 = this.LJI;
                if (aObserverS391S0200000_222 != null) {
                    ILynxLiveLight iLynxLiveLight2 = this.LJFF;
                    if (iLynxLiveLight2 != null) {
                        iLynxLiveLight2.removeSceneObserve(interfaceC943840aYl2, aObserverS391S0200000_222);
                    }
                    this.LJI = null;
                    return livePlayerViewLJI;
                }
            }
        }
        return livePlayerViewLJI;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LJIIJJI() {
        IRenderView renderView;
        if (LJIIIIZZ()) {
            this.LIZJ = false;
            InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
            if (interfaceC943840aYl != null) {
                ILynxLiveLight iLynxLiveLight = this.LJFF;
                if (iLynxLiveLight != null) {
                    iLynxLiveLight.resumePlay(interfaceC943840aYl);
                }
                ILivePlayerClient iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL();
                if (iLivePlayerClientLIZLLL != null && (renderView = iLivePlayerClientLIZLLL.getRenderView()) != null) {
                    renderView.setVisibility(0);
                }
            }
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LJIIJ(LynxLiveLight ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.LIZIZ = ui;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LIZIZ(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.LIZIZ(itemKey);
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LJ(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.LJ(itemKey);
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LJFF(String itemKey) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.LJFF(itemKey);
        }
    }

    public final void LIZLLL(InterfaceC943840aYl interfaceC943840aYl) {
        XLivePlayerViewConfig xLivePlayerViewConfigConfig = interfaceC943840aYl.config();
        String str = this.LIZ.LIZLLL;
        xLivePlayerViewConfigConfig.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        xLivePlayerViewConfigConfig.LIZ = str;
        String str2 = this.LIZ.LJFF;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        xLivePlayerViewConfigConfig.LIZJ = str2;
        String str3 = this.LIZ.LJ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        xLivePlayerViewConfigConfig.LIZIZ = str3;
        String str4 = this.LIZ.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        xLivePlayerViewConfigConfig.LJFF = str4;
        String str5 = this.LIZ.LJIIJJI;
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        xLivePlayerViewConfigConfig.LJIIIZ = str5;
        C943830aYk c943830aYk = this.LIZ;
        xLivePlayerViewConfigConfig.LIZLLL = c943830aYk.LJI;
        boolean z = c943830aYk.LJIIJ;
        xLivePlayerViewConfigConfig.LJIIIIZZ = z;
        xLivePlayerViewConfigConfig.LJII = c943830aYk.LJIIIZ;
        if (z) {
            ILivePlayerClient iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL();
            if (iLivePlayerClientLIZLLL != null) {
                iLivePlayerClientLIZLLL.mute();
            }
        } else {
            ILivePlayerClient iLivePlayerClientLIZLLL2 = interfaceC943840aYl.LIZLLL();
            if (iLivePlayerClientLIZLLL2 != null) {
                iLivePlayerClientLIZLLL2.unmute();
            }
        }
        C943830aYk c943830aYk2 = this.LIZ;
        if (c943830aYk2 instanceof C943830aYk) {
            c943830aYk2.LIZIZ = interfaceC943840aYl.config();
            this.LIZ.LIZJ = interfaceC943840aYl;
        }
        ILivePlayerClient iLivePlayerClientLIZLLL3 = interfaceC943840aYl.LIZLLL();
        if (iLivePlayerClientLIZLLL3 != null) {
            iLivePlayerClientLIZLLL3.switchResolution(this.LIZ.LJIIJJI);
        }
        LynxLiveLight lynxLiveLight = this.LIZIZ;
        if (lynxLiveLight != null) {
            lynxLiveLight.LIZJ(this);
        }
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final boolean LJIIIZ(HashMap params) {
        String string;
        boolean z;
        boolean z2;
        boolean z3;
        XLivePlayerViewConfig xLivePlayerViewConfigConfig;
        InterfaceC943840aYl interfaceC943840aYl;
        XLivePlayerViewConfig xLivePlayerViewConfigConfig2;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("room_id");
        XLivePlayerView xLivePlayerViewLIZ = null;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        Object obj2 = params.get("exit_room_shareable");
        if (obj2 != null && obj2.equals(Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(this.LIZ.LJFF) && z && (interfaceC943840aYl = this.LIZLLL) != null && (xLivePlayerViewConfigConfig2 = interfaceC943840aYl.config()) != null && xLivePlayerViewConfigConfig2.LIZLLL) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZJ = z2;
        if (z2) {
            params.put("exit_biz_tag", this.LIZ.LJFF);
        }
        ILynxLiveLight iLynxLiveLight = this.LJFF;
        if (iLynxLiveLight != null) {
            iLynxLiveLight.xLiveEnterRoom(params, this.LIZLLL, new ILynxLiveLightExitRoomListener() { // from class: X.0aYo
                @Override // com.bytedance.ies.xelement.live.ILynxLiveLightExitRoomListener
                public final void LIZ(String roomId, String bizTag) {
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                    this.LIZ.LJIIJJI();
                    InterfaceC943840aYl interfaceC943840aYl2 = this.LIZ.LIZLLL;
                    if (interfaceC943840aYl2 != null) {
                        this.LIZ.LIZLLL(interfaceC943840aYl2);
                    }
                }
            });
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC943840aYl interfaceC943840aYl2 = this.LIZLLL;
        if (interfaceC943840aYl2 != null && (xLivePlayerViewConfigConfig = interfaceC943840aYl2.config()) != null && xLivePlayerViewConfigConfig.LIZLLL && !this.LIZJ) {
            InterfaceC943840aYl interfaceC943840aYl3 = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC943840aYl3);
            AObserverS391S0200000_22 aObserverS391S0200000_22 = this.LJI;
            if (aObserverS391S0200000_22 != null) {
                ILynxLiveLight iLynxLiveLight2 = this.LJFF;
                if (iLynxLiveLight2 != null) {
                    iLynxLiveLight2.removeSceneObserve(interfaceC943840aYl3, aObserverS391S0200000_22);
                }
                this.LJI = null;
            }
            if (this.LJ != null) {
                InterfaceC907450Zc4 interfaceC907450Zc4Xlive = LivePlayer.playerService().xlive();
                LynxContext lynxContext = this.LJ;
                Intrinsics.checkNotNull(lynxContext);
                xLivePlayerViewLIZ = interfaceC907450Zc4Xlive.LIZ(lynxContext);
            }
            this.LIZLLL = xLivePlayerViewLIZ;
            InterfaceC943840aYl interfaceC943840aYl4 = this.LIZLLL;
            if (interfaceC943840aYl4 != null) {
                LIZLLL(interfaceC943840aYl4);
            }
        }
        return z3;
    }

    @Override // com.bytedance.ies.xelement.live.ILynxLiveLightPlayer
    public final void LIZJ(String type, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC943840aYl interfaceC943840aYl = this.LIZLLL;
        if (interfaceC943840aYl != null) {
            interfaceC943840aYl.LIZJ(type, params);
        }
    }
}
