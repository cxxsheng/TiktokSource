package X;

import com.bytedance.im.core.model.Message;
import java.util.List;

/* renamed from: X.14ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20384814ip {
    int LJIIL();

    boolean delete(String str, String str2);

    boolean deleteAll(String str);

    boolean deleteAll(List<String> list);

    List<Message> getUnreadSelfMentionedMsg(String str, long j);
}
