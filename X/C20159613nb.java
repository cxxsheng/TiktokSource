package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.xtab.XTabService;

/* renamed from: X.13nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20159613nb {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ C20152713mU LIZLLL;

    public C20159613nb(C20152713mU c20152713mU) {
        this.LIZLLL = c20152713mU;
    }

    public static String LIZ(String str, C14ED c14ed) {
        String str2;
        int i;
        if (c14ed == null) {
            str2 = "root";
            i = -1;
        } else {
            str2 = c14ed.LIZLLL;
            i = c14ed.LIZ;
        }
        String strCurrentShowTab = "";
        if (str == null) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null) {
                str = "";
            } else {
                str = bottomTabAbility.currentShowTab();
            }
        }
        if ("root".equals(str2)) {
            if ("homepage_home".equals(str)) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                }
                if ("homepage_xtab".equals(strCurrentShowTab)) {
                    return C2208701BPt.LIZLLL(XTabService.INSTANCE.getShowingXTabChannel());
                }
                return strCurrentShowTab;
            }
            return str;
        }
        if (!"homepage_home".equals(str2)) {
            return str;
        }
        if ("homepage_xtab".equals(str)) {
            return C2208701BPt.LIZLLL(XTabService.INSTANCE.getShowingXTabChannel());
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            return "";
        }
        if (i == -1) {
            return topTabAbility2.currentShowTab(true);
        }
        return topTabAbility2.getTabId(i, true);
    }
}
