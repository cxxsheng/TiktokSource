package X;

import X.InterfaceC551120Lch;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.List;

/* renamed from: X.0LeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC552180LeP<PARAM extends InterfaceC551120Lch, RESP, K extends FlowAwemeSet> {
    void afterLoadMoreSuccess(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, List<Aweme> list);

    void afterRefreshSuccess(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, List<Aweme> list);

    void afterRequest(PARAM param, C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, RESP resp);

    void beforeLoadMoreSuccess(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, List<Aweme> list);

    void beforeRefreshSuccess(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, List<Aweme> list);

    void beforeRequest(C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, PARAM param);

    void onRequestFailed(Throwable th);

    void processNewResponse(RESP resp, C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow, PARAM param);
}
