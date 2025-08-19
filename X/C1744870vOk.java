package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0vOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744870vOk implements InterfaceC21446318pe, InterfaceC1745180vPF {
    public final /* synthetic */ C1744650vOO a;
    public final /* synthetic */ InterfaceC558370LoO b;

    @Override // X.InterfaceC21446318pe
    public final void LJI(C1744930vOq c1744930vOq) {
    }

    @Override // X.InterfaceC21446318pe
    public final void LJIIL(UrlModel urlModel, String str) {
    }

    @Override // X.InterfaceC21446318pe
    public final void LJIJ() {
    }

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
        c1744650vOO.LJIIIIZZ = d;
        this.b.LIZIZ((c1744650vOO.LJII * 0.5d) + (d * 0.5d));
    }

    public C1744870vOk(C1744650vOO c1744650vOO, InterfaceC558370LoO interfaceC558370LoO) {
        this.a = c1744650vOO;
        this.b = interfaceC558370LoO;
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        IMLog.i("livePhoto/upload, doUploadFile video finish");
        this.a.LJ(this.b, null, encryptedVideoContent);
    }
}
