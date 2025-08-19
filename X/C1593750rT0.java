package X;

import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593750rT0 implements InterfaceC1593370rSO {
    public static final C1593750rT0 LIZIZ = new C1593750rT0();
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;

    @Override // X.InterfaceC1593410rSS
    public final String LIZLLL() {
        return "CommonAnchorWidthAdjust";
    }

    static {
        int iLIZJ;
        Integer numValueOf = Integer.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c97));
        if (numValueOf.intValue() > 0) {
            iLIZJ = numValueOf.intValue();
        } else {
            iLIZJ = C1621630sBy.LIZJ(12.0f);
        }
        LIZJ = iLIZJ;
        LIZLLL = C1621630sBy.LIZJ(8.0f);
        LJ = C668970Q5s.LJJIZ();
    }

    @Override // X.InterfaceC1593370rSO
    public final C1593350rSM LIZIZ(InterfaceC1593430rSU uiContext, Room room, LiveRoomEnvStateHolder roomStatus) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (!uiContext.isPortraitView()) {
            return new C1593350rSM(0, 0, 7);
        }
        if (!roomStatus.LJIJJLI() && !roomStatus.f && !roomStatus.LJJJLZIJ() && !roomStatus.LJIIL() && !roomStatus.LJJJZ() && !roomStatus.LJIJ() && !roomStatus.LJIIJ() && !roomStatus.LJJIII()) {
            if (roomStatus.LJIL()) {
                iLIZJ = C1621630sBy.LIZJ(132.0f);
            } else if (PublicScreenStyleHelper.LIZLLL().LJ()) {
                iLIZJ = LIZJ;
            } else {
                iLIZJ = C1621630sBy.LIZJ(60.0f);
            }
        } else {
            int iLJJLIIIJILLIZJL = roomStatus.LJJLIIIJILLIZJL();
            if (VideoRoomPreApplyLinkUtils.INSTANCE.getAudienceTalkRoomCommentAreaMatchScreen()) {
                iLIZJ = C1621630sBy.LIZJ(28.0f);
            } else if (roomStatus.LJJJJLI() && roomStatus.LJJJLZIJ()) {
                iLIZJ = C1621630sBy.LIZJ(28.0f);
            } else if (iLJJLIIIJILLIZJL > 0) {
                iLIZJ = C1621630sBy.LIZJ(iLJJLIIIJILLIZJL * 1.0f);
            } else if (roomStatus.LJJIIZ()) {
                iLIZJ = C1621630sBy.LIZJ(28.0f);
            } else {
                iLIZJ = C1621630sBy.LIZJ(128.0f);
            }
        }
        if (LJ && roomStatus.LJJJJ()) {
            iLIZJ = Math.max(iLIZJ, roomStatus.LJJLI() + LIZJ + LIZLLL);
        }
        if (roomStatus.l) {
            C1587380rIj.LIZ.LIZJ("adjust width by bottomRightCardShown");
            iLIZJ = Math.max(iLIZJ, roomStatus.f6613m + LIZJ + LIZLLL);
        }
        Integer numLIZ = C1802206uv.LIZ();
        if (numLIZ != null) {
            return new C1593350rSM(-1, Math.max(numLIZ.intValue(), iLIZJ), 2);
        }
        if (roomStatus.p && roomStatus.LJJIL()) {
            iLIZJ = Math.max(iLIZJ, roomStatus.f6614t);
        }
        if (roomStatus.LJJJJLL()) {
            iLIZJ = Math.max(iLIZJ, LIZJ + roomStatus.LJIIIZ() + LIZLLL);
        }
        if (roomStatus.LJJIJ()) {
            iLIZJ = Math.max(iLIZJ, LIZJ + roomStatus.LJI() + LIZLLL);
        }
        if (iLIZJ <= 0) {
            iLIZJ = -10086;
        }
        return C1593450rSW.LIZ(iLIZJ);
    }
}
