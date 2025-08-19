package X;

import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXM extends C0XXK {
    @Override // X.AbstractC854350XWs
    public final void LIZIZ() {
    }

    @Override // X.AbstractC854350XWs
    public final void LJ() {
    }

    @Override // X.C0XXK, X.AbstractC854350XWs
    public final void LJFF() {
        super.LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXM(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    @Override // X.C0XXK
    public final void LJI(View view) {
        String enterMethod;
        Intrinsics.checkNotNullParameter(view, "view");
        C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
        if (mPFHomePageControllerAbility != null) {
            mPFHomePageControllerAbility.ie("click_mode");
        }
        C0XXT mPFHomePageControllerAbility2 = EzHomePage.getMPFHomePageControllerAbility();
        if (mPFHomePageControllerAbility2 == null || (enterMethod = mPFHomePageControllerAbility2.getEnterMethod()) == null) {
            enterMethod = "click";
        }
        C0XFU.LIZ(enterMethod, this.a.LIZJ, "");
    }
}
