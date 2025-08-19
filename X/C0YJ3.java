package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0YJ3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJ3 implements C0YJ2 {
    public final Set<C0YJ2> a = new LinkedHashSet();

    @Override // X.C0YJ2
    public final void onDestroy() {
        Iterator<C0YJ2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.C0YJ2
    public final void onPause() {
        Iterator<C0YJ2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.C0YJ2
    public final void onResume() {
        Iterator<C0YJ2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.C0YJ2
    public final void onStop() {
        Iterator<C0YJ2> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }
}
