package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;

/* renamed from: X.03VM, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VM {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LIZ() {
        String strCurrentShowTab;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (strCurrentShowTab = bottomTabAbility.currentShowTab()) != null) {
            switch (strCurrentShowTab.hashCode()) {
                case -1289597002:
                    if (strCurrentShowTab.equals("homepage_familiar")) {
                        return "homepage_familiar";
                    }
                    break;
                case -376425896:
                    if (strCurrentShowTab.equals("homepage_profile")) {
                        return "personal_homepage";
                    }
                    break;
                case 910467728:
                    if (strCurrentShowTab.equals("homepage_home")) {
                        return "homepage";
                    }
                    break;
                case 1491203484:
                    if (strCurrentShowTab.equals("homepage_notification")) {
                        return "message";
                    }
                    break;
                case 1691937916:
                    if (strCurrentShowTab.equals("homepage_hot")) {
                        return "homepage";
                    }
                    break;
            }
        }
        return "";
    }
}
