package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0vOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744880vOl implements InterfaceC558330LoK, InterfaceC1745180vPF {
    public final /* synthetic */ C1744650vOO a;
    public final /* synthetic */ InterfaceC558370LoO b;

    @Override // X.InterfaceC1745180vPF
    public final void LIZ() {
        InterfaceC1745180vPF interfaceC1745180vPF;
        InterfaceC558370LoO interfaceC558370LoO = this.b;
        if ((interfaceC558370LoO instanceof InterfaceC1745180vPF) && (interfaceC1745180vPF = (InterfaceC1745180vPF) interfaceC558370LoO) != null) {
            interfaceC1745180vPF.LIZ();
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        this.a.LIZLLL(c558620Lon, this.b);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        C1744650vOO c1744650vOO = this.a;
        c1744650vOO.LJII = d;
        this.b.LIZIZ((d * 0.5d) + (c1744650vOO.LJIIIIZZ * 0.5d));
    }

    public C1744880vOl(C1744650vOO c1744650vOO, InterfaceC558370LoO interfaceC558370LoO) {
        this.a = c1744650vOO;
        this.b = interfaceC558370LoO;
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        IMLog.i("livePhoto/upload, doUploadFile photo finish");
        C1744650vOO c1744650vOO = this.a;
        c1744650vOO.LJFF = str;
        c1744650vOO.LJ(this.b, urlModel, null);
    }
}
