package X;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115330f1M extends ViewModel {
    public final C1669230tQk a = new C1669230tQk();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C1669230tQk c1669230tQk = this.a;
        c1669230tQk.getClass();
        ArrayList arrayList = new ArrayList();
        if (!c1669230tQk.LIZ.isEmpty()) {
            Collection<List<InterfaceC860503Hs>> collectionValues = c1669230tQk.LIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.addAll((List) it.next());
            }
        }
        if (!c1669230tQk.LIZIZ.isEmpty()) {
            arrayList.addAll(c1669230tQk.LIZIZ.values());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        c1669230tQk.LIZ.clear();
        c1669230tQk.LIZIZ.clear();
    }
}
