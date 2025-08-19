package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter;
import com.ss.android.ugc.aweme.favorites.viewholder.MediaPlayletViewHolder;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16KU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16KU extends JediBaseSingleTypeAdapter<SeriesStructV2> {
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16KU(LifecycleOwner parent) {
        super(parent, (C1513105pO) null, 6);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MediaPlayletViewHolder(parent);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.z == 2 && (holder instanceof MediaPlayletViewHolder)) {
            ((MediaPlayletViewHolder) holder).a = 2;
        }
    }
}
