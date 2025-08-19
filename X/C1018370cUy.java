package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018370cUy extends C2Adapter {
    public final MLVideoChannelType d;
    public RecyclerView e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.e = recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018370cUy(C2203901B7h cardManager, MLVideoChannelType type) {
        super(cardManager);
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = type;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLJIL */
    public final C2ItemViewHolder onCreateViewHolder(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2ItemViewHolder c2ItemViewHolderLLLLLJIL = super.onCreateViewHolder(i, parent);
        if (c2ItemViewHolderLLLLLJIL.itemView.getParent() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ViewHolder views must not be attached when created. viewType=");
            sb.append(i);
            sb.append(", holder=");
            sb.append(c2ItemViewHolderLLLLLJIL);
            sb.append(", parent=");
            sb.append(c2ItemViewHolderLLLLLJIL.itemView.getParent());
            CrashlyticsWrapper.log(6, "PadLogger_PadC2Adapter", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PadC2Adapter: ViewHolder views must not be attached when created. viewType=");
            sb2.append(i);
            sb2.append(", holder=");
            sb2.append(c2ItemViewHolderLLLLLJIL);
            sb2.append(", parent=");
            sb2.append(c2ItemViewHolderLLLLLJIL.itemView.getParent());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
        }
        return c2ItemViewHolderLLLLLJIL;
    }
}
