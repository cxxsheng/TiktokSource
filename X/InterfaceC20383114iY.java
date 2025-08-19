package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.14iY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20383114iY {
    boolean B(String str, String str2);

    List<String> LJI(String str, long j, long j2, int[] iArr);

    List<Long> LJIIIIZZ(String str);

    long LJIILLIIL(String str);

    int LJIL(long j, String str);

    List LJJIIZI(long j, int i, String str, int[] iArr);

    boolean LJJIJL(String str, String str2);

    boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam);

    boolean LJJJI(int i, long j, String str);

    boolean LJJJZ(long j, String str);

    Message LJJZZI(long j, String str);

    Message LJLI(long j, String str);

    List<Message> LLFF(String str, List<String> list);

    Message LLIIIJ(String str, String str2, DbQueryMessageParam dbQueryMessageParam);

    List<Message> LLJ(int i, String str);

    Message LLLII(String str, String str2);

    Message LLLIIIIL(String str, String str2);

    List<Message> LLLILZJ(String str, List<Long> list);

    boolean LLLZLL(String str, List<String> list);

    boolean Q(long j, String str);

    Message T2(String str);

    boolean X1(long j, String str, String str2);

    Pair<Integer, Range> b2(long j, long j2, long j3);

    void checkMissedMsgIndexV2List(String str, List<Long> list);

    int computeMsgCount(String str, long j, long j2);

    boolean forceDeleteMsgByMinIndex(String str, long j);

    int getAllMsgCount();

    List<Message> getCheckMsgListByIndexV2Range(String str, Range range);

    List<Message> getConMessagesDesc(String str, int i);

    List<Message> getConversationAllMessage(String str);

    long getFirstShowMsgIndex(String str);

    long getIndexByIndexV2(String str, long j);

    List<Long> getIndexV2ListByRange(String str, Range range);

    Message getLastHintMessage(String str);

    long getLastMsgIndex(String str);

    Message getLastMsgInfo(String str);

    long getLastMsgOrderIndex(String str);

    Message getLastSendMsg(String str, long j);

    Message getLastShowMsg(String str);

    long getLastShowMsgIndex(String str);

    Message getLastShowMsgOpt(Conversation conversation);

    long getLegalOldestIndex(String str);

    long getLegalOldestIndexByMinOrder(String str, long j);

    long getLegalOldestOrderIndex(String str);

    long getMaxIndexV1(String str);

    long getMaxIndexV2(String str);

    long getMaxMsgCreatedTime(String str);

    long getMaxOrderIndex(String str, long j);

    long getMinContinueMsgIndex(String str);

    long getMinIndexV1(String str);

    long getMinIndexV2(String str);

    Message getMsgByIndex(String str, long j);

    List<Message> getMsgByServerIdList(List<Long> list);

    long getOrderIndex(String str, long j);

    long getOrderIndexByIndexV2(String str, Range range, boolean z);

    List<String> getSendingUuidList();

    Message getTargetMsgByIndex(String str, long j);

    Message getTargetMsgByOrderIndex(String str, long j);

    boolean hasMsgByConversation(String str);

    boolean hasMsgWhenOrderLessMinIndex(String str, long j);

    List<Message> initMessageList(String str, int i);

    boolean insertMessage(Message message);

    boolean m0(String str, String str2, Map<String, String> map);

    void makeB2cInfoMsg(Conversation conversation);

    void makeUnreadGroupOwnerMsg(Conversation conversation);

    boolean markLocalMsgRead(String str, long j);

    boolean markLocalMsgRead(String str, long j, long j2);

    boolean markLocalMsgRead(List<String> list);

    boolean markUnSendFail();

    boolean markUnSendFail(long j);

    List<Long> n0(String str, List<String> list);

    List<Message> queryNewerMessageList(String str, long j, long j2);

    List<Message> queryNewerMessageList(String str, long j, long j2, int i);

    List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z);

    List<Message> queryOlderMessageList(String str, long j, long j2, int i);

    List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr);

    List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr);

    List<Message> queryTargetMessageList(String str, long j, int i);

    List<Message> queryTargetMessageList(String str, long j, Range range, int i);

    boolean t1(String str, String str2);

    List<String> t2(String str);

    boolean updateMessage(Message message);

    boolean updateMessage(Message message, boolean z, boolean z2);

    boolean updateMessageLocalExt(String str, Map<String, String> map);

    boolean updateTableFlag();

    Map<Integer, Long> y1();
}
