package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;

/* renamed from: X.1BWF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BWF {
    public static C1BVT LIZ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (topTabAbility instanceof InterfaceC2210331BWa)) {
            C1BVT c1bvtLJIIIZ = ((InterfaceC2210331BWa) topTabAbility).LJIIIZ();
            if (c1bvtLJIIIZ instanceof C1BVT) {
                return c1bvtLJIIIZ;
            }
        }
        return null;
    }

    public static C1BV7 LIZIZ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (topTabAbility instanceof InterfaceC2210331BWa)) {
            C1BV7 c1bv7LJLJL = ((InterfaceC2210331BWa) topTabAbility).LJLJL();
            if (c1bv7LJLJL instanceof C1BV7) {
                return c1bv7LJLJL;
            }
        }
        return null;
    }
}
