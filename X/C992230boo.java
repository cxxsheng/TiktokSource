package X;

import android.util.Range;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992230boo extends C2Adapter {
    public final Map<Integer, Integer> d;
    public NearbyPageType e;
    public Range<Long> f;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, X.C14CV, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        onViewAttachedToWindow((C2ItemViewHolder) viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        onViewDetachedFromWindow((C2ItemViewHolder) viewHolder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C992230boo(C2203901B7h cardManager) {
        super(cardManager);
        Intrinsics.checkNotNullParameter(cardManager, "cardManager");
        this.d = new LinkedHashMap();
        this.e = NearbyPageType.TAB_NEARBY;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    public final AbsCard LLLLL(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (num != null) {
            i = num.intValue();
        }
        return super.LLLLL(i);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLJLJLL */
    public final void onViewAttachedToWindow(C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof AbstractC988250biO) {
            ((AbstractC988250biO) holder).onViewAttachedToWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLL */
    public final void onViewDetachedFromWindow(C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof AbstractC988250biO) {
            ((AbstractC988250biO) holder).onViewDetachedFromWindow();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C2Model c2Model;
        int i2;
        int cardType;
        int i3;
        String schema;
        int cardType2;
        String schema2;
        List<C2Model> mDataList = this.b.LIZ.getMDataList();
        if (mDataList != null) {
            c2Model = (C2Model) CollectionsKt___CollectionsKt.getOrNull(mDataList, i);
        } else {
            c2Model = null;
        }
        int itemViewType = super.getItemViewType(i);
        if (c2Model instanceof NearbyC2CardData) {
            NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) c2Model;
            int iHashCode = 0;
            if (C984760bcl.LIZJ(nearbyC2CardData)) {
                NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard != null) {
                    cardType2 = nearbyC2DynamicCard.getCardType();
                } else {
                    cardType2 = 0;
                }
                i3 = cardType2 + itemViewType;
                NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard2 != null && (schema2 = nearbyC2DynamicCard2.getSchema()) != null) {
                    iHashCode = schema2.hashCode();
                }
            } else {
                if (C984760bcl.LIZIZ(nearbyC2CardData)) {
                    NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard();
                    if (nearbyC2DynamicCard3 != null) {
                        cardType = nearbyC2DynamicCard3.getCardType();
                    } else {
                        cardType = 0;
                    }
                    i3 = cardType + itemViewType;
                    NearbyC2DynamicCard nearbyC2DynamicCard4 = nearbyC2CardData.getNearbyC2DynamicCard();
                    if (nearbyC2DynamicCard4 != null && (schema = nearbyC2DynamicCard4.getSchema()) != null) {
                        iHashCode = schema.hashCode();
                    }
                }
                i2 = itemViewType;
            }
            i2 = i3 + iHashCode;
        } else {
            i2 = itemViewType;
        }
        this.d.put(Integer.valueOf(i2), Integer.valueOf(itemViewType));
        return i2;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((C2ItemViewHolder) viewHolder, i);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLJIL */
    public final C2ItemViewHolder onCreateViewHolder(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2ItemViewHolder c2ItemViewHolderOnCreateViewHolder = super.onCreateViewHolder(i, parent);
        this.f = new Range<>(Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()));
        return c2ItemViewHolderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014b A[PHI: r8
      0x014b: PHI (r8v2 int) = (r8v1 int), (r8v4 int) binds: [B:56:0x0148, B:43:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLIL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r13, int r14) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C992230boo.onBindViewHolder(com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, int):void");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    public final void LLLLJI(C2ItemViewHolder holder, int i, C2FeedPayloads c2FeedPayloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLJI(holder, i, c2FeedPayloads);
        if (c2FeedPayloads != null) {
            holder.bind();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((C2ItemViewHolder) viewHolder, i, list);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter
    /* renamed from: LLLLLILLIL */
    public final void onBindViewHolder(C2ItemViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((!payloads.isEmpty()) && (payloads.get(0) instanceof C992240bop)) {
            holder.i2();
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
