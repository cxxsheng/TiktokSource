package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageControllerExpr;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854490XXg extends AbstractC2208801BQd {
    public final /* synthetic */ MPFHomePageControllerComponent LIZIZ;

    public C854490XXg() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C854490XXg(MPFHomePageControllerComponent mPFHomePageControllerComponent) {
        super("home_page_controller");
        this.LIZIZ = mPFHomePageControllerComponent;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZ(Context context) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        Intrinsics.checkNotNullParameter(context, "context");
        if (HomePageControllerExpr.LIZIZ().LIZIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
                this.LIZIZ.open("double_click");
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZJ(Context context) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        Intrinsics.checkNotNullParameter(context, "context");
        if (HomePageControllerExpr.LIZIZ().LIZ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
                this.LIZIZ.open("click");
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZIZ(Context context) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        View tabView;
        Intrinsics.checkNotNullParameter(context, "context");
        if (HomePageControllerExpr.LIZIZ().LIZJ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null && (tabView = bottomTabAbility2.getTabView("homepage_home")) != null) {
                    tabView.performHapticFeedback(0);
                }
                this.LIZIZ.open("long_click");
                return true;
            }
        }
        return false;
    }
}
