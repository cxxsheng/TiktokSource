package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXS extends C0XXK {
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
    public C0XXS(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    @Override // X.C0XXK
    public final void LJI(View view) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        String enterMethod;
        View tabView;
        Intrinsics.checkNotNullParameter(view, "view");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
            C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility != null) {
                mPFHomePageControllerAbility.ie("click_mode");
                mPFHomePageControllerAbility.ck1(this.a.LIZJ);
            }
            C0XXV.LIZ = "homepage_control";
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null && (tabView = bottomTabAbility2.getTabView("homepage_home")) != null) {
                tabView.setTag(R.id.vuf, 2);
                tabView.performClick();
                tabView.setTag(R.id.vuf, null);
            }
            C0XXT mPFHomePageControllerAbility2 = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility2 == null || (enterMethod = mPFHomePageControllerAbility2.getEnterMethod()) == null) {
                enterMethod = "click";
            }
            C0XFU.LIZ(enterMethod, "refresh_homepage", "");
            return;
        }
        C0XXT mPFHomePageControllerAbility3 = EzHomePage.getMPFHomePageControllerAbility();
        if (mPFHomePageControllerAbility3 == null) {
            return;
        }
        mPFHomePageControllerAbility3.ie("empty");
    }
}
