package X;

import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import java.util.List;

/* renamed from: X.0v3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1731890v3o {
    List<Message> LJII();

    List<Message> LJIJJ();

    void LLF(IMessageObserver iMessageObserver);

    List<Message> LLJILLL(long j);

    void LLJJ(int i);

    void LLLLZIL(int i);

    List<String> h2(long j);

    void loadNewerMessageList();

    void loadOlderMessageList();

    void unregister();
}
