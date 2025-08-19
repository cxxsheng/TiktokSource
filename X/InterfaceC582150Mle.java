package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import java.util.List;

/* renamed from: X.0Mle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC582150Mle {
    int LIZIZ();

    boolean insertOrUpdate(ShareMergeMsgDbModel shareMergeMsgDbModel);

    List<ShareMergeMsgDbModel> query(String str, List<Long> list);

    boolean updateMsg(Message message);
}
