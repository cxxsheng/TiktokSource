package X;

import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.1FB7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FB7 {
    public final C1FBF LIZ;
    public final ConcurrentLinkedQueue<MallBubbleMessage> LIZIZ = new ConcurrentLinkedQueue<>();

    public C1FB7(C1FBF c1fbf) {
        this.LIZ = c1fbf;
    }

    public final void LIZ(MallBubbleMessage mallBubbleMessage) {
        ConcurrentLinkedQueue<MallBubbleMessage> concurrentLinkedQueue = this.LIZIZ;
        if (concurrentLinkedQueue != null) {
            Iterator<MallBubbleMessage> it = concurrentLinkedQueue.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MallBubbleMessage next = it.next();
                if (next.getMsgType() == mallBubbleMessage.getMsgType() && next.getMsgSubType() == mallBubbleMessage.getMsgSubType()) {
                    this.LIZIZ.remove(next);
                    break;
                }
            }
        }
        this.LIZIZ.offer(mallBubbleMessage);
        C1FBF c1fbf = this.LIZ;
        if (c1fbf != null) {
            c1fbf.LIZ();
        }
    }
}
