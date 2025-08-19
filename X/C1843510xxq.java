package X;

import android.content.Context;
import android.view.View;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1843510xxq implements InterfaceC1838610xpw {
    public final boolean LIZ;
    public final C2072607xR LIZIZ = new C2072607xR();

    @Override // X.InterfaceC1838610xpw
    public InterfaceC1749950vWw LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1838610xpw
    public C2072607xR LIZ() {
        return this.LIZIZ;
    }

    public boolean LJFF() {
        return this.LIZ;
    }

    public C1843510xxq(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC1838610xpw
    public List<C319460CXl> LJ(C1842120xvb model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return CollectionsKt__CollectionsJVMKt.listOf(new C319460CXl(1, new Object()));
    }

    @Override // X.InterfaceC1838610xpw
    public void LIZIZ(View badgeView, C319460CXl badgeData, C1842120xvb model) {
        C1843520xxr c1843520xxr;
        Intrinsics.checkNotNullParameter(badgeView, "badgeView");
        Intrinsics.checkNotNullParameter(badgeData, "badgeData");
        Intrinsics.checkNotNullParameter(model, "model");
        if ((badgeView instanceof C1843520xxr) && (c1843520xxr = (C1843520xxr) badgeView) != null) {
            c1843520xxr.LIZ(model);
        }
    }

    @Override // X.InterfaceC1838610xpw
    public View LIZJ(Context context, C319460CXl badgeData, C1842120xvb model, InterfaceC1838040xp1 interfaceC1838040xp1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(badgeData, "badgeData");
        Intrinsics.checkNotNullParameter(model, "model");
        return new C1843520xxr(context, interfaceC1838040xp1, LJFF(), 2);
    }
}
