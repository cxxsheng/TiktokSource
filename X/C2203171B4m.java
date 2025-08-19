package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.util.ArrayList;

/* renamed from: X.1B4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203171B4m {
    public static boolean LIZ;
    public static ArrayList<String> LIZIZ = new ArrayList<>();

    public static boolean LIZ() {
        Bundle routeParams;
        InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
        if (homeRouteAbility != null) {
            routeParams = homeRouteAbility.getRouteParams();
        } else {
            routeParams = null;
        }
        if (routeParams != null && routeParams.containsKey("ug_insert_gids")) {
            return true;
        }
        return false;
    }
}
