package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;

/* renamed from: X.1BWM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BWM {
    public static C1BVO LIZ() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || !(bottomTabAbility instanceof InterfaceC2210541BWv)) {
            return null;
        }
        C1BWZ c1bwzLJIIIZ = ((InterfaceC2210541BWv) bottomTabAbility).LJIIIZ();
        if (!(c1bwzLJIIIZ instanceof C1BVO)) {
            return null;
        }
        return (C1BVO) c1bwzLJIIIZ;
    }
}
