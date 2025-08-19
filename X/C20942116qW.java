package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942116qW implements InterfaceC20946516rE<ILinkerMessage>, InterfaceC20946416rD, InterfaceC20873516fS {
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

    public C20942116qW(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = strategyContext;
        this.b = linkInstanceService;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d8  */
    @Override // X.InterfaceC20946516rE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Object r34, Y.AObjectS521S0100000_43 r35, Y.AObjectS332S0100000_43 r36) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20942116qW.LIZ(java.lang.Object, Y.AObjectS521S0100000_43, Y.AObjectS332S0100000_43):void");
    }
}
