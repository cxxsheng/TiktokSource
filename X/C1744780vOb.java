package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.PhotoConcurrentMediaUploadSendMessage;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0vOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744780vOb implements InterfaceC1745060vP3, InterfaceC1745180vPF {
    public boolean a;
    public final /* synthetic */ PhotoConcurrentMediaUploadSendMessage b;

    @Override // X.InterfaceC1745180vPF
    public final void LIZ() {
        this.a = true;
    }

    public C1744780vOb(PhotoConcurrentMediaUploadSendMessage photoConcurrentMediaUploadSendMessage) {
        this.b = photoConcurrentMediaUploadSendMessage;
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        InterfaceC558370LoO interfaceC558370LoO;
        InterfaceC558370LoO interfaceC558370LoO2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/upload, onProgress percent=");
        sb.append(d);
        sb.append(", receiver = ");
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        } else {
            interfaceC558370LoO = null;
        }
        sb.append(interfaceC558370LoO);
        IMLog.i(StringBuilderCache.release(sb));
        C1744790vOc c1744790vOc2 = this.b.LIZIZ;
        if (c1744790vOc2 != null && (interfaceC558370LoO2 = c1744790vOc2.f) != null) {
            interfaceC558370LoO2.LIZIZ(d);
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        InterfaceC558370LoO interfaceC558370LoO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/upload, error info=");
        sb.append(c558620Lon);
        IMLog.i(StringBuilderCache.release(sb));
        C1744830vOg c1744830vOg = new C1744830vOg();
        c1744830vOg.LIZ = false;
        c1744830vOg.LJIIIZ = this.a;
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null && (interfaceC558370LoO = c1744790vOc.f) != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        this.b.LJI(c1744830vOg);
    }

    @Override // X.InterfaceC1745060vP3
    public final void LJII(String str, UrlModel urlModel, EncryptedVideoContent encryptedVideoContent) {
        InterfaceC558330LoK interfaceC558330LoK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/upload, both onComplete picUrlModel=");
        sb.append(urlModel);
        sb.append(", encryptedVideoContent=");
        sb.append(encryptedVideoContent);
        sb.append(", uploadImagePath = ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        this.b.getClass();
        PhotoConcurrentMediaUploadSendMessage.LJIIIIZZ(urlModel);
        C1744830vOg c1744830vOg = new C1744830vOg();
        PhotoConcurrentMediaUploadSendMessage photoConcurrentMediaUploadSendMessage = this.b;
        c1744830vOg.LIZIZ = str;
        c1744830vOg.LIZ = true;
        c1744830vOg.LIZJ = System.currentTimeMillis() - photoConcurrentMediaUploadSendMessage.LIZ.LIZ.LJI;
        c1744830vOg.LIZLLL = true;
        c1744830vOg.LJI = urlModel;
        c1744830vOg.LJIIIIZZ = encryptedVideoContent;
        c1744830vOg.LJIIIZ = this.a;
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        InterfaceC558370LoO interfaceC558370LoO = null;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        }
        if ((interfaceC558370LoO instanceof InterfaceC558330LoK) && (interfaceC558330LoK = (InterfaceC558330LoK) interfaceC558370LoO) != null) {
            interfaceC558330LoK.LJIILL(urlModel, str, true);
        }
        this.b.LJI(c1744830vOg);
    }
}
