package X;

import com.bytedance.im.core.model.ConversationSettingInfo;
import java.util.List;
import java.util.Map;

/* renamed from: X.14h4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20373914h4 {
    ConversationSettingInfo get(String str);

    Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list);

    boolean hasLocalMuteConversations();

    boolean insertOrUpdate(ConversationSettingInfo conversationSettingInfo);
}
