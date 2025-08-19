package androidx.navigation;

import X.C1CVX;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class NavGraphBuilder extends NavDestinationBuilder<NavGraph> {
    public final NavigatorProvider LJI;
    public final int LJII;
    public final List<NavDestination> LJIIIIZZ;

    public final NavigatorProvider getProvider() {
        return this.LJI;
    }

    @Override // androidx.navigation.NavDestinationBuilder
    public NavGraph build() {
        NavGraph navGraph = (NavGraph) super.build();
        List<NavDestination> nodes = this.LJIIIIZZ;
        navGraph.getClass();
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        for (NavDestination navDestination : nodes) {
            if (navDestination != null) {
                navGraph.addDestination(navDestination);
            }
        }
        int i = this.LJII;
        if (i == 0) {
            if (this.LIZJ != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        navGraph.setStartDestination(i);
        return navGraph;
    }

    public final <D extends NavDestination> void destination(NavDestinationBuilder<? extends D> navDestination) {
        Intrinsics.checkNotNullParameter(navDestination, "navDestination");
        this.LJIIIIZZ.add(navDestination.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to build your NavGraph instead", replaceWith = @ReplaceWith(expression = "NavGraphBuilder(provider, startDestination = startDestination.toString(), route = id.toString())", imports = {}))
    public NavGraphBuilder(NavigatorProvider provider, int i, int i2) {
        super(provider.getNavigator(C1CVX.class), i);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIIIZZ = new ArrayList();
        this.LJI = provider;
        this.LJII = i2;
    }
}
