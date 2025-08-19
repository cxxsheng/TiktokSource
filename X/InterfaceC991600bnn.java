package X;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;

/* renamed from: X.0bnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC991600bnn extends ViewModelStoreOwner, DefaultLifecycleObserver {
    void KF0();

    boolean M3();

    void O90();

    GuessLikeAdapter getAdapter();

    int getBodyWidth();

    Context getContext();

    GuessLikeRecyclerView getGuessLikeRecyclerView();

    LifecycleOwner getLifeCycleOwner();

    int getPreLoadMoreCount();

    void tryLoadMore();

    boolean vB0();
}
