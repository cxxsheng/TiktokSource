package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.livecommerce.playback.list.card.PlaybackPromotionListCardModule;
import com.bytedance.android.livesdk.livecommerce.playback.list.repository.PlaybackPromotionListDataSource;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0OGG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGG extends AbstractC598900NUf<C0OGW, RecyclerView.ViewHolder> {
    public static final C0OGI f = new DiffUtil.ItemCallback<C0OGW>() { // from class: X.0OGI
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(C0OGW oldItem, C0OGW newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(newItem, oldItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(C0OGW oldItem, C0OGW newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };
    public final Fragment c;
    public final C620420OEz d;
    public PlaybackPromotionListDataSource.LoadState e;

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = super.getItemCount();
        if (itemCount > 0) {
            return itemCount + 1;
        }
        return itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) throws JSONException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof C0OGH) {
            ((C0OGH) holder).a.unbind(PlaybackPromotionListCardModule.class);
        } else {
            if (!(holder instanceof C0OGF)) {
                return;
            }
            holder.getClass();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OGG(Fragment fragment, C620420OEz params) {
        super(f);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = fragment;
        this.d = params;
        this.e = PlaybackPromotionListDataSource.LoadState.SUCCESS;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            return new C0OGF(this, new LinearLayout(parent.getContext()));
        }
        QUIManager qUIManager = new QUIManager();
        qUIManager.setFragment(this.c);
        PlaybackPromotionListCardModule playbackPromotionListCardModule = new PlaybackPromotionListCardModule(this.d);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(playbackPromotionListCardModule, context);
        return new C0OGH(qUIManager, parent, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C0OGH) {
            ((C0OGH) holder).a.bind(PlaybackPromotionListCardModule.class, getItem(i));
            return;
        }
        if (!(holder instanceof C0OGF)) {
            return;
        }
        C0OGF c0ogf = (C0OGF) holder;
        int i2 = C0OGE.LIZ[c0ogf.c.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                c0ogf.a.setVisibility(8);
                c0ogf.b.setVisibility(8);
                return;
            } else {
                c0ogf.a.setVisibility(8);
                c0ogf.b.setVisibility(0);
                return;
            }
        }
        c0ogf.a.setVisibility(0);
        c0ogf.b.setVisibility(8);
    }
}
