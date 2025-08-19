package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.1Dal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2262801Dal {
    void Ad(C408120Fsd c408120Fsd);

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
