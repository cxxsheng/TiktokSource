package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkPrecisionMatchInviteFragment;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1712, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1712 {
    public static InteractPkPrecisionMatchInviteFragment LIZ(InterfaceC210136174x interfaceC210136174x, DataCenter dataCenter, int i, PkPrecisionMatchDataContext pkPrecisionMatchDataContext) {
        ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage;
        IBattlePrecisionMatch precisionMatch;
        IRoom room;
        String strLIZ;
        IBaseUser owner;
        long j;
        IBattlePrecisionMatch iBattlePrecisionMatchIY0;
        ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage2;
        IBattlePrecisionMatch precisionMatch2;
        ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage3;
        IBattlePrecisionMatch precisionMatch3;
        ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage4;
        IBattlePrecisionMatch precisionMatch4;
        IBattlePrecisionMatch precisionMatch5;
        String matchReason;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment = new InteractPkPrecisionMatchInviteFragment();
        interactPkPrecisionMatchInviteFragment.e = new C173Z(interactPkPrecisionMatchInviteFragment);
        interactPkPrecisionMatchInviteFragment.g = new C173Z(interactPkPrecisionMatchInviteFragment);
        interactPkPrecisionMatchInviteFragment.c = interfaceC210136174x;
        interactPkPrecisionMatchInviteFragment.s = pkPrecisionMatchDataContext;
        String str = "";
        if (i != 1) {
            if (i == 2) {
                if (pkPrecisionMatchDataContext != null) {
                    ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage5 = pkPrecisionMatchDataContext.f6129m;
                    if (iLinkMicBattlePrecisionMatchMessage5 != null && (precisionMatch5 = iLinkMicBattlePrecisionMatchMessage5.getPrecisionMatch()) != null && (matchReason = precisionMatch5.getMatchReason()) != null) {
                        str = matchReason;
                    }
                } else {
                    str = null;
                }
                interactPkPrecisionMatchInviteFragment.j = str;
                PkPrecisionMatchDataContext pkPrecisionMatchDataContext2 = interactPkPrecisionMatchInviteFragment.s;
                if (pkPrecisionMatchDataContext2 != null && (iLinkMicBattlePrecisionMatchMessage4 = pkPrecisionMatchDataContext2.f6129m) != null && (precisionMatch4 = iLinkMicBattlePrecisionMatchMessage4.getPrecisionMatch()) != null) {
                    precisionMatch4.getActivityName();
                }
                PkPrecisionMatchDataContext pkPrecisionMatchDataContext3 = interactPkPrecisionMatchInviteFragment.s;
                if (pkPrecisionMatchDataContext3 != null && (iLinkMicBattlePrecisionMatchMessage3 = pkPrecisionMatchDataContext3.f6129m) != null && (precisionMatch3 = iLinkMicBattlePrecisionMatchMessage3.getPrecisionMatch()) != null) {
                    precisionMatch3.getRecommendReason();
                }
                if (interactPkPrecisionMatchInviteFragment.s != null) {
                    ArrayList arrayList = new ArrayList();
                    interactPkPrecisionMatchInviteFragment.h.clear();
                    interactPkPrecisionMatchInviteFragment.h.addAll(arrayList);
                }
                PkPrecisionMatchDataContext pkPrecisionMatchDataContext4 = interactPkPrecisionMatchInviteFragment.s;
                long precisionMatchId = 0;
                if (pkPrecisionMatchDataContext4 != null) {
                    j = pkPrecisionMatchDataContext4.r;
                } else {
                    j = 0;
                }
                interactPkPrecisionMatchInviteFragment.k = j;
                if (pkPrecisionMatchDataContext4 != null && (iLinkMicBattlePrecisionMatchMessage2 = pkPrecisionMatchDataContext4.f6129m) != null && (precisionMatch2 = iLinkMicBattlePrecisionMatchMessage2.getPrecisionMatch()) != null) {
                    precisionMatchId = precisionMatch2.getPrecisionMatchId();
                }
                interactPkPrecisionMatchInviteFragment.l = precisionMatchId;
                InterfaceC20915016m9 interfaceC20915016m9LJJJIL = C20901916k2.LJJJIL();
                if (interfaceC20915016m9LJJJIL != null && (iBattlePrecisionMatchIY0 = interfaceC20915016m9LJJJIL.IY0()) != null) {
                    interactPkPrecisionMatchInviteFragment.n = iBattlePrecisionMatchIY0;
                }
            }
        } else if (pkPrecisionMatchDataContext != null && (iLinkMicBattlePrecisionMatchMessage = pkPrecisionMatchDataContext.f6129m) != null && (precisionMatch = iLinkMicBattlePrecisionMatchMessage.getPrecisionMatch()) != null) {
            interactPkPrecisionMatchInviteFragment.h.clear();
            interactPkPrecisionMatchInviteFragment.h.addAll(precisionMatch.getMatcherList());
            if (interactPkPrecisionMatchInviteFragment.s != null) {
                List<IBattlePrecisionMatcher> list = precisionMatch.getMatcherList();
                Intrinsics.checkNotNullParameter(list, "list");
            }
            interactPkPrecisionMatchInviteFragment.j = precisionMatch.getMatchReason();
            precisionMatch.getActivityName();
            precisionMatch.getRecommendReason();
            interactPkPrecisionMatchInviteFragment.k = precisionMatch.getWaitSeconds();
            PkPrecisionMatchDataContext pkPrecisionMatchDataContext5 = interactPkPrecisionMatchInviteFragment.s;
            if (pkPrecisionMatchDataContext5 != null) {
                pkPrecisionMatchDataContext5.r = precisionMatch.getWaitSeconds();
            }
            interactPkPrecisionMatchInviteFragment.l = precisionMatch.getPrecisionMatchId();
            interactPkPrecisionMatchInviteFragment.n = precisionMatch;
            String activityId = precisionMatch.getActivityId();
            if (activityId != null) {
                str = activityId;
            }
            interactPkPrecisionMatchInviteFragment.u = str;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        interactPkPrecisionMatchInviteFragment.f6102m = room;
        if (room != null) {
            Iterator<IBattlePrecisionMatcher> it = interactPkPrecisionMatchInviteFragment.h.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                IBattlePrecisionMatcher next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                IBattlePrecisionMatcher iBattlePrecisionMatcher = next;
                String userId = iBattlePrecisionMatcher.getUserId();
                IRoom iRoom = interactPkPrecisionMatchInviteFragment.f6102m;
                if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                if (Intrinsics.areEqual(userId, strLIZ)) {
                    interactPkPrecisionMatchInviteFragment.o = iBattlePrecisionMatcher;
                } else {
                    interactPkPrecisionMatchInviteFragment.p = iBattlePrecisionMatcher;
                    if (pkPrecisionMatchDataContext != null) {
                        pkPrecisionMatchDataContext.q = iBattlePrecisionMatcher;
                    }
                }
            }
        }
        return interactPkPrecisionMatchInviteFragment;
    }
}
