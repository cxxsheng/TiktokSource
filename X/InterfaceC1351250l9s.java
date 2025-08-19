package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.0l9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1351250l9s {
    void bindView(InterfaceC2264641Ddj interfaceC2264641Ddj);

    boolean cannotLoadLatest();

    boolean cannotLoadMore();

    boolean deleteItem(String str);

    boolean deleteItemByUid(String str);

    int getPageType(int i);

    Object getViewModel();

    boolean inOriginState();

    boolean init(Fragment fragment);

    boolean isDataEmpty();

    boolean isHasMore();

    boolean isLoadMoreWhileDelete();

    boolean isLoading();

    void request(int i, FeedParam feedParam, int i2, boolean z);

    void unInit();
}
