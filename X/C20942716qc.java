package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942716qc implements InterfaceC20946516rE<ILinkerMessage>, InterfaceC20946416rD, InterfaceC20873516fS {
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

    public C20942716qc(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = strategyContext;
        this.b = linkInstanceService;
    }

    @Override // X.InterfaceC20946516rE
    public final void LIZ(Object obj, AObjectS521S0100000_43 reject, AObjectS332S0100000_43 resolve) {
        int matchType;
        int inviteSource;
        int inviteType;
        int iOrdinal;
        String str;
        String str2;
        String battleAttachedInfoStr;
        ILinkerMessage event = (ILinkerMessage) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (!C20933016p3.LIZ(event)) {
            resolve.invoke(event);
            return;
        }
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(event);
        if (iBattleLinkerInviteMessageExtraLIZ != null) {
            matchType = (int) iBattleLinkerInviteMessageExtraLIZ.getMatchType();
        } else {
            matchType = 0;
        }
        ILinkerInviteContent invite = event.getInvite();
        if (invite != null) {
            inviteSource = invite.getInviteSource();
        } else {
            inviteSource = 0;
        }
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ2 = C20887516hi.LIZ(event);
        if (iBattleLinkerInviteMessageExtraLIZ2 != null) {
            inviteType = (int) iBattleLinkerInviteMessageExtraLIZ2.getInviteType();
        } else {
            inviteType = 0;
        }
        ILinkerInviteContent invite2 = event.getInvite();
        if (invite2 != null) {
            iOrdinal = invite2.getBizType();
        } else {
            iOrdinal = BizType.None.ordinal();
        }
        sn().LIZJ = matchType;
        sn().LIZLLL(inviteType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive MultiAnchorInvite matchType=");
        sb.append(matchType);
        sb.append(" inviteType=");
        sb.append(inviteType);
        String battleAttachedInfoStr2 = null;
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        if (matchType != 4 && matchType != 6 && !C20964416u7.LIZLLL(matchType)) {
            InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(this);
            if (interfaceC20906416klLJJJ != null) {
                interfaceC20906416klLJJJ.rg();
            }
            C20955016sb c20955016sbR50 = r50();
            if (c20955016sbR50 != null) {
                c20955016sbR50.LIZIZ(event);
            }
            InterfaceC20964616u9 interfaceC20964616u9LJJJJL = C20900316jm.LJJJJL(this);
            if (interfaceC20964616u9LJJJJL != null) {
                interfaceC20964616u9LJJJJL.ld(0, "receiveInviteMsg");
            }
            reject.invoke();
            return;
        }
        C20900316jm.LJJJJJ(this).LJIILL(matchType, event);
        InterfaceC20964616u9 interfaceC20964616u9LJJJJL2 = C20900316jm.LJJJJL(this);
        if (interfaceC20964616u9LJJJJL2 != null) {
            interfaceC20964616u9LJJJJL2.l5(matchType, event);
        }
        InterfaceC20961816th interfaceC20961816thEj = Ej();
        long linkerId = event.getLinkerId();
        long id = getMRoom().getId();
        ILinkerInviteContent invite3 = event.getInvite();
        if (invite3 != null) {
            str = invite3.get_fromUid();
        } else {
            str = null;
        }
        ILinkerInviteContent invite4 = event.getInvite();
        if (invite4 != null) {
            str2 = invite4.get_secFromUid();
        } else {
            str2 = null;
        }
        Boolean bool = Boolean.FALSE;
        ILinkerInviteContent invite5 = event.getInvite();
        ILinkerInviteContent invite6 = event.getInvite();
        if (invite6 != null) {
            battleAttachedInfoStr2 = invite6.getBattleAttachedInfoStr();
        }
        C20941516qQ c20941516qQ = new C20941516qQ(matchType, inviteType, inviteSource, null, false, true, true, "matchAutoAgree", 0, null, invite5, battleAttachedInfoStr2, 776);
        ILinkerInviteContent invite7 = event.getInvite();
        if (invite7 != null) {
            battleAttachedInfoStr = invite7.getBattleAttachedInfoStr();
        } else {
            battleAttachedInfoStr = null;
        }
        interfaceC20961816thEj.LIZJ(new C20987116xm(7, iOrdinal, linkerId, id, 1, str, str2, bool, 0, c20941516qQ, null, null, battleAttachedInfoStr, null, 11264), null);
        reject.invoke();
    }
}
