package X;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0beg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985950beg extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public List<AbstractC988250biO> a = new ArrayList();

    public final void Yk1() {
        List<AbstractC988250biO> list;
        CollectionsKt__CollectionsKt.emptyList();
        synchronized (this) {
            list = this.a;
            this.a = new ArrayList();
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((AbstractC988250biO) it.next()).LJJIL();
        }
    }
}
