package X;

import android.content.Context;
import android.os.Message;
import com.bytedance.android.live.broadcast.api.model.MiniGame;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.live.broadcast.monitor.BroadcastCreateRoomApiMonitor;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447070neQ extends AbstractC1446310ndC {
    public MiniGameStartLiveViewModel LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public LiveMode LJ;
    public Context LJFF;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        String str;
        String strLIZ;
        String gameId;
        LiveMode value;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtCl1;
        HashMap<String, String> map;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<MiniGame> interfaceC1162204ZtDl1;
        MiniGame value2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C945150aas c945150aas;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.LIZ;
        if (miniGameStartLiveViewModel == null || (interfaceC1162304Zu2 = (InterfaceC1162304Zu) miniGameStartLiveViewModel.f5602m.LIZ(miniGameStartLiveViewModel, MiniGameStartLiveViewModel.v[3])) == null || (str = (String) interfaceC1162304Zu2.getValue()) == null) {
            str = "";
        }
        this.LIZIZ = str;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
        if (miniGameStartLiveViewModel2 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) miniGameStartLiveViewModel2.n.LIZ(miniGameStartLiveViewModel2, MiniGameStartLiveViewModel.v[4])) == null || (c945150aas = (C945150aas) interfaceC1162304Zu.getValue()) == null || (strLIZ = c945150aas.LIZ()) == null) {
            strLIZ = "";
        }
        this.LIZJ = strLIZ;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel3 = this.LIZ;
        if (miniGameStartLiveViewModel3 == null || (interfaceC1162204ZtDl1 = miniGameStartLiveViewModel3.dl1()) == null || (value2 = interfaceC1162204ZtDl1.getValue()) == null || (gameId = value2.getGameId()) == null) {
            gameId = "";
        }
        this.LIZLLL = gameId;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel4 = this.LIZ;
        if (miniGameStartLiveViewModel4 == null || (interfaceC1162204ZtHl1 = miniGameStartLiveViewModel4.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = LiveMode.SCREEN_RECORD;
        }
        this.LJ = value;
        this.LJFF = chain.LIZJ.LIZ;
        BroadcastCreateRoomApiMonitor.LIZ = System.currentTimeMillis();
        MiniGameStartLiveViewModel miniGameStartLiveViewModel5 = this.LIZ;
        if (miniGameStartLiveViewModel5 != null) {
            if (this.LJ != LiveMode.SCREEN_RECORD) {
                map = new GenerateApiMap().getMap();
                Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            } else {
                GenerateApiMap generateApiMap = new GenerateApiMap();
                generateApiMap.putIfNotNull(MiPushMessage.KEY_TITLE, this.LIZIZ);
                generateApiMap.putIfNotNull("game_id", this.LIZLLL);
                generateApiMap.putIfNotNull("live_room_mode", "4");
                generateApiMap.putIfNotNull("cover_uri", this.LIZJ);
                generateApiMap.putIfNotNull("live_agreement", "0");
                generateApiMap.putIfNotNull("payload", "");
                generateApiMap.putIfNotNull("live_platform_source", "timor_game");
                map = generateApiMap.getMap();
                MiniGameStartLiveViewModel miniGameStartLiveViewModel6 = this.LIZ;
                if (miniGameStartLiveViewModel6 != null && (interfaceC1162204ZtFl1 = miniGameStartLiveViewModel6.fl1()) != null && interfaceC1162204ZtFl1.getValue().booleanValue()) {
                    Intrinsics.checkNotNull(map);
                    map.put("live_agreement", ProfileManager.VERSION);
                }
                map.putAll(chain.LIZJ.LIZIZ);
                chain.LIZJ.LIZIZ.clear();
                Intrinsics.checkNotNull(map);
            }
            miniGameStartLiveViewModel5.al1(map);
        }
        MobLogger.with(this.LJFF).send("start_live", "start");
        MiniGameStartLiveViewModel miniGameStartLiveViewModel7 = this.LIZ;
        if (miniGameStartLiveViewModel7 != null && (interfaceC1162204ZtCl1 = miniGameStartLiveViewModel7.cl1()) != null) {
            MiniGameStartLiveViewModel.u.getClass();
            interfaceC1162204ZtCl1.setValue(C1447160neZ.LIZ(0, null));
        }
    }
}
