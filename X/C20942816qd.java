package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942816qd implements InterfaceC20946516rE<C20945116r0>, InterfaceC20946416rD, InterfaceC20873516fS {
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

    public C20942816qd(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = strategyContext;
        this.b = linkInstanceService;
    }

    @Override // X.InterfaceC20946516rE
    public final void LIZ(Object obj, AObjectS521S0100000_43 reject, AObjectS332S0100000_43 resolve) {
        int i;
        InterfaceC20941316qO interfaceC20941316qOXv;
        C20945116r0 event = (C20945116r0) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        C20987116xm c20987116xm = event.LIZ;
        ILinkReplyResult iLinkReplyResult = event.LIZIZ;
        long j = event.LIZJ;
        sn().LIZIZ(iLinkReplyResult, c20987116xm.LJIIIZ);
        List<IAnchorLinkUser> linkUsers = iLinkReplyResult.getLinkUsers();
        C20944116qq c20944116qqLIZJ = null;
        if (linkUsers != null && (!linkUsers.isEmpty()) && C21000816zz.LIZ.LJI() && !C20900316jm.LJJJJIZL(this).LIZJ() && (interfaceC20941316qOXv = Xv()) != null) {
            interfaceC20941316qOXv.LJIJJ(Long.valueOf(C267520ATr.LIZIZ(iLinkReplyResult)), "replySuccess", CollectionsKt___CollectionsKt.toList(linkUsers));
        }
        C20942616qb c20942616qbJ81 = j81();
        if (c20942616qbJ81 != null) {
            j81().getClass();
            String strLJI = C20942616qb.LJI(j, iLinkReplyResult);
            if (strLJI == null) {
                strLJI = "";
            }
            C20942416qZ c20942416qZLJFF = c20942616qbJ81.LJFF();
            if (c20942416qZLJFF != null) {
                c20944116qqLIZJ = c20942416qZLJFF.LIZJ(strLJI);
            }
        }
        Fo0(C20900316jm.LJ(this).LIZLLL(c20987116xm, iLinkReplyResult, c20987116xm.LJIIIZ, c20944116qqLIZJ, PY()));
        if (iLinkReplyResult.getToBizType() != BizType.PK.ordinal() && iLinkReplyResult.getToBizType() != BizType.OpenGame.ordinal()) {
            i = 64;
        } else {
            i = 4;
        }
        sn().LJJJ = iLinkReplyResult.getToBizType();
        sn().LJJJI = iLinkReplyResult.getEventTrackingInfo();
        nu0(sn().LJ());
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null) {
            C20941616qR c20941616qRLp0 = Lp0();
            C20906116ki c20906116kiLJLLLL = LJLLLL();
            C20939916qA c20939916qALJIILIIL = C20900316jm.LJIILIIL(this);
            String str = c20987116xm.LJIIJ;
            c20939916qALJIILIIL.getClass();
            interfaceC20887716hkLJJIFFI.Od(i, C20894016il.LIZ(c20941616qRLp0, c20906116kiLJLLLL, C20939916qA.LIZJ(str), C20948816rb.LJ(IBattleAttachedInfo.Companion, c20987116xm.LJIIL), iLinkReplyResult.getEventTrackingInfo()));
        }
    }
}
