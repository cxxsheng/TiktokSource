package X;

import com.ss.android.ugc.aweme.player.sdk.balance.LimitedQueue;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548780LXl {
    public static InterfaceC199987136o LIZ;
    public static final LimitedQueue<C803102yA> LIZIZ;

    static {
        new HashMap();
        new LimitedQueue(10);
        LIZIZ = new LimitedQueue<>(10);
        new LimitedQueue(10);
    }

    public static int LIZ() {
        LimitedQueue<C803102yA> limitedQueue = LIZIZ;
        int size = limitedQueue.size();
        if (size == 0) {
            return -1;
        }
        Iterator<C803102yA> it = limitedQueue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().getClass();
        }
        return 0 / size;
    }
}
