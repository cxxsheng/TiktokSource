package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454590nqY {
    public static int LIZ;
    public static final Map<Integer, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(1, "pk"), TuplesKt.to(2, "anchorLink"), TuplesKt.to(7, "anchorLink"), TuplesKt.to(4, "audienceLink"), TuplesKt.to(5, "audioChatRoom"), TuplesKt.to(8, "videoTalkRoom"), TuplesKt.to(12, "videoTalkRoom"), TuplesKt.to(9, "audioKtv"));
    public static final Map<LiveMode, String> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(LiveMode.VIDEO, UGCMonitor.TYPE_VIDEO), TuplesKt.to(LiveMode.AUDIO, "audio"), TuplesKt.to(LiveMode.THIRD_PARTY, "thirdParty"), TuplesKt.to(LiveMode.SCREEN_RECORD, "game"), TuplesKt.to(LiveMode.OFFICIAL_ACTIVITY, "official"), TuplesKt.to(LiveMode.MEDIA, "media"));

    public static C1454630nqc LIZ() {
        int i;
        LiveMode liveModeLIZIZ = LIZIZ();
        if (liveModeLIZIZ == null) {
            i = -1;
        } else {
            i = C04R4.LIZ[liveModeLIZIZ.ordinal()];
        }
        if (i == 1) {
            return new C1454630nqc(true, true);
        }
        return new C1454630nqc(true, true);
    }

    public static LiveMode LIZIZ() {
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) == null) {
            return null;
        }
        return interfaceC1702306eoYl1.getValue();
    }

    public static boolean LJ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            return interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        return false;
    }

    public static boolean LJFF() {
        InterfaceC1450060njF interfaceC1450060njFBroadcastFloatWindowManager;
        InterfaceC1162204Zt<Room> room;
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && (interfaceC1450060njFBroadcastFloatWindowManager = iBroadcastService.broadcastFloatWindowManager()) != null) {
            Room value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                value = room.getValue();
            }
            return interfaceC1450060njFBroadcastFloatWindowManager.LIZIZ(value);
        }
        return false;
    }

    public static String LIZLLL(String str) {
        return LIZIZ.get(Integer.valueOf(LIZJ(str)));
    }

    public static int LIZJ(String str) {
        int currentScene;
        int i;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            currentScene = iInteractService.getCurrentScene();
            if (currentScene > 0) {
                return currentScene;
            }
        } else {
            currentScene = 0;
        }
        if ((Intrinsics.areEqual(str, "rule_tag_live_end_broadcast") || Intrinsics.areEqual(str, "rule_tag_live_activity_destroy")) && (i = LIZ) > 0) {
            return i;
        }
        return currentScene;
    }
}
