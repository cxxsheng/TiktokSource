package X;

import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853730XUi extends C20517915Ag {
    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        return null;
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        View viewZ1;
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null && (viewZ1 = topCornerAbility.z1(LJI())) != null) {
            viewZ1.setClickable(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C853730XUi(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
    }
}
