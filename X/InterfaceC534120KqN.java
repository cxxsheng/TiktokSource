package X;

import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import java.util.List;
import java.util.Map;

/* renamed from: X.0KqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC534120KqN extends IMessageObserver {
    void addObserver(InterfaceC534120KqN interfaceC534120KqN);

    void initMsgCallbackOnPush(String str, String str2, boolean z);

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    void onAddMessage(int i, Message message);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onClearMessage(String str, boolean z);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onDelMessage(Message message);

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onLoadNewer(List<Message> list, boolean z);

    void onLoadOlder(List<Message> list);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onLoadOlder(List<Message> list, boolean z);

    void onLoading();

    void onPreSendMessage(String str, List<C1733220v5x> list, boolean z, C1724660us9 c1724660us9);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onQueryMessage(List<Message> list, int i, String str);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onRecallMessage(Message message);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onRegisterStickObserver(List<Message> list);

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics);

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    void onSendMessageAsyncResp(Message message, boolean z);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg);

    @Override // com.bytedance.im.core.model.IMessageObserver
    void onUpdateMessage(List<Message> list, int i);

    void registerCallbackOnPush(String str, boolean z);

    void removeObserver(InterfaceC534120KqN interfaceC534120KqN);

    void unRegisterOnPush(String str, boolean z);
}
