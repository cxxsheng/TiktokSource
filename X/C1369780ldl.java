package X;

import android.animation.AnimatorSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.music.music.MusicItemViewHolder;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1369780ldl extends AbstractC2182261AMb implements C08NF {
    public static final /* synthetic */ int j = 0;
    public final List<? extends MusicModel> a;
    public final RecommendForChooseMusic b;
    public final C08NF c;
    public int d;
    public int e;
    public RecyclerView f;
    public final AnimatorSet g;
    public final Map<String, Boolean> h;
    public final Set<String> i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 2;
    }

    @Override // X.AbstractC2182261AMb
    public final int LLLLLIL() {
        return this.d - 1;
    }

    @Override // X.AbstractC2182261AMb
    public final int LLLLLILLIL() {
        return this.e - 1;
    }

    @Override // X.AbstractC2182261AMb
    public final void LLLLJI() {
        if (this.g.isRunning()) {
            this.g.cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends MusicModel> list = this.a;
        int size = 0;
        if (list != null && list.size() == 0) {
            return 9;
        }
        List<? extends MusicModel> list2 = this.a;
        if (list2 != null) {
            size = list2.size();
        }
        return size + 1;
    }

    @Override // X.AbstractC2182261AMb
    public final void LLLLL() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i = this.e;
        if (i < 1) {
            return;
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (viewHolderFindViewHolderForAdapterPosition instanceof MusicItemViewHolder) {
            MusicItemViewHolder musicItemViewHolder = (MusicItemViewHolder) viewHolderFindViewHolderForAdapterPosition;
            EffectResourceStickerView effectResourceStickerView = musicItemViewHolder.b;
            if (effectResourceStickerView != null) {
                C1369740ldh.LIZ(effectResourceStickerView, 1.0f);
            }
            EffectResourceStickerView effectResourceStickerView2 = musicItemViewHolder.b;
            if (effectResourceStickerView2 != null) {
                effectResourceStickerView2.LJIJ(false);
                return;
            }
            return;
        }
        notifyItemChanged(this.e);
    }

    @Override // X.AbstractC2182261AMb
    public final void LLLLLJLJLL(int i) {
        this.d = i + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        List<? extends MusicModel> list;
        MusicModel musicModel;
        String musicId;
        MusicModel musicModel2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof MusicItemViewHolder) {
            if (holder.getLayoutPosition() == this.d) {
                holder.getClass();
            }
            int adapterPosition = holder.getAdapterPosition() - 1;
            List<? extends MusicModel> list2 = this.a;
            if (list2 != null && !list2.isEmpty() && (list = this.a) != null && (musicModel = list.get(adapterPosition)) != null && (musicId = musicModel.getMusicId()) != null) {
                if (((LinkedHashMap) this.h).get(musicId) == null || Intrinsics.areEqual(((LinkedHashMap) this.h).get(musicId), Boolean.FALSE)) {
                    this.h.put(musicId, Boolean.TRUE);
                }
                if (!this.i.contains(musicId)) {
                    List<? extends MusicModel> list3 = this.a;
                    if (list3 != null && (musicModel2 = (MusicModel) CollectionsKt___CollectionsKt.getOrNull(list3, adapterPosition)) != null && musicModel2.getComeFromForMod() == 1) {
                        CreativeMonitorExperiment.LJII("jarvis_item_show", new ALambdaS913S0100000_29(musicModel2, 1126));
                    }
                    this.i.add(musicId);
                }
            }
        }
    }

    @Override // X.AbstractC2182261AMb
    public final void LLLLLL(int i, boolean z) {
        LLLLL();
        this.e = i + 1;
    }

    @Override // X.C08NF
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c.LIZ(i - 1, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MusicModel musicModel;
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof MusicItemViewHolder) {
            MusicItemViewHolder musicItemViewHolder = (MusicItemViewHolder) viewHolder;
            List<? extends MusicModel> list = this.a;
            if (list != null) {
                musicModel = (MusicModel) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
            } else {
                musicModel = null;
            }
            int i2 = this.d;
            boolean z2 = false;
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            int i3 = this.e;
            if (i2 != i3 && i3 == i) {
                z2 = true;
            }
            musicItemViewHolder.h2(musicModel, z, z2, this.b);
        }
    }

    @Override // X.AbstractC2182261AMb
    public final void LLLLLLJ(int i, boolean z) {
        boolean z2;
        EffectResourceStickerView effectResourceStickerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int itemCount = getItemCount();
        int i2 = this.d;
        if (1 <= i2 && i2 < itemCount) {
            z2 = true;
        } else {
            z2 = false;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
        if (z2) {
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof MusicItemViewHolder) {
                EffectResourceStickerView effectResourceStickerView2 = ((MusicItemViewHolder) viewHolderFindViewHolderForAdapterPosition).b;
                if (effectResourceStickerView2 != null) {
                    C1369740ldh.LJI(effectResourceStickerView2, false);
                }
            } else {
                notifyItemChanged(this.d);
            }
        }
        int i3 = i + 1;
        this.d = i3;
        if (i3 < getItemCount()) {
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2 != null) {
                viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(this.d);
            }
            if ((viewHolderFindViewHolderForAdapterPosition2 instanceof MusicItemViewHolder) && (effectResourceStickerView = ((MusicItemViewHolder) viewHolderFindViewHolderForAdapterPosition2).b) != null) {
                C1369740ldh.LJI(effectResourceStickerView, true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        char c;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i == 0) {
            c = 0;
        } else {
            c = 2;
        }
        if (c == 0) {
            int i2 = C1367390lZu.b;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d02ac, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1367390lZu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        }
        int i3 = MusicItemViewHolder.g;
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d02aa, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new MusicItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this);
    }

    public C1369780ldl(List list, RecommendForChooseMusic recommendForChooseMusic, C2182291AMe onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = list;
        this.b = recommendForChooseMusic;
        this.c = onItemClickListener;
        this.d = -1;
        this.e = -1;
        this.g = new AnimatorSet();
        new ArrayList();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashSet();
    }
}
