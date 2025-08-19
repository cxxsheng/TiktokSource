package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715890Rvs extends AbstractC715900Rvt<C715880Rvr> implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C715890Rvs(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.AbstractC715900Rvt
    public final boolean LIZ(InterfaceC715850Rvo interfaceC715850Rvo) {
        C715880Rvr event = (C715880Rvr) interfaceC715850Rvo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ.isSignatureStory()) {
            EventBusWrapper.post(new Object() { // from class: X.0Rvu
            });
            return false;
        }
        return false;
    }
}
