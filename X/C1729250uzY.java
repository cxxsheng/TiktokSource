package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.UpdateInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729250uzY implements ScanStrategy {
    public final RecyclerView.Adapter<?> LIZ;
    public final int LIZIZ;

    public C1729250uzY(int i, RecyclerView.Adapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = adapter;
        this.LIZIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy
    public final Pair<Integer, Integer> LIZIZ(int i, int i2, UpdateInfo updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        if (this.LIZ.getItemCount() == 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(Math.max(i - 15, 0)), Integer.valueOf(Math.min(i2 + 15, this.LIZ.getItemCount() - 1)));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScanStrategy
    public final Pair<Integer, Integer> LIZ(int i, int i2, ScanStrategy.ScanOrientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        if (this.LIZ.getItemCount() == 0) {
            return null;
        }
        if (orientation == ScanStrategy.ScanOrientation.UP) {
            return TuplesKt.to(Integer.valueOf(Math.max(0, i - this.LIZIZ)), Integer.valueOf(i));
        }
        return TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(Math.min(i2 + this.LIZIZ, this.LIZ.getItemCount() - 1)));
    }
}
