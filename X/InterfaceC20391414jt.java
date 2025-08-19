package X;

import android.util.Pair;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.im.core.stranger.StrangerBox;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.14jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20391414jt {
    long C(Conversation conversation);

    int LIZLLL();

    List<String> LJIIJ(long j);

    List LJIIJJI(int i, long j, long j2, long j3, boolean z);

    void LJIIZILJ(Conversation conversation);

    Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i);

    List<Conversation> LJIJJLI(Set<Long> set);

    boolean LJJ(boolean z);

    List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer);

    List LJJIIZ(int i, long j);

    List LJJIJIIJI(int i, long j, String str);

    boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam);

    List<Conversation> LJJJ(List<String> list, boolean z, long j, long j2, int i);

    List<Conversation> LJJJJ(long j);

    boolean LJJJJJ(int i, String str);

    boolean LJJJJLI(Conversation conversation);

    List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams);

    List<Conversation> LJJLI();

    boolean LJLJJI(String str);

    int LLJIJIL();

    void LLLL();

    void LLZIL(long j, String str);

    List<Conversation> LLZZZIL();

    void M(Conversation conversation, Message message);

    List S(int i, long j, long j2, long j3, boolean z);

    List<Conversation> S0(ConversationInitParam conversationInitParam);

    int W1(List<? extends Set<String>> list);

    List Y1(int i, List list);

    boolean addOrRemoveConversationFromFoldBox(String str, int i);

    List<Conversation> batchGetUnreadConversationListSync(List<String> list, int[] iArr, int i, int i2);

    void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map);

    long computeUnreadCount(Conversation conversation);

    void delete(List<String> list);

    boolean deleteAllStranger(int i);

    boolean deleteConversation(String str);

    boolean dissolveConversation(String str);

    List<Conversation> getAllConversationByInboxType(int i, boolean z);

    List<String> getAllConversationId();

    List<String> getAllConversationId(boolean z, int i);

    Map<String, Integer> getAllConversationIdMap();

    List<Conversation> getAllRemainConversation();

    Map<String, UnReadCountInfo> getBizUnreadCount();

    List getConsultBoxConversation(int i, long j);

    Conversation getConversation(long j);

    Conversation getConversation(String str);

    Conversation getConversation(String str, boolean z);

    Conversation getConversation(String str, boolean z, boolean z2);

    List<Conversation> getConversationBelowSortOrder(long j, long j2, int i);

    List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z);

    List<Conversation> getConversationBySortOrder(long j);

    List<Conversation> getConversationBySortOrderByType(int[] iArr, long j);

    QueryConversationResultBean getConversationFromIdListAsync(List<String> list, long j, int i);

    long getConversationMinIndex(String str);

    List<Conversation> getConversationRange(int i, int i2);

    long getConversationReadIndex(String str);

    long getConversationUnreadCount(String str);

    List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2);

    List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2);

    QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i);

    Conversation getLastUnreadConversationByTargetLabel(List<String> list);

    Conversation getLatestConsultBoxConversation();

    Conversation getLatestSingleConversation();

    Conversation getLatestUserBoxConversation();

    List<String> getLeakConvIdList(List<String> list);

    List<Conversation> getMuteConversations(long j, long j2, int i);

    List<Conversation> getNewestConversationByLabels(List<String> list, int i);

    StrangerBox getStrangerBox(int i);

    List<Conversation> getStrangerBoxNormalConversations(int i, long j);

    List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3);

    Map<String, Pair<Long, Integer>> getTopConversation(int i);

    List<String> getUnreadThreadRootMsgUuidList(long j);

    List getUserBoxConversation(int i, long j);

    boolean hasLocalConversation(String str);

    boolean insertConversation(Conversation conversation);

    boolean insertOrUpdateConversation(Conversation conversation);

    List<Conversation> l1();

    boolean leaveConversation(String str);

    boolean markDeleteConversation(String str);

    boolean markSoftDeleteConversation(Conversation conversation);

    void markStrangerRead(int i);

    long mayTrimStranger();

    boolean moveOutConversationFromStrangerBox(String str, int i);

    int o(List<String> list, boolean z);

    boolean regulateSortOrder(Conversation conversation);

    boolean removeAllTargetLocalExt(List<String> list);

    void s(List<? extends Conversation> list);

    List<Long> s2(int i);

    boolean setConversationDisplayed(String str, int i);

    boolean setConversationHasMore(String str, boolean z);

    boolean setConversationTime(String str, long j);

    boolean softDeleteConversation(String str);

    boolean updateConversation(Conversation conversation);

    boolean updateConversation(Conversation conversation, boolean z);

    boolean updateConversation(List<? extends Conversation> list);

    void updateConversationBizUnreadCount(String str, long j);

    void updateConversationLastHintMsgUuid(String str, String str2);

    void updateConversationLastShowMsgUuid(Conversation conversation, Message message);

    boolean updateConversationLocalExt(Conversation conversation);

    boolean updateConversationMinIndex(String str, long j, long j2);

    boolean updateConversationMinIndexAndLocalExt(Conversation conversation);

    boolean updateConversationRead(Conversation conversation);

    boolean updateConversationSortOrder();

    boolean updateConversationSortOrder(Conversation conversation);

    boolean updateConversationSortOrder(String str, long j);

    boolean updateConversationTicket(String str, String str2);

    boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3);

    boolean updateDraft(String str, String str2, long j);

    boolean updateLastMsgToConversation(Message message);

    boolean updateLocalExt(String str, Map<String, String> map);

    boolean updateSubConversationShortId(String str, long j);
}
