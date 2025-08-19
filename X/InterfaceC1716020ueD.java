package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import java.util.List;

/* renamed from: X.0ueD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1716020ueD {
    void clear();

    InterfaceC534120KqN getComponentMessageObserver();

    void onInitMsgFromOutSidePush(boolean z);

    void refresh(List<Message> list, int i, String str);

    void refresh(List<Message> list, int i, String str, ReceiveMsgExtra receiveMsgExtra);

    void setLoadMoreMsgFrom(String str);
}
