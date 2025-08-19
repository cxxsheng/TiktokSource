package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IProp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ssX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1648020ssX implements InterfaceC1651560syF {
    @Override // X.InterfaceC1651560syF
    public final boolean LIZ(boolean z, boolean z2, boolean z3) {
        if (z) {
            return (z2 || z3) ? false : true;
        }
        return true;
    }

    @Override // X.InterfaceC1651560syF
    public boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1651560syF
    public boolean LJ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1651560syF
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1651560syF
    public final C1648220ssr LJIIIIZZ(IProp prop) {
        Intrinsics.checkNotNullParameter(prop, "prop");
        return new C1648220ssr(prop);
    }

    @Override // X.InterfaceC1651560syF
    public final C1648840str LJIIJJI(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        return new C1648840str(gift);
    }
}
