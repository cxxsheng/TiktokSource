package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1042930d8a<T> extends BaseAdapter<T> {
    public final C1042940d8b x = new C1042940d8b();
    public final C1059660dZZ y;
    public final C1059690dZc z;

    public AbstractC1042930d8a() {
        C1059660dZZ c1059660dZZ = new C1059660dZZ();
        this.y = c1059660dZZ;
        this.z = new C1059690dZc(c1059660dZZ);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1042840d8R c1042840d8R = (C1042840d8R) this.x.LIZ(C1042840d8R.class);
        c1042840d8R.LIZIZ = recyclerView;
        this.y.LIZJ(c1042840d8R);
        this.x.LIZIZ(c1042840d8R);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        super.onBindFooterViewHolder(viewHolder);
        C1042860d8T c1042860d8T = (C1042860d8T) this.x.LIZ(C1042860d8T.class);
        c1042860d8T.LIZIZ = viewHolder;
        this.y.LIZJ(c1042860d8T);
        this.x.LIZIZ(c1042860d8T);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1042880d8V c1042880d8V = (C1042880d8V) this.x.LIZ(C1042880d8V.class);
        c1042880d8V.LIZIZ = recyclerView;
        this.y.LIZJ(c1042880d8V);
        this.x.LIZIZ(c1042880d8V);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        C1040850d5E c1040850d5E = (C1040850d5E) this.x.LIZ(C1040850d5E.class);
        c1040850d5E.LIZIZ = holder;
        this.y.LIZJ(c1040850d5E);
        this.x.LIZIZ(c1040850d5E);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        C1041750d6g c1041750d6g = (C1041750d6g) this.x.LIZ(C1041750d6g.class);
        c1041750d6g.LIZIZ = holder;
        this.y.LIZJ(c1041750d6g);
        this.x.LIZIZ(c1041750d6g);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        C1042910d8Y c1042910d8Y = (C1042910d8Y) this.x.LIZ(C1042910d8Y.class);
        c1042910d8Y.LIZIZ = viewGroup;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.y.LIZLLL(c1042910d8Y);
        this.y.LIZJ(c1042910d8Y);
        this.x.LIZIZ(c1042910d8Y);
        if (viewHolder == null) {
            Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
            return viewHolderOnCreateFooterViewHolder;
        }
        return viewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1041710d6c c1041710d6c = (C1041710d6c) this.x.LIZ(C1041710d6c.class);
        c1041710d6c.LIZIZ = viewHolder;
        c1041710d6c.LIZJ = i;
        this.y.LIZJ(c1041710d6c);
        this.x.LIZIZ(c1041710d6c);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        C1042900d8X c1042900d8X = (C1042900d8X) this.x.LIZ(C1042900d8X.class);
        c1042900d8X.LIZIZ = viewGroup;
        c1042900d8X.LIZJ = i;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.y.LIZLLL(c1042900d8X);
        this.x.LIZIZ(c1042900d8X);
        if (viewHolder != null) {
            return viewHolder;
        }
        throw new IllegalStateException("Adapter#onCreateViewHolder viewType no match consumer");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        C1040760d55 c1040760d55 = (C1040760d55) this.x.LIZ(C1040760d55.class);
        c1040760d55.LIZIZ = holder;
        c1040760d55.LIZJ = i;
        c1040760d55.LIZLLL = payloads;
        Boolean bool = (Boolean) this.y.LIZLLL(c1040760d55);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.x.LIZIZ(c1040760d55);
        if (!zBooleanValue) {
            onBindBasicViewHolder(holder, i);
        }
    }
}
