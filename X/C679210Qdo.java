package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.task.PreloadMediaDataTask;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679210Qdo extends BaseDataSubscriber<Void> {
    public final int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final /* synthetic */ PreloadMediaDataTask LIZLLL;

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<Void> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        int i = this.LIZJ + 1;
        this.LIZJ = i;
        if (this.LIZIZ + i == this.LIZ) {
            CreativeMonitorExperiment.LJII("album_bitmap_preload_success", new ALambdaS489S0200000_16(this.LIZLLL, this, 263));
        }
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onNewResultImpl(DataSource<Void> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        int i = this.LIZIZ + 1;
        this.LIZIZ = i;
        if (i + this.LIZJ == this.LIZ) {
            CreativeMonitorExperiment.LJII("album_bitmap_preload_success", new ALambdaS489S0200000_16(this.LIZLLL, this, 263));
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(" prefetched success, cost time ");
        sb.append(System.currentTimeMillis() - this.LIZLLL.n);
        sb.append(", cache size = ");
        sb.append(this.LIZLLL.LIZJ());
        sb.append(", count ");
        this.LIZLLL.getClass();
        sb.append(PreloadMediaDataTask.LIZIZ());
        sb.append(", free ");
        sb.append(this.LIZLLL.LIZ());
        C1G59.LIZLLL(c418110GKw, "AlbumPrefetch", StringBuilderCache.release(sb));
    }

    public C679210Qdo(PreloadMediaDataTask preloadMediaDataTask, FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = preloadMediaDataTask;
        this.LIZ = i;
    }
}
