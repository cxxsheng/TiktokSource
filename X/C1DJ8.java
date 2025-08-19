package X;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJ8, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJ8 implements InterfaceC1626610sK0 {
    public final /* synthetic */ C2257881DIx LIZ;
    public final /* synthetic */ C2257901DIz LIZIZ;

    @Override // X.InterfaceC1626610sK0
    public final void LIZ(AbstractC1607270roo<C19867812hd, ? extends Exception> result) {
        Message messageObtainMessage;
        Intrinsics.checkNotNullParameter(result, "result");
        C2257901DIz c2257901DIz = this.LIZIZ;
        c2257901DIz.LIZJ = result;
        HandlerC1234290i7E handlerC1234290i7E = this.LIZ.d;
        if (handlerC1234290i7E != null && (messageObtainMessage = handlerC1234290i7E.obtainMessage(C2257881DIx.o, c2257901DIz)) != null) {
            messageObtainMessage.sendToTarget();
        }
    }

    public C1DJ8(C2257881DIx c2257881DIx, C2257901DIz c2257901DIz) {
        this.LIZ = c2257881DIx;
        this.LIZIZ = c2257901DIz;
    }
}
