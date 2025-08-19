package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20943516qk implements InterfaceC20946516rE<C20945116r0>, InterfaceC20946416rD, InterfaceC20873516fS {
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

    public C20943516qk(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = strategyContext;
        this.b = linkInstanceService;
    }

    @Override // X.InterfaceC20946516rE
    public final void LIZ(Object obj, AObjectS521S0100000_43 reject, AObjectS332S0100000_43 resolve) {
        AnchorUILayoutManager anchorUILayoutManagerLIZ;
        C20945116r0 event = (C20945116r0) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        C20987116xm c20987116xm = event.LIZ;
        ILinkReplyResult iLinkReplyResult = event.LIZIZ;
        if (!c20987116xm.LJIIIZ.LJFF) {
            resolve.invoke(event);
            return;
        }
        if (c20987116xm.LJ == 1) {
            sn().LIZIZ(iLinkReplyResult, c20987116xm.LJIIIZ);
            nu0(sn().LJ());
            RevLinkStreamInteractScope revLinkStreamInteractScopeInvoke = Hk1().invoke();
            if (revLinkStreamInteractScopeInvoke != null && (anchorUILayoutManagerLIZ = C20981016wn.LIZ(revLinkStreamInteractScopeInvoke)) != null) {
                anchorUILayoutManagerLIZ.LIZ(new C0AKV(iLinkReplyResult.getLayoutInfo().getLayoutDetails()), "multi_reply_success");
            }
        }
        int i = c20987116xm.LJ;
        C20941516qQ c20941516qQ = c20987116xm.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replyMultiAnchor success ");
        sb.append(i);
        sb.append(' ');
        sb.append(c20941516qQ);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
        resolve.invoke(event);
    }
}
