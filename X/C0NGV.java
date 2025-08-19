package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;

/* renamed from: X.0NGV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGV {
    public static final Integer LIZ() {
        View tabView;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (tabView = bottomTabAbility.getTabView("homepage_home")) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
            int height = iArr[1] + tabView.getHeight();
            int screenHeight = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) - ScreenUtils.getNavigationBarHeight();
            if (height == 0) {
                height = screenHeight;
            }
            return Integer.valueOf(height);
        }
        return null;
    }
}
