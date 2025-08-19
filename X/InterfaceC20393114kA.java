package X;

import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.List;
import java.util.Map;

/* renamed from: X.14kA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20393114kA {
    boolean LJJJJJL(String str, ConversationCoreInfo conversationCoreInfo);

    boolean delete(String str);

    ConversationCoreInfo get(String str);

    String getConsultConversationId(String str);

    Map<String, ConversationCoreInfo> getCoreInfoMap(List<String> list);

    boolean insertOrUpdate(ConversationCoreInfo conversationCoreInfo);

    void updateCreatorUid();

    boolean updateName(String str, String str2);
}
