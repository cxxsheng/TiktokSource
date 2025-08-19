package X;

import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import java.util.List;

/* renamed from: X.114B, reason: invalid class name */
/* loaded from: classes33.dex */
public interface C114B {
    void onLoadMoreFailed(Throwable th);

    void onLoadMoreResult(List<BrowseItem> list, boolean z, boolean z2, long j, long j2, String str);

    void onLoading();

    void onLoadingMore();

    void onRefreshFailed(Throwable th);

    void onRefreshResult(String str, List<BrowseItem> list, long j, boolean z, boolean z2, long j2, long j3, int i, Integer num);

    void setBrowseRecordListListener(C114A c114a);
}
