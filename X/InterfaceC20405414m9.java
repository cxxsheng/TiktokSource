package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import java.util.List;

/* renamed from: X.14m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20405414m9 {
    boolean Jh(Conversation conversation);

    Conversation LJIILJJIL(long j, long j2, String str);

    void LJJJLL(Conversation conversation);

    void LJJLIIIJILLIZJL(String str, IConversationObserver iConversationObserver);

    void LJJLIL(String str, IConversationObserver iConversationObserver);

    void LLFZ(List<? extends Conversation> list);

    void Z(Conversation conversation);

    void addObserver(IConversationListObserver iConversationListObserver);

    Conversation getConversation(long j);

    Conversation getConversation(String str);

    void i(Conversation conversation);

    void onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo);

    void removeObserver(IConversationListObserver iConversationListObserver);

    void reset();
}
