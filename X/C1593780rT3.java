package X;

import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593780rT3 implements InterfaceC1593370rSO {
    public static final C1593780rT3 LIZIZ = new C1593780rT3();
    public static final int LIZJ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d33);

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "AudioLiveWidthPublicScreenAdjust";
    }

    @Override // X.InterfaceC1593370rSO
    public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (!roomStatus.LJJL() && !uiContext.isAudioRoomOverLap()) {
            if (!roomStatus.LJJJJLI()) {
                return new C1593350rSM(LIZJ, 0, 6);
            }
            return new C1593350rSM(0, 0, 7);
        }
        return new C1593350rSM(LIZJ, 0, 6);
    }
}
