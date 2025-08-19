package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715930Rvw extends AbstractC715900Rvt<C715920Rvv> implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C715930Rvw(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.AbstractC715900Rvt
    public final boolean LIZ(InterfaceC715850Rvo interfaceC715850Rvo) {
        C715920Rvv event = (C715920Rvv) interfaceC715850Rvo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ.isAvatarStory()) {
            C428370GkC.LIZ(new C539610KzE(null));
            return false;
        }
        return false;
    }
}
