package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.BadgeType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1843540xxt extends C1843510xxq {
    public final boolean LIZJ;
    public final C2072607xR LIZLLL;

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final InterfaceC1749950vWw LIZLLL() {
        return null;
    }

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final C2072607xR LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C1843510xxq
    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C1843540xxt(boolean z) {
        super(z);
        this.LIZJ = z;
        this.LIZLLL = new C2072607xR();
    }

    @Override // X.C1843510xxq, X.InterfaceC1838610xpw
    public final void LIZIZ(View badgeView, C319460CXl badgeData, C1842120xvb model) {
        C1843520xxr c1843520xxr;
        Intrinsics.checkNotNullParameter(badgeView, "badgeView");
        Intrinsics.checkNotNullParameter(badgeData, "badgeData");
        Intrinsics.checkNotNullParameter(model, "model");
        if (badgeData.LIZ == BadgeType.ACTIVE.getValue()) {
            Object obj = model.LIZJ;
            if ((obj instanceof IMContact) && obj != null && (badgeView instanceof C1843520xxr) && (c1843520xxr = (C1843520xxr) badgeView) != null) {
                c1843520xxr.LIZ(model);
            }
        }
    }
}
