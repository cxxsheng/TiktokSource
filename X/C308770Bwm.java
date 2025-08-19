package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308770Bwm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService != null && interfaceC308780BwnTeamFightService.M()) {
            return true;
        }
        return false;
    }

    public static Boolean LIZLLL() {
        C310440BzT value;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            return Boolean.valueOf(value.bl1().getValue().contains(7));
        }
        return null;
    }

    public static boolean LJ() {
        Boolean boolValueOf;
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService != null) {
            boolValueOf = Boolean.valueOf(interfaceC308780BwnTeamFightService.isTeamFightShowing());
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeamfightShowing isShowing=");
        sb.append(boolValueOf);
        ALogger.i("PlayModeStateUtil", StringBuilderCache.release(sb));
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public static int LIZJ() {
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        Integer numK;
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        int iIntValue2 = 0;
        if (interfaceC308780BwnTeamFightService != null && (numK = interfaceC308780BwnTeamFightService.K()) != null) {
            iIntValue = numK.intValue();
        } else {
            iIntValue = 0;
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtZk1 = teamFightContextLIZJ.Zk1()) != null) {
            iIntValue2 = interfaceC1162204ZtZk1.getValue().intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getApplyTeamId applyTeamId=");
        sb.append(iIntValue);
        sb.append(", contextApplyTeamId=");
        sb.append(iIntValue2);
        ALogger.i("PlayModeStateUtil", StringBuilderCache.release(sb));
        return iIntValue;
    }

    public static void LIZIZ(IRoom iRoom) {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        C310440BzT value;
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(7L)) {
            InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
            if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
                value.Zk1(7);
            }
            if (C307660Buz.LIZLLL()) {
                if (iRoom != null) {
                    ILinkInitResult linkInitResult = iRoom.getLinkInitResult();
                    if (linkInitResult != null) {
                        linkInitResult.setTeamFightShowing(true);
                    }
                    ILinkInitResult linkInitResult2 = iRoom.getLinkInitResult();
                    if (linkInitResult2 != null) {
                        linkInitResult2.setFlexibleTeamFight(C308510BwM.LJI(null));
                        return;
                    }
                    return;
                }
                return;
            }
            if (iRoom == null) {
                return;
            }
            ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
            if (linkerDetail2 != null) {
                linkerDetail2.setTeamFightShowing(true);
            }
            ILinkerDetail linkerDetail3 = iRoom.getLinkerDetail();
            if (linkerDetail3 == null) {
                return;
            }
            linkerDetail3.setFlexibleTeamFight(C308510BwM.LJI(null));
            return;
        }
        if (C307660Buz.LIZLLL()) {
            if (iRoom == null) {
                return;
            }
            ILinkInitResult linkInitResult3 = iRoom.getLinkInitResult();
            if (linkInitResult3 != null) {
                linkInitResult3.setTeamFightShowing(false);
            }
            ILinkInitResult linkInitResult4 = iRoom.getLinkInitResult();
            if (linkInitResult4 == null) {
                return;
            }
            linkInitResult4.setFlexibleTeamFight(false);
            return;
        }
        if (iRoom == null) {
            return;
        }
        ILinkerDetail linkerDetail4 = iRoom.getLinkerDetail();
        if (linkerDetail4 != null) {
            linkerDetail4.setTeamFightShowing(false);
        }
        ILinkerDetail linkerDetail5 = iRoom.getLinkerDetail();
        if (linkerDetail5 == null) {
            return;
        }
        linkerDetail5.setFlexibleTeamFight(false);
    }

    public static void LJFF(InterfaceC307540Bun interfaceC307540Bun, Context context, C313120C9b params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (interfaceC307540Bun != null) {
            interfaceC307540Bun.LJLLL(C308390BwA.LIZIZ, params);
        }
    }

    public static void LJI(Context context, InterfaceC307540Bun interfaceC307540Bun, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (interfaceC307540Bun != null) {
            interfaceC307540Bun.LJLLL(C308400BwB.LIZIZ, null);
        }
    }
}
