package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.core.async.PreloadTrigger;
import com.ss.ugc.android.cachalot.core.async.PreloadTriggerSource;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;

/* renamed from: X.0Ywa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C894690Ywa extends C891550YrW implements PreloadTriggerSource {
    public PreloadTrigger LJ;
    public boolean LJFF = true;
    public boolean LJI;
    public boolean LJII;

    @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final PreloadTriggerSource getPreloadTrigger() {
        return this;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.PreloadTriggerSource
    public final void subscribe(PreloadTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LJ = trigger;
    }

    @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final IntProgression LIZLLL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!this.LJII) {
            return super.LIZLLL(recyclerView);
        }
        if (this.LJFF) {
            return super.LIZLLL(recyclerView);
        }
        return null;
    }

    @Override // X.C891550YrW, X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final IntProgression LJFF(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!this.LJI) {
            return super.LJFF(recyclerView);
        }
        if (this.LJFF) {
            return super.LJFF(recyclerView);
        }
        return null;
    }

    @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final Queue<Integer> onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.LJFF) {
            return super.onScrollStateChanged(recyclerView, i);
        }
        this.LIZLLL = i;
        return null;
    }
}
