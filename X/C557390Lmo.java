package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557390Lmo extends RecyclerView.OnScrollListener implements InterfaceC557400Lmp {
    public final Function1<Integer, CharSequence> a;
    public final PublishSubject<CharSequence> b;

    @Override // X.InterfaceC557400Lmp
    public final Observable<CharSequence> LJLI() {
        Observable<CharSequence> observableDistinctUntilChanged = this.b.hide().distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "distinctUntilChanged(...)");
        return observableDistinctUntilChanged;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C557390Lmo(RecyclerView recyclerView, Function1<? super Integer, ? extends CharSequence> sectionTextMapper) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sectionTextMapper, "sectionTextMapper");
        this.a = sectionTextMapper;
        recyclerView.addOnScrollListener(this);
        PublishSubject<CharSequence> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            iFindFirstVisibleItemPosition = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)[0];
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        this.b.onNext(this.a.invoke(Integer.valueOf(iFindFirstVisibleItemPosition)));
    }
}
