package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXJ extends AbstractC683410Qka<C0RXI> implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C0RXJ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.AbstractC683410Qka
    public final boolean LIZ(InterfaceC683390QkY interfaceC683390QkY) {
        C0RXI event = (C0RXI) interfaceC683390QkY;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event.LIZIZ instanceof FragmentActivity) && event.LIZ != null) {
            C756900Tfp.LIZ().LJJI(RealStartPublishServiceFrom.OUTER, (FragmentActivity) event.LIZIZ, event.LIZ);
            return true;
        }
        return false;
    }
}
