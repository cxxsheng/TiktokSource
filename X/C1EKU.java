package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EKU, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EKU extends C1EKQ implements C1EKV {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EKU(BaseAdapter adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.e = adapter;
    }

    @Override // X.C1EKV
    public final String LJIIZILJ(int i) {
        Object obj = this.e;
        if (obj instanceof C1EKV) {
            return ((C1EKV) obj).LJIIZILJ(i);
        }
        return null;
    }

    @Override // X.C1EKV
    public final void LJJJLIIL(boolean z) {
        Object obj = this.e;
        if (obj instanceof C1EKV) {
            ((C1EKV) obj).LJJJLIIL(true);
        }
    }

    @Override // X.C1EKV
    public final void LJLIIL(boolean z) {
        Object obj = this.e;
        if (obj instanceof C1EKV) {
            ((C1EKV) obj).LJLIIL(z);
        }
    }

    @Override // X.C1EKV
    public final String LJLILLLLZI(int i) {
        Object obj = this.e;
        if (obj instanceof C1EKV) {
            return ((C1EKV) obj).LJLILLLLZI(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        this.e.onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        this.e.onViewRecycled(holder);
    }

    @Override // X.C1EKV
    public final String LJJ(FeedStructModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object obj = this.e;
        if (obj instanceof C1EKV) {
            return ((C1EKV) obj).LJJ(data);
        }
        return null;
    }
}
