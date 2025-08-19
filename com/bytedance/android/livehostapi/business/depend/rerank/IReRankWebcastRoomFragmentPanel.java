package com.bytedance.android.livehostapi.business.depend.rerank;

import X.InterfaceC272720Afj;
import com.bytedance.android.live.base.model.feed.FeedItem;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public interface IReRankWebcastRoomFragmentPanel {
    List<FeedItem> B2();

    JSONArray RM(long j);

    int getCurIndex();

    String getEnterSource();

    void replaceFeedItems(int i, List<? extends FeedItem> list, List<? extends FeedItem> list2, InterfaceC272720Afj interfaceC272720Afj);
}
