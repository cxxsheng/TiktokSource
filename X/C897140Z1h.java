package X;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* renamed from: X.0Z1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C897140Z1h<T> implements InterfaceC897260Z1t, Continuation<T, Task<T>> {
    public boolean a;
    public SearchResultParam b;

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        this.a = true;
        SearchResultParam searchResultParam = this.b;
        if (searchResultParam != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(searchResultParam);
            searchResultShowEventLJIIIIZZ.LJIJ();
            searchResultShowEventLJIIIIZZ.LJIILIIL("SearchRequestTaskCancellation#cancel");
            searchResultShowEventLJIIIIZZ.LJI();
        }
    }

    @Override // bolts.Continuation
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public Task<T> then(Task<T> task) {
        if (this.a) {
            return null;
        }
        return task;
    }
}
