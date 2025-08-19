package X;

import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;

/* renamed from: X.0o0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1460760o0V implements IGameDataService {
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public boolean isAnchorPlayingGame() {
        InteractGameContext.o.getClass();
        return InteractGameContext.Companion.LIZLLL();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public boolean isGameFullPanelShowing() {
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null) {
            return interactGameContextLIZJ.j;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public boolean isRunningPlugin() {
        InteractGameContext.o.getClass();
        return InteractGameContext.Companion.LJIIIIZZ();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public InterfaceC1162204Zt<Boolean> getClearScreen() {
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null) {
            return c0qfpLIZ.Zk1();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public C0CHH getGameOpenInfo() {
        InterfaceC1162704Zy<C0CHH> interfaceC1162704ZyCl1;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyCl1 = interactGameContextLIZJ.cl1()) != null) {
            return interfaceC1162704ZyCl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public C1460750o0U getOpenPlatformAppInfo() {
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null) {
            return interfaceC1162704ZyBl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public InterfaceC1162204Zt<Boolean> getXplayRunning() {
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null) {
            return c0qfpLIZ.bl1();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public InterfaceC1162204Zt<Boolean> isPlayingGame() {
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null) {
            return interactGameContextLIZJ.gl1();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService
    public String isRunningPluginName() {
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        C1460750o0U value;
        String str;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ == null || (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) == null || (value = interfaceC1162704ZyBl1.getValue()) == null || (str = value.LIZIZ) == null) {
            return "";
        }
        return str;
    }
}
