package X;

import androidx.collection.RenamedSparseArrayCompat;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* renamed from: X.1CVW, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CVW implements Iterator<NavDestination>, KMutableIterator {
    public int a = -1;
    public boolean b;
    public final /* synthetic */ NavGraph c;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a + 1 < this.c.j.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final NavDestination next() {
        if (hasNext()) {
            this.b = true;
            RenamedSparseArrayCompat<NavDestination> renamedSparseArrayCompat = this.c.j;
            int i = this.a + 1;
            this.a = i;
            NavDestination navDestinationValueAt = renamedSparseArrayCompat.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(navDestinationValueAt, "nodes.valueAt(++index)");
            return navDestinationValueAt;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.b) {
            RenamedSparseArrayCompat<NavDestination> renamedSparseArrayCompat = this.c.j;
            renamedSparseArrayCompat.valueAt(this.a).a = null;
            renamedSparseArrayCompat.removeAt(this.a);
            this.a--;
            this.b = false;
            return;
        }
        "You must call next() before you can remove an element".toString();
        throw new IllegalStateException("You must call next() before you can remove an element");
    }

    public C1CVW(NavGraph navGraph) {
        this.c = navGraph;
    }
}
