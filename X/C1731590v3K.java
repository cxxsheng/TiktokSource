package X;

import com.bytedance.im.core.model.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0v3K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731590v3K {
    public static void LIZ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                if (message != null && message.getIndex() == 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Message message2 = (Message) it.next();
                if (message2 != null) {
                    message2.setIndex(message2.getMsgId());
                }
            }
        }
    }
}
