package X;

import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.Navigator;

@Navigator.Name("navigation")
/* renamed from: X.1CVX, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CVX extends Navigator<NavGraph> {
    @Override // androidx.navigation.Navigator
    public final NavDestination LIZ() {
        return new NavGraph(this);
    }
}
