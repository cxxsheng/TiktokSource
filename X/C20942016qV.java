package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942016qV implements InterfaceC20946516rE<ILinkerMessage>, InterfaceC20946416rD, InterfaceC20873516fS {
    public final /* synthetic */ InterfaceC20946416rD a;
    public final InterfaceC20901816k1 b;

    @Override // X.InterfaceC20946416rD
    public final C20943716qm BI() {
        return this.a.BI();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return this.a.DN0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        return this.a.Ej();
    }

    @Override // X.InterfaceC20944316qs
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.a.Fg(i, function0, z, reqSrc, z2);
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.a.Fo0(c20906116ki);
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.a.Hk1();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.a.LJJLJLI();
    }

    @Override // X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.a.LJLLLL();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return this.a.LLJJIJIL();
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.a.Lp0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.a.PY();
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        return this.a.T00();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.a.TA0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.a.Xv();
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.a.YU0(interfaceC20948216rV);
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.a.aR();
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        return this.a.dx();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return this.a.getLinkInternalDataSet();
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        return this.a.getMRoom();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        return this.a.h71();
    }

    @Override // X.InterfaceC20946416rD
    public final C20944016qp hh0() {
        return this.a.hh0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.a.j81();
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.a.kp0();
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.a.nu0(c20941616qR);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        return this.a.r50();
    }

    @Override // X.InterfaceC20944316qs
    public final void reset(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.a.reset(src);
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.a.sn();
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.a.mo23zf();
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    public C20942016qV(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = strategyContext;
        this.b = linkInstanceService;
    }

    @Override // X.InterfaceC20946516rE
    public final void LIZ(Object obj, AObjectS521S0100000_43 reject, AObjectS332S0100000_43 resolve) {
        String str;
        String str2;
        int inviteType;
        String strLIZ;
        boolean supportMultiInvite;
        boolean z;
        boolean inviterWithAudience;
        ILinkerInviteContent invite;
        ILinkMicInfo fromLinkMicInfo;
        String string;
        InterfaceC20964616u9 interfaceC20964616u9LJJJJL;
        ILinkerInviteContent invite2;
        InterfaceC1162704Zy<InterfaceC20934016pD> interfaceC1162704ZyZk1;
        InterfaceC20934016pD value;
        ILinkMicInfo fromLinkMicInfo2;
        String interactIdStr;
        ILinkerInviteContent invite3;
        ILinkMicInfo fromLinkMicInfo3;
        IBaseUser owner;
        List<String> list;
        C20916416mN c20916416mN;
        boolean z2;
        String imprId;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        ILinkerMessage event = (ILinkerMessage) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        InterfaceC20919816mv interfaceC20919816mvLJIIIZ = C20900316jm.LJIIIZ(this);
        String str3 = "";
        if (interfaceC20919816mvLJIIIZ != null) {
            ILinkerInviteContent invite4 = event.getInvite();
            if (invite4 == null || (iClientAttachedInfoLIZIZ = C20939816q9.LIZIZ(invite4)) == null || (imprId = iClientAttachedInfoLIZIZ.getImprId()) == null) {
                imprId = "";
            }
            interfaceC20919816mvLJIIIZ.setRequestId(imprId);
        }
        C20943716qm c20943716qmBI = BI();
        c20943716qmBI.getClass();
        C20943216qh c20943216qhSn = c20943716qmBI.sn();
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(event);
        if (iBattleLinkerInviteMessageExtraLIZ != null) {
            c20943216qhSn.LIZJ = (int) iBattleLinkerInviteMessageExtraLIZ.getMatchType();
            c20943216qhSn.LIZLLL((int) iBattleLinkerInviteMessageExtraLIZ.getInviteType());
            c20943216qhSn.LJIIJ = iBattleLinkerInviteMessageExtraLIZ.getInviteRoom();
            c20943216qhSn.LJJIFFI = (int) iBattleLinkerInviteMessageExtraLIZ.getDuration();
            String theme = iBattleLinkerInviteMessageExtraLIZ.getTheme();
            Intrinsics.checkNotNullParameter(theme, "<set-?>");
            c20943216qhSn.LJJII = theme;
            c20943216qhSn.LJIILL = iBattleLinkerInviteMessageExtraLIZ.getInviteRoom();
            IRoom inviteRoom = iBattleLinkerInviteMessageExtraLIZ.getInviteRoom();
            if (inviteRoom != null) {
                owner = inviteRoom.getOwner();
            } else {
                owner = null;
            }
            c20943216qhSn.LJIILJJIL = owner;
            List<String> cannotPkAnchorUidList = iBattleLinkerInviteMessageExtraLIZ.getCannotPkAnchorUidList();
            if (cannotPkAnchorUidList != null) {
                list = CollectionsKt___CollectionsKt.toList(cannotPkAnchorUidList);
            } else {
                list = null;
            }
            c20943216qhSn.LJJIII = list;
            c20943216qhSn.LJJIIJ = iBattleLinkerInviteMessageExtraLIZ.getSwitchPlayMode();
            c20943216qhSn.LJJIIJZLJL = iBattleLinkerInviteMessageExtraLIZ.getVoteSetting();
            List<IBattleRivalTag> tagList = iBattleLinkerInviteMessageExtraLIZ.getTagList();
            if (tagList != null) {
                c20943216qhSn.LJJIJIIJI.clear();
                c20943216qhSn.LJJIJIIJI.addAll(CollectionsKt___CollectionsKt.toList(tagList));
            }
            IBattleConfigSetting battleConfigSetting = iBattleLinkerInviteMessageExtraLIZ.getBattleConfigSetting();
            if (battleConfigSetting != null) {
                c20943216qhSn.LJJIL = battleConfigSetting;
                IVoteSetting voteData = battleConfigSetting.getVoteData();
                if (voteData != null) {
                    c20916416mN = new C20916416mN(voteData.getDurationTime(), voteData, 4);
                } else {
                    c20916416mN = null;
                }
                c20943216qhSn.LJJIJIL = c20916416mN;
                if (battleConfigSetting.getModType() == PkBaseDataContext.PKModType.BreakThrough.getType()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c20943216qhSn.LJJIJL = z2;
            }
            if (c20943216qhSn.LIZJ == 1) {
                String activityName = iBattleLinkerInviteMessageExtraLIZ.getActivityName();
                if (activityName != null && activityName.length() != 0) {
                    c20943216qhSn.LJIJ = true;
                    String activityName2 = iBattleLinkerInviteMessageExtraLIZ.getActivityName();
                    if (activityName2 == null) {
                        activityName2 = "";
                    }
                    c20943216qhSn.LJIJI = activityName2;
                } else {
                    c20943216qhSn.LJIJ = false;
                    c20943216qhSn.LJIJI = "";
                }
            }
        }
        ILinkerInviteContent invite5 = event.getInvite();
        if (invite5 != null) {
            str = invite5.get_fromUid();
        } else {
            str = null;
        }
        c20943216qhSn.LJIILLIIL = str;
        c20943216qhSn.LJIJJ = false;
        c20943216qhSn.LIZIZ = event.getLinkerId();
        ILinkerInviteContent invite6 = event.getInvite();
        if (invite6 != null) {
            str2 = invite6.get_fromUid();
        } else {
            str2 = null;
        }
        c20943216qhSn.LIZLLL = str2;
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ2 = C20887516hi.LIZ(event);
        if (iBattleLinkerInviteMessageExtraLIZ2 != null) {
            inviteType = (int) iBattleLinkerInviteMessageExtraLIZ2.getInviteType();
        } else {
            inviteType = 0;
        }
        c20943216qhSn.LIZLLL(inviteType);
        IBaseUser owner2 = c20943716qmBI.getMRoom().getOwner();
        if (owner2 != null) {
            strLIZ = C1639270seQ.LIZ(owner2);
        } else {
            strLIZ = null;
        }
        c20943216qhSn.LJFF = strLIZ;
        ILinkerInviteContent invite7 = event.getInvite();
        if (invite7 != null) {
            supportMultiInvite = invite7.getSupportMultiInvite();
        } else {
            supportMultiInvite = false;
        }
        c20943216qhSn.LJIIJJI = supportMultiInvite;
        ILinkerInviteContent invite8 = event.getInvite();
        if (invite8 != null && invite8.getCurInviteNum() == 1) {
            z = true;
        } else {
            z = false;
        }
        c20943216qhSn.LJIIL = z;
        c20943216qhSn.LJIJJLI = c20943716qmBI.dx();
        ILinkerInviteContent invite9 = event.getInvite();
        if (invite9 != null) {
            inviterWithAudience = invite9.getInviterWithAudience();
        } else {
            inviterWithAudience = false;
        }
        c20943216qhSn.LJJ = inviterWithAudience;
        ILinkerInviteContent invite10 = event.getInvite();
        if (invite10 == null || (fromLinkMicInfo2 = invite10.getFromLinkMicInfo()) == null || (interactIdStr = fromLinkMicInfo2.getInteractIdStr()) == null || interactIdStr.length() == 0 ? !((invite = event.getInvite()) == null || (fromLinkMicInfo = invite.getFromLinkMicInfo()) == null || (string = Long.valueOf(fromLinkMicInfo.getInteractId()).toString()) == null) : !((invite3 = event.getInvite()) == null || (fromLinkMicInfo3 = invite3.getFromLinkMicInfo()) == null || (string = fromLinkMicInfo3.getInteractIdStr()) == null)) {
            str3 = string;
        }
        c20943216qhSn.LIZ = str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle receive invite set guestUserLinkerID: ");
        sb.append(c20943716qmBI.sn().LIZ);
        C21223317um.LIZJ(4, "rev_double_guest_linker_id", StringBuilderCache.release(sb), null);
        C20900316jm.LJJIIJZLJL(this).h = true;
        C20900316jm.LJJIIJZLJL(this).i = true;
        InterfaceC20946916rI interfaceC20946916rILJJJJZ = C20900316jm.LJJJJZ(this);
        if (interfaceC20946916rILJJJJZ != null) {
            interfaceC20946916rILJJJJZ.LJIIIIZZ(AutoMatchSource.ReceiveMultiInviteWhenMatching);
        }
        C0POI c0poiZ0 = getLinkInstanceService().z0();
        if (c0poiZ0 != null && (interfaceC1162704ZyZk1 = c0poiZ0.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            value.dismissDialog();
        }
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIIL(event.getInvite());
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null && (invite2 = event.getInvite()) != null && invite2.getInviteSource() != 2 && !C20982016wx.LIZIZ()) {
            unexpectedFrameMonitorT00.LJIJI(invite2.getPreRtcInfo());
        }
        InterfaceC20964616u9 interfaceC20964616u9LJJJJL2 = C20900316jm.LJJJJL(this);
        if (interfaceC20964616u9LJJJJL2 != null && C20964716uA.LIZ(interfaceC20964616u9LJJJJL2) && (interfaceC20964616u9LJJJJL = C20900316jm.LJJJJL(this)) != null) {
            interfaceC20964616u9LJJJJL.ld(0, "receiveInviteMsg");
        }
        C20864616e1.LIZ();
        resolve.invoke(event);
    }
}
