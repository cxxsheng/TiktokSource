package X;

import com.bytedance.im.core.model.Message;
import java.util.List;

/* renamed from: X.14oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20420414oZ extends List<Message> {
    void addList(List<Message> list);

    void appendList(List<Message> list);

    boolean delete(Message message);

    void deleteExtra(int i);

    boolean insertOrUpdate(Message message);

    boolean update(Message message);

    void updateList(List<Message> list);

    boolean updateOrAddTop(Message message);
}
