package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20943716qm implements InterfaceC20873516fS, InterfaceC20944316qs {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20944316qs b;
    public final C20941016qL c;

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return this.b.DN0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        return this.b.Ej();
    }

    @Override // X.InterfaceC20944316qs
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.b.Fg(i, function0, z, reqSrc, z2);
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.b.Fo0(c20906116ki);
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.b.Hk1();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.b.LJJLJLI();
    }

    @Override // X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.b.LJLLLL();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return this.b.LLJJIJIL();
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.b.Lp0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.b.PY();
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        return this.b.T00();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.b.TA0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.b.Xv();
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.b.YU0(interfaceC20948216rV);
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.b.aR();
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        return this.b.dx();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return this.b.getLinkInternalDataSet();
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        return this.b.getMRoom();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        return this.b.h71();
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.b.j81();
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.b.kp0();
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.b.nu0(c20941616qR);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        return this.b.r50();
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.b.sn();
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.b.mo23zf();
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20944316qs
    public final void reset(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        sn().LIZJ(src);
        mo23zf().setValue(C20947616rP.LIZIZ);
        C20900316jm.LJIIL(this).LJII = "";
        ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).resetLinkData();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PKLinkBizDataContext.reset by ");
        sb.append(src);
        C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb), null);
    }

    public C20943716qm(InterfaceC20901816k1 linkInstanceService, InterfaceC20944316qs layoutOutStrategyContext) {
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(layoutOutStrategyContext, "layoutOutStrategyContext");
        this.a = linkInstanceService;
        this.b = layoutOutStrategyContext;
        this.c = new C20941016qL(linkInstanceService);
    }
}
