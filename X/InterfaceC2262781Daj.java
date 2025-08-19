package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;

/* renamed from: X.1Daj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2262781Daj {
    void LLIFFJFJJ();

    void Zb(FeedItemList feedItemList, int i);

    void onDelete(C083W c083w);

    void onItemChanged(int i);

    void onItemDeleted(int i);

    void onItemInserted(List<Aweme> list, int i);

    void onRefreshResult(List<Aweme> list, boolean z);

    void showLoadEmpty();

    void showLoadError(Exception exc);

    void showLoadMoreError(Exception exc);

    void showLoadMoreLoading();

    void showLoading();
}
