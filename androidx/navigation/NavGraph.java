package androidx.navigation;

import X.C1CVR;
import X.C1CVT;
import X.C1CVW;
import X.C2211251BZo;
import android.net.Uri;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.collection.SparseArrayKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public class NavGraph extends NavDestination implements Iterable<NavDestination>, KMappedMarker {
    public final RenamedSparseArrayCompat<NavDestination> j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f5095m;

    @Deprecated(message = "Use getStartDestinationId instead.", replaceWith = @ReplaceWith(expression = "startDestinationId", imports = {}))
    public final int getStartDestination() {
        return this.k;
    }

    @Override // java.lang.Iterable
    public final Iterator<NavDestination> iterator() {
        return new C1CVW(this);
    }

    @Override // androidx.navigation.NavDestination
    public final int hashCode() {
        int iKeyAt = this.k;
        RenamedSparseArrayCompat<NavDestination> renamedSparseArrayCompat = this.j;
        int size = renamedSparseArrayCompat.size();
        for (int i = 0; i < size; i++) {
            iKeyAt = (((iKeyAt * 31) + renamedSparseArrayCompat.keyAt(i)) * 31) + renamedSparseArrayCompat.valueAt(i).hashCode();
        }
        return iKeyAt;
    }

    @Override // androidx.navigation.NavDestination
    public final String toString() {
        NavDestination navDestinationFindNode;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.f5095m;
        if (str == null || StringsKt__StringsKt.isBlank(str) || (navDestinationFindNode = LJIIIZ(str, true)) == null) {
            navDestinationFindNode = findNode(this.k);
        }
        sb.append(" startDestination=");
        if (navDestinationFindNode == null) {
            String str2 = this.f5095m;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.l;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("0x");
                    sb2.append(Integer.toHexString(this.k));
                    sb.append(StringBuilderCache.release(sb2));
                }
            }
        } else {
            sb.append("{");
            sb.append(navDestinationFindNode.toString());
            sb.append("}");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final void setStartDestination(int i) {
        LJIIJJI(i);
    }

    public final NavDestination findNode(int i) {
        return LJIIIIZZ(i, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraph(Navigator<? extends NavGraph> navGraphNavigator) {
        super(navGraphNavigator);
        Intrinsics.checkNotNullParameter(navGraphNavigator, "navGraphNavigator");
        this.j = new RenamedSparseArrayCompat<>();
    }

    public final C1CVR LJIIJ(C1CVT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return super.LJ(request);
    }

    public final void addAll(NavGraph other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Iterator<NavDestination> it = other.iterator();
        while (it.hasNext()) {
            NavDestination next = it.next();
            it.remove();
            addDestination(next);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.navigation.NavDestination
    public final C1CVR LJ(C1CVT navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        C1CVR c1cvrLJ = super.LJ(navDeepLinkRequest);
        ArrayList arrayList = new ArrayList();
        Iterator<NavDestination> it = iterator();
        while (it.hasNext()) {
            C1CVR c1cvrLJ2 = it.next().LJ(navDeepLinkRequest);
            if (c1cvrLJ2 != null) {
                arrayList.add(c1cvrLJ2);
            }
        }
        return (C1CVR) CollectionsKt___CollectionsKt.maxOrNull((Iterable) CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new C1CVR[]{c1cvrLJ, CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList)}));
    }

    public final void LJIIJJI(int i) {
        if (i != getId()) {
            if (this.f5095m != null) {
                this.k = 0;
                this.f5095m = null;
            }
            this.k = i;
            this.l = null;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start destination ");
        sb.append(i);
        sb.append(" cannot use the same id as the graph ");
        sb.append(this);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    @Override // androidx.navigation.NavDestination
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof NavGraph) && super.equals(obj)) {
            NavGraph navGraph = (NavGraph) obj;
            if (this.j.size() == navGraph.j.size() && this.k == navGraph.k) {
                for (NavDestination navDestination : SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.j))) {
                    if (!Intrinsics.areEqual(navDestination, navGraph.j.get(navDestination.getId()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void addDestination(NavDestination node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int id = node.getId();
        String str = node.h;
        if (id == 0 && str == null) {
            "Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString();
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (this.h != null && !(!Intrinsics.areEqual(str, r0))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Destination ");
            sb.append(node);
            sb.append(" cannot have the same route as graph ");
            sb.append(this);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        if (id != getId()) {
            NavDestination navDestination = this.j.get(id);
            if (navDestination == node) {
                return;
            }
            if (node.getParent() == null) {
                if (navDestination != null) {
                    navDestination.a = null;
                }
                node.a = this;
                this.j.put(node.getId(), node);
                return;
            }
            "Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString();
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Destination ");
        sb2.append(node);
        sb2.append(" cannot have the same id as graph ");
        sb2.append(this);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }

    public final NavDestination LJIIIIZZ(int i, boolean z) {
        NavDestination navDestination = this.j.get(i);
        if (navDestination == null) {
            if (z && getParent() != null) {
                NavGraph parent = getParent();
                Intrinsics.checkNotNull(parent);
                return parent.findNode(i);
            }
            return null;
        }
        return navDestination;
    }

    public final NavDestination LJIIIZ(String route, boolean z) {
        Object next;
        C1CVR c1cvrLJ;
        Intrinsics.checkNotNullParameter(route, "route");
        NavDestination navDestination = this.j.get(C2211251BZo.LIZ(route).hashCode());
        if (navDestination == null) {
            Iterator it = SequencesKt__SequencesKt.asSequence(SparseArrayKt.valueIterator(this.j)).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    NavDestination navDestination2 = (NavDestination) next;
                    navDestination2.getClass();
                    Uri uri = Uri.parse(C2211251BZo.LIZ(route));
                    Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(this)");
                    C1CVT c1cvt = new C1CVT(uri, null, null);
                    if (navDestination2 instanceof NavGraph) {
                        c1cvrLJ = ((NavGraph) navDestination2).LJIIJ(c1cvt);
                    } else {
                        c1cvrLJ = navDestination2.LJ(c1cvt);
                    }
                    if (c1cvrLJ != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            navDestination = (NavDestination) next;
            if (navDestination == null) {
                if (!z || getParent() == null) {
                    return null;
                }
                NavGraph parent = getParent();
                Intrinsics.checkNotNull(parent);
                parent.getClass();
                if (StringsKt__StringsKt.isBlank(route)) {
                    return null;
                }
                return parent.LJIIIZ(route, true);
            }
        }
        return navDestination;
    }
}
