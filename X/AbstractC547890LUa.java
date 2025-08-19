package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC547890LUa implements C0LUZ {
    public C0LUY LIZ;

    public abstract C0LUY LIZLLL(InterfaceC550250LbI interfaceC550250LbI);

    @Override // X.C0LUZ
    public final C0LUY LIZIZ(InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        if (this.LIZ == null) {
            this.LIZ = LIZLLL(managerContext);
        }
        C0LUY c0luy = this.LIZ;
        Intrinsics.checkNotNull(c0luy, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombar.components.IDetailBottomOperation");
        return c0luy;
    }
}
