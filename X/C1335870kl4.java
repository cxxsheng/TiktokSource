package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335870kl4 extends DiffUtil.Callback {
    public final List<MusicDetail> a;
    public final List<MusicDetail> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1335870kl4(List<? extends MusicDetail> oldItems, List<? extends MusicDetail> newItems) {
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.a = oldItems;
        this.b = newItems;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        Long lValueOf;
        MDMusic mDMusicLJJLIIIJLJLI = this.a.get(i).LJJLIIIJLJLI();
        Long lValueOf2 = null;
        if (mDMusicLJJLIIIJLJLI != null) {
            lValueOf = Long.valueOf(mDMusicLJJLIIIJLJLI.getId());
        } else {
            lValueOf = null;
        }
        MDMusic mDMusicLJJLIIIJLJLI2 = this.b.get(i2).LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI2 != null) {
            lValueOf2 = Long.valueOf(mDMusicLJJLIIIJLJLI2.getId());
        }
        return Intrinsics.areEqual(lValueOf, lValueOf2);
    }
}
