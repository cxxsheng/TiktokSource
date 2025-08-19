package X;

import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663010tGi implements InterfaceC1664700tJR {
    public final SoftReference<InterfaceC1661570tEO> LIZ;

    @Override // X.InterfaceC1664700tJR
    public final void LIZ() {
    }

    @Override // X.InterfaceC1664700tJR
    public final void onStart() {
    }

    @Override // X.InterfaceC1664700tJR
    public final void onFinish() {
        InterfaceC1661570tEO interfaceC1661570tEO = this.LIZ.get();
        if (interfaceC1661570tEO != null) {
            interfaceC1661570tEO.LJI();
        }
    }

    public C1663010tGi(InterfaceC1661570tEO playMob) {
        Intrinsics.checkNotNullParameter(playMob, "playMob");
        this.LIZ = new SoftReference<>(playMob);
    }
}
