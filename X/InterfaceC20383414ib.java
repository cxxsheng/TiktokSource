package X;

import com.bytedance.im.core.model.Member;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.14ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20383414ib {
    Map<String, Map<String, Member>> LJIIIZ(Map<String, ? extends List<String>> map);

    void deleteClosedSubConvMembers();

    boolean deleteConversation(String str);

    int getConversationMemberCount(String str);

    List<Member> getGroupManagerList(String str);

    long getLargestOrder(String str);

    int getMemberCount();

    List<Long> getMemberIdList(String str);

    List<Member> getMemberList(String str);

    List<Member> getMemberList(String str, List<Long> list);

    Pair<HashMap<Long, Member>, List<Member>> getMemberMap(String str);

    List<Long> getNeedDeleteMemberList(List<Long> list, List<? extends Member> list2);

    boolean insertOrUpdateMember(String str, int i, List<? extends Member> list);

    boolean insertOrUpdateMember(String str, int i, List<? extends Member> list, Map<Long, ? extends Member> map);

    boolean insertOrUpdateMemberNoTrans(String str, int i, List<? extends Member> list);

    List<Member> queryGroupMembersByUid(List<String> list);

    Member queryMember(String str, String str2);

    int removeMember(String str, List<Long> list);

    int removeMemberNoTrans(String str, List<Long> list);
}
