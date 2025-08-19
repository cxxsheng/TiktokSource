package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.PhotoConcurrentMediaUploadSendMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0vOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744760vOZ implements InterfaceC558330LoK, InterfaceC1745180vPF {
    public boolean a;
    public final /* synthetic */ PhotoConcurrentMediaUploadSendMessage b;

    @Override // X.InterfaceC1745180vPF
    public final void LIZ() {
        this.a = true;
    }

    public C1744760vOZ(PhotoConcurrentMediaUploadSendMessage photoConcurrentMediaUploadSendMessage) {
        this.b = photoConcurrentMediaUploadSendMessage;
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        InterfaceC558370LoO interfaceC558370LoO;
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoUploadCallback onError info ");
        sb.append(c558620Lon);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1744830vOg c1744830vOg = new C1744830vOg();
        c1744830vOg.LJ = c558620Lon;
        c1744830vOg.LIZ = false;
        c1744830vOg.LJIIIZ = this.a;
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null && (interfaceC558370LoO = c1744790vOc.f) != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        this.b.LJI(c1744830vOg);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        InterfaceC558370LoO interfaceC558370LoO;
        InterfaceC558370LoO interfaceC558370LoO2;
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoUploadCallback onProgress ");
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        } else {
            interfaceC558370LoO = null;
        }
        sb.append(interfaceC558370LoO);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PhotoUploadCallback onProgress percent ");
        sb2.append(d);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        C1744790vOc c1744790vOc2 = this.b.LIZIZ;
        if (c1744790vOc2 != null && (interfaceC558370LoO2 = c1744790vOc2.f) != null) {
            interfaceC558370LoO2.LIZIZ(d);
        }
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        InterfaceC558330LoK interfaceC558330LoK;
        this.b.getClass();
        PhotoConcurrentMediaUploadSendMessage.LJIIIIZZ(urlModel);
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoUploadCallback ");
        sb.append(str);
        sb.append(" realUpload ");
        sb.append(z);
        InterfaceC558370LoO interfaceC558370LoO = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1744830vOg c1744830vOg = new C1744830vOg();
        PhotoConcurrentMediaUploadSendMessage photoConcurrentMediaUploadSendMessage = this.b;
        c1744830vOg.LIZIZ = str;
        c1744830vOg.LIZ = true;
        c1744830vOg.LIZJ = System.currentTimeMillis() - photoConcurrentMediaUploadSendMessage.LIZ.LIZ.LJI;
        c1744830vOg.LIZLLL = z;
        c1744830vOg.LJI = urlModel;
        c1744830vOg.LJIIIZ = this.a;
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        }
        if ((interfaceC558370LoO instanceof InterfaceC558330LoK) && (interfaceC558330LoK = (InterfaceC558330LoK) interfaceC558370LoO) != null) {
            interfaceC558330LoK.LJIILL(urlModel, str, z);
        }
        this.b.LJI(c1744830vOg);
    }
}
