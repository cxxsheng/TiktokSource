package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743610vMi {
    public final List<C785840UlP> LIZ = new CopyOnWriteArrayList();
    public Set<Integer> LIZIZ = new ConcurrentHashSet();
    public String LIZJ;
    public CountDownLatch LIZLLL;

    public final void LIZ(DownloadInfo downloadInfo, String str) {
        CountDownLatch countDownLatch = this.LIZLLL;
        if (countDownLatch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
            countDownLatch = null;
        }
        countDownLatch.countDown();
        if (downloadInfo != null) {
            this.LIZIZ.remove(Integer.valueOf(downloadInfo.getId()));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadInfo is Null when ");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("message", msg);
        C1866710yZG.LJFF("rd_cte_download_invalid_state_event", c1849320y7D.builder());
    }
}
