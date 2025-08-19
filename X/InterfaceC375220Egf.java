package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import java.util.List;

/* renamed from: X.0Egf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public interface InterfaceC375220Egf {
    void LJJIJL(String str, String str2);

    void W0(C1831390xeI c1831390xeI, int i, int i2);

    void getConversation(String str, IRequestListener<Conversation> iRequestListener);

    List<Message> getConversationAllMessage(String str);

    StringBuffer s1();
}
