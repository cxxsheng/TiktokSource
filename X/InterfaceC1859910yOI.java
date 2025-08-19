package X;

import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.model.csbbox.CSBConversationMeta;
import java.util.List;

/* renamed from: X.0yOI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1859910yOI {
    void D0(InterfaceC20442114s4 interfaceC20442114s4);

    CSBBox R2();

    void U(C1859830yOA c1859830yOA);

    void deleteCSBConversation(String str, long j);

    void markReadAllCSBConversation();

    void syncCSBConversations(List<CSBConversationMeta> list, int i);

    void u2();

    void updateCSBConversations(List<CSBConversationMeta> list);
}
