package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.rank.api.search.model.SearchAdOutFeedRankStatusEnum;
import com.ss.android.ugc.aweme.rank.api.search.model.SearchAdOutFeedRankStatusLiveData;

/* renamed from: X.0ery, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109510ery implements Observer<SearchAdOutFeedRankStatusEnum>, ByteXGenericLifecycleObserver {
    public final /* synthetic */ Observer<SearchAdOutFeedRankStatusEnum> a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        SearchAdOutFeedRankStatusLiveData.LIZ.remove(this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.a.onChanged(obj);
    }

    public C1109510ery(Fragment fragment, Observer observer) {
        this.a = observer;
        fragment.getLifecycle().addObserver(this);
    }
}
