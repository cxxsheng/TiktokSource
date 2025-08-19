package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheRequestShunt;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRequestTimeStage;
import com.ss.android.ugc.aweme.feed.cache.experiment.TimeStageConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheRequestShuntConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239920iGJ implements Runnable {
    public static final RunnableC1239920iGJ a = new RunnableC1239920iGJ();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1239930iGK c1239930iGK;
        boolean zIsSupportFrontFetch;
        Object next;
        if (FeedCacheRequestShuntConfig.LIZ()) {
            TransmitHandler transmitHandler = FeedCacheRequestShunt.LIZ;
            if (FeedCacheRequestTimeStage.LIZ()) {
                TimeStageConfig timeStageConfig = (TimeStageConfig) FeedCacheRequestTimeStage.LIZIZ.getValue();
                if (timeStageConfig != null) {
                    zIsSupportFrontFetch = timeStageConfig.isSupportFrontFetch();
                } else {
                    return;
                }
            } else {
                Calendar calendar = Calendar.getInstance();
                Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                List list = (List) FeedCacheRequestShunt.LIZJ.getValue();
                String string = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1239930iGK c1239930iGK2 = (C1239930iGK) next;
                            int i3 = c1239930iGK2.LIZ;
                            if (i >= i3 && (i != i3 || i2 >= c1239930iGK2.LIZIZ)) {
                                int i4 = c1239930iGK2.LIZJ;
                                if (i <= i4 && (i != i4 || i2 <= c1239930iGK2.LIZLLL)) {
                                    break;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c1239930iGK = (C1239930iGK) next;
                } else {
                    c1239930iGK = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isAllowFrontFetch: ");
                if (c1239930iGK != null) {
                    string = c1239930iGK.toString();
                }
                sb.append(string);
                StringBuilderCache.release(sb);
                if (c1239930iGK == null) {
                    return;
                } else {
                    zIsSupportFrontFetch = c1239930iGK.LJI;
                }
            }
            if (!zIsSupportFrontFetch) {
                return;
            }
        }
        FeedCacheLoader.LIZ.getClass();
        FeedCacheLoader.LJIILL();
    }
}
