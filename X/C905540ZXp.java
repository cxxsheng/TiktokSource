package X;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905540ZXp {
    public final WeakReference<LivePlayerClient> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final Map<Function0<Pair<Integer, String>>, Boolean> LJ;
    public boolean LJFF;

    public final void LIZIZ() {
        LivePlayerClient livePlayerClient;
        C905480ZXj playerContext;
        ITTLivePlayer iTTLivePlayer;
        if (this.LJFF && (livePlayerClient = this.LIZ.get()) != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
            iTTLivePlayer.stopMuteIssueMonitoring();
            this.LJFF = false;
        }
    }

    public final void LIZJ() {
        String strLIZ;
        Map<String, Integer> mapLIZIZ;
        LivePlayerClient livePlayerClient;
        C905480ZXj playerContext;
        ITTLivePlayer iTTLivePlayer;
        C903530ZPw c903530ZPwContext;
        C0ZP4 c0zp4;
        if (!this.LJFF) {
            LivePlayerClient livePlayerClient2 = this.LIZ.get();
            if (livePlayerClient2 == null || (c903530ZPwContext = livePlayerClient2.context()) == null || (c0zp4 = c903530ZPwContext.LIZJ) == null || (strLIZ = c0zp4.LIZ()) == null) {
                strLIZ = "";
            }
            if (strLIZ.length() > 0 && (mapLIZIZ = ((C0ZYL) LivePlayerService.INSTANCE.getConfig(C0ZYL.class)).LIZIZ()) != null && mapLIZIZ.containsKey(strLIZ) && (livePlayerClient = this.LIZ.get()) != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                iTTLivePlayer.startMuteIssueMonitoring(this.LIZIZ);
                this.LJFF = true;
            }
        }
    }

    public C905540ZXp(WeakReference<LivePlayerClient> client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = 3;
        this.LJ = new LinkedHashMap();
    }

    public final void LIZ(int i) {
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        HashMap map = new HashMap();
        map.put("recover", String.valueOf(i));
        LivePlayerClient livePlayerClient = this.LIZ.get();
        if (livePlayerClient != null && (livePlayerLogger$live_player_impl_release = livePlayerClient.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
            livePlayerExceptionLogger.LIZLLL("mute_audio", "player_is_mute", map);
        }
    }
}
