package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MPFBottom2TabReplaceComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208191BNu extends AbstractC2208801BQd {
    public String LIZIZ;
    public final /* synthetic */ MPFBottom2TabReplaceComponent LIZJ;

    public C2208191BNu() {
        throw null;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2208191BNu(MPFBottom2TabReplaceComponent mPFBottom2TabReplaceComponent) {
        super("home_page_bottom_2_replace");
        this.LIZJ = mPFBottom2TabReplaceComponent;
        this.LIZIZ = "";
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZIZ(Context context) {
        String strCurrentShowTab;
        View tabView;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (tabView = bottomTabAbility.getTabView(this.LIZIZ)) != null) {
            tabView.performHapticFeedback(0);
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 == null || (strCurrentShowTab = bottomTabAbility2.currentShowTab()) == null || !(!Intrinsics.areEqual(strCurrentShowTab, "homepage_home"))) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab = "";
            }
        }
        this.LIZJ.Li0(new C20640815j1(strCurrentShowTab, "long_press_tab", this.LIZIZ));
        return true;
    }
}
