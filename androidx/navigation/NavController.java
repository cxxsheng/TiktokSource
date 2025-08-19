package androidx.navigation;

import X.C1CVR;
import X.C1CVT;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class NavController {
    public NavGraph LIZ;

    public interface OnDestinationChangedListener {
        void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle);
    }

    public NavigatorProvider getNavigatorProvider() {
        return null;
    }

    public NavDestination getCurrentDestination() {
        throw null;
    }

    public NavInflater getNavInflater() {
        throw null;
    }

    public boolean navigateUp() {
        throw null;
    }

    public boolean popBackStack() {
        throw null;
    }

    public NavGraph getGraph() {
        NavGraph navGraph = this.LIZ;
        if (navGraph != null) {
            Intrinsics.checkNotNull(navGraph, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            return navGraph;
        }
        "You must call setGraph() before calling getGraph()".toString();
        throw new IllegalStateException("You must call setGraph() before calling getGraph()");
    }

    public void addOnDestinationChangedListener(OnDestinationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw null;
    }

    public void removeOnDestinationChangedListener(OnDestinationChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        throw null;
    }

    public void navigate(int i, Bundle bundle) {
        navigate(i, bundle, null);
    }

    public void setGraph(NavGraph graph, Bundle bundle) {
        Intrinsics.checkNotNullParameter(graph, "graph");
        if (!Intrinsics.areEqual(this.LIZ, graph)) {
            if (this.LIZ == null) {
                this.LIZ = graph;
                throw null;
            }
            throw null;
        }
        int size = graph.j.size();
        for (int i = 0; i < size; i++) {
            NavDestination navDestinationValueAt = graph.j.valueAt(i);
            NavGraph navGraph = this.LIZ;
            Intrinsics.checkNotNull(navGraph);
            int iKeyAt = navGraph.j.keyAt(i);
            NavGraph navGraph2 = this.LIZ;
            Intrinsics.checkNotNull(navGraph2);
            navGraph2.j.replace(iKeyAt, navDestinationValueAt);
        }
        throw null;
    }

    public void navigate(Uri deepLink, NavOptions navOptions) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        C1CVT c1cvt = new C1CVT(deepLink, null, null);
        NavGraph navGraph = this.LIZ;
        if (navGraph != null) {
            Intrinsics.checkNotNull(navGraph);
            C1CVR c1cvrLJ = navGraph.LJ(c1cvt);
            if (c1cvrLJ != null) {
                Bundle bundleLIZLLL = c1cvrLJ.a.LIZLLL(c1cvrLJ.b);
                if (bundleLIZLLL == null) {
                    bundleLIZLLL = new Bundle();
                }
                Intent intent = new Intent();
                intent.setDataAndType(deepLink, null);
                intent.setAction(null);
                bundleLIZLLL.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                throw null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Navigation destination that matches request ");
            sb.append(c1cvt);
            sb.append(" cannot be found in the navigation graph ");
            sb.append(this.LIZ);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cannot navigate to ");
        sb2.append(c1cvt);
        sb2.append(". Navigation graph has not been set for NavController ");
        sb2.append(this);
        sb2.append('.');
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public void navigate(int i, Bundle bundle, NavOptions navOptions) {
        throw null;
    }
}
