package X;

import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333311GFa {
    public static final boolean LIZ(InterfaceC972880bJb interfaceC972880bJb, String tabId, String componentId, int i) {
        boolean zLIZLLL;
        Intrinsics.checkNotNullParameter(interfaceC972880bJb, "<this>");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
        if (ABMessageReachBadgeVerifyProcessReuse.LIZJ() && ((ABMessageReachBadgeVerifyProcessReuse.LIZ().LJIIIIZZ() && (interfaceC972880bJb instanceof MFTopTabComponent)) || (ABMessageReachBadgeVerifyProcessReuse.LIZ().LJI() && (interfaceC972880bJb instanceof MPFBottomTabComponent)))) {
            Set<String> setLJ = ABMessageReachBadgeVerifyProcessReuse.LIZ().LJ();
            if (!(setLJ instanceof Collection) || !setLJ.isEmpty()) {
                for (Object obj : setLJ) {
                    if (Intrinsics.areEqual(obj, tabId) || Intrinsics.areEqual(obj, "all")) {
                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                        Set<String> setLIZJ = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZJ();
                        if ((setLIZJ instanceof Collection) && setLIZJ.isEmpty()) {
                            return false;
                        }
                        for (Object obj2 : setLIZJ) {
                            if (Intrinsics.areEqual(obj2, componentId) || Intrinsics.areEqual(obj2, "all")) {
                                switch (i) {
                                    case 101:
                                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                                        zLIZLLL = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZLLL();
                                        break;
                                    case 102:
                                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                                        zLIZLLL = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZIZ();
                                        break;
                                    case 103:
                                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                                        zLIZLLL = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZ();
                                        break;
                                    default:
                                        return false;
                                }
                                if (zLIZLLL) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LIZIZ(IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, String componentId, int i) {
        boolean zLIZLLL;
        Intrinsics.checkNotNullParameter(iHomeTabAbilityCommon, "<this>");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
        if ((ABMessageReachBadgeVerifyProcessReuse.LIZ().LJIIIIZZ() && (iHomeTabAbilityCommon instanceof MFTopTabComponent)) || (ABMessageReachBadgeVerifyProcessReuse.LIZ().LJI() && (iHomeTabAbilityCommon instanceof MPFBottomTabComponent))) {
            Set<String> setLJ = ABMessageReachBadgeVerifyProcessReuse.LIZ().LJ();
            if (!(setLJ instanceof Collection) || !setLJ.isEmpty()) {
                for (Object obj : setLJ) {
                    if (Intrinsics.areEqual(obj, str) || Intrinsics.areEqual(obj, "all")) {
                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                        Set<String> setLIZJ = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZJ();
                        if ((setLIZJ instanceof Collection) && setLIZJ.isEmpty()) {
                            return false;
                        }
                        for (Object obj2 : setLIZJ) {
                            if (Intrinsics.areEqual(obj2, componentId) || Intrinsics.areEqual(obj2, "all")) {
                                switch (i) {
                                    case 101:
                                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                                        zLIZLLL = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZLLL();
                                        break;
                                    case 102:
                                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                                        zLIZLLL = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZIZ();
                                        break;
                                    case 103:
                                        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
                                        zLIZLLL = ABMessageReachBadgeVerifyProcessReuse.LIZ().LIZ();
                                        break;
                                    default:
                                        return false;
                                }
                                if (zLIZLLL) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
