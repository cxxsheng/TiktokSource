package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.07Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1916907Wa {
    public final int LIZ = -1;
    public final IInterceptor LIZIZ = null;

    public C1916907Wa(int i) {
    }

    public final List<IMessage> LIZ(List<? extends IMessage> list) {
        int size;
        if (list != null) {
            LinkedList linkedList = new LinkedList();
            for (IMessage iMessage : list) {
                IInterceptor iInterceptor = this.LIZIZ;
                if (iInterceptor == null || !iInterceptor.onMessage(iMessage)) {
                    linkedList.addLast(iMessage);
                }
            }
            if (this.LIZ > 0 && (size = linkedList.size() - this.LIZ) > 0) {
                int i = 0;
                do {
                    if (!linkedList.isEmpty()) {
                        linkedList.removeFirst();
                    }
                    i++;
                } while (i < size);
            }
            return linkedList;
        }
        return null;
    }
}
