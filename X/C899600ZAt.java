package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899600ZAt implements ISearchKeywordContract$IKeywordPresenter, ByteXGenericLifecycleObserver {
    public final SearchKeywordViewModel a;
    public final SearchEditTextViewModel b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter
    public final String getEditText() {
        String value = this.b.Yk1().getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter, X.C0YJ1
    public final C899580ZAr getKeyword() {
        C899580ZAr value = this.a.Yk1().getValue();
        if (value == null) {
            return new C899580ZAr(null, null, null, 7);
        }
        return value;
    }

    @Override // com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter
    public final void LIZ(C899580ZAr keywordBean) {
        Intrinsics.checkNotNullParameter(keywordBean, "keywordBean");
        this.a.Yk1().setValue(keywordBean);
    }

    public C899600ZAt(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = (SearchKeywordViewModel) ViewModelProviders.of(activity).get(SearchKeywordViewModel.class);
        this.b = (SearchEditTextViewModel) ViewModelProviders.of(activity).get(SearchEditTextViewModel.class);
    }
}
