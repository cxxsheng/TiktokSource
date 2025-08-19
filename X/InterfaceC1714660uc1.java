package X;

import com.bytedance.im.core.model.Message;
import java.util.List;

/* renamed from: X.0uc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1714660uc1 {
    void newMessageArrive(List<Message> list, int i);

    void onDelMessage(Message message);

    void onLoadOlderMessage(List<Message> list);

    void onLoading();

    void onRecallMessage(Message message);

    void onSendMessage(Message message);

    void onSendMessageAsyncResp(Message message, boolean z);

    void onUpdateMessage(List<Message> list);

    void queryMessage(List<Message> list, String str);
}
