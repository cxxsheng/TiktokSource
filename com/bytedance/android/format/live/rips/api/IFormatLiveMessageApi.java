package com.bytedance.android.format.live.rips.api;

import X.C1E1A;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes46.dex */
public interface IFormatLiveMessageApi extends ExposeApi {
    int getMaxMessageWidth();

    Pair<Integer, Integer> readChatMsgQueryAndAnswerCountPair();

    void showHistoryMessageList(List<? extends C1E1A> list);

    void showMessage(C1E1A c1e1a);

    void showOuterWelcome();

    void tryScrollToBottomWhenMessageUpdate();

    void updateChatMsgQueryAndAnswerCountPair(Pair<Integer, Integer> pair);
}
