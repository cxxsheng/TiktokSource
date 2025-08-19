package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847790y4k {
    public static C1843820xyL LIZ(DiffUtil.ItemCallback itemCallback) {
        Intrinsics.checkNotNullParameter(itemCallback, "<this>");
        C1847780y4j c1847780y4j = new C1847780y4j(itemCallback);
        if (c1847780y4j.LIZIZ == null) {
            synchronized (C1847780y4j.LIZJ) {
                if (C1847780y4j.LIZLLL == null) {
                    ImThreadManager imThreadManager = ImThreadManager.LIZ;
                    C1847780y4j.LIZLLL = new ImThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory(), ImThreadManager.LIZIZ);
                }
            }
            c1847780y4j.LIZIZ = C1847780y4j.LIZLLL;
        }
        DiffUtil.ItemCallback<T> itemCallback2 = c1847780y4j.LIZ;
        Executor executor = c1847780y4j.LIZIZ;
        Intrinsics.checkNotNull(executor);
        return new C1843820xyL(itemCallback2, executor, null);
    }
}
