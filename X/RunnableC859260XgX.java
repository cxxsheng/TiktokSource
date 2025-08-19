package X;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0XgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC859260XgX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HotSearchViewPointFragment a;
    public final /* synthetic */ int b;

    public RunnableC859260XgX(HotSearchViewPointFragment hotSearchViewPointFragment, int i) {
        this.a = hotSearchViewPointFragment;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MutableLiveData<Boolean> mutableLiveData;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.a.c;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            linearLayoutManager.scrollToPositionWithOffset(this.b, 0);
        }
        C859370Xgi c859370Xgi = this.a.f;
        if (c859370Xgi != null && (mutableLiveData = c859370Xgi.j) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
    }
}
