package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.feed.FeedItem;

/* renamed from: X.1ENd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2284461ENd<T> {
    MutableLiveData LIZ();

    MutableLiveData LIZIZ();

    void LIZJ(int i);

    MutableLiveData LIZLLL();

    MutableLiveData LJ();

    int LJFF(FeedItem feedItem);

    void Sf(String str, String str2);

    T get(int i);

    LiveData<PagedList<T>> getPageList();

    MutableLiveData hasMore();

    MutableLiveData isEmpty();

    void refresh();

    void remove(T t2);

    void retry();

    int size();

    void update();
}
