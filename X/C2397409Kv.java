package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.block.HotBlock;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.PreviewLVideo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.09Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2397409Kv extends BaseAdapter<InterfaceC2383809Fp> {
    public OScrollStateHelper A;
    public final C2397609Kx B;
    public final LifecycleOwner x;
    public final InterfaceC2396409Kl y;
    public Pair<? extends RecyclerView.ViewHolder, ? extends List<Object>> z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(1, new C2204331B8y(), this.x);
        this.A = oScrollStateHelper;
        oScrollStateHelper.LIZJ(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        OScrollStateHelper oScrollStateHelper = this.A;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        this.A = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        C09L0 c09l0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof C09L0) && (c09l0 = (C09L0) holder) != null) {
            c09l0.onViewRecycled();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i >= 0 && i <= this.mItems.size()) {
            InterfaceC2396409Kl interfaceC2396409Kl = this.y;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return interfaceC2396409Kl.LIZLLL((InterfaceC2383809Fp) obj);
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C09L0) {
            if (holder instanceof HotBlock) {
                for (OIDisplayListener oIDisplayListener : ((HotBlock) holder).l) {
                    OScrollStateHelper oScrollStateHelper = this.A;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJIILJJIL(oIDisplayListener);
                    }
                }
            }
            ((C09L0) holder).onDetached();
        }
        this.B.LIZJ(holder);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C09L0) {
            ((C09L0) holder).LLJILJIL();
            if (holder instanceof HotBlock) {
                for (OIDisplayListener oIDisplayListener : ((HotBlock) holder).l) {
                    OScrollStateHelper oScrollStateHelper = this.A;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJIIJJI(oIDisplayListener);
                    }
                }
                TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.09L1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        OScrollStateHelper oScrollStateHelper2 = this.a.A;
                        if (oScrollStateHelper2 != null) {
                            oScrollStateHelper2.LIZLLL(CardContextState.TriggerReason.INIT);
                        }
                    }
                });
            }
        }
        this.B.LIZIZ(holder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.y.LIZ(i, parent);
    }

    public C2397409Kv(LifecycleOwner lifecycleOwner, InterfaceC2396409Kl delegate) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.x = lifecycleOwner;
        this.y = delegate;
        final int i = 0;
        new DiffUtil.Callback(i) { // from class: X.09HS
            public final List<InterfaceC2383809Fp> a;
            public final List<InterfaceC2383809Fp> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return ((ArrayList) this.b).size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return ((ArrayList) this.a).size();
            }

            {
                List items = CollectionsKt__CollectionsKt.emptyList();
                Intrinsics.checkNotNullParameter(items, "items");
                this.a = new ArrayList();
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(items);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i2, int i3) {
                return Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(this.a, i2), CollectionsKt___CollectionsKt.getOrNull(this.b, i3));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i2, int i3) {
                String strLJIJJLI;
                String aid;
                InterfaceC2383809Fp interfaceC2383809Fp = (InterfaceC2383809Fp) CollectionsKt___CollectionsKt.getOrNull(this.a, i2);
                InterfaceC2383809Fp interfaceC2383809Fp2 = (InterfaceC2383809Fp) CollectionsKt___CollectionsKt.getOrNull(this.b, i3);
                if (interfaceC2383809Fp == null || interfaceC2383809Fp2 == null || interfaceC2383809Fp.getClass() != interfaceC2383809Fp2.getClass()) {
                    return false;
                }
                if (interfaceC2383809Fp instanceof BlockBeanInfo) {
                    return Intrinsics.areEqual(((BlockBeanInfo) interfaceC2383809Fp).getBlockId(), ((BlockBeanInfo) interfaceC2383809Fp2).getBlockId());
                }
                String strLJIJJLI2 = null;
                if (interfaceC2383809Fp instanceof PreviewLVideo) {
                    Aweme awemeLIZ = ((PreviewLVideo) interfaceC2383809Fp).getPreviewInfo().LIZ();
                    if (awemeLIZ != null) {
                        aid = awemeLIZ.getAid();
                    } else {
                        aid = null;
                    }
                    Aweme awemeLIZ2 = ((PreviewLVideo) interfaceC2383809Fp2).getPreviewInfo().LIZ();
                    if (awemeLIZ2 != null) {
                        strLJIJJLI2 = awemeLIZ2.getAid();
                    }
                    return Intrinsics.areEqual(aid, strLJIJJLI2);
                }
                if (!(interfaceC2383809Fp instanceof C09I2)) {
                    if (interfaceC2383809Fp instanceof C2383509Fm) {
                        C2383509Fm c2383509Fm = (C2383509Fm) interfaceC2383809Fp;
                        C2383509Fm c2383509Fm2 = (C2383509Fm) interfaceC2383809Fp2;
                        if (c2383509Fm.a == c2383509Fm2.a) {
                            Lazy lazy = RecommendFeedAwemeModelKt.LIZ;
                            Aweme aweme = c2383509Fm.b;
                            if (aweme != null) {
                                strLJIJJLI = C1695730u7U.LJIJJLI(aweme);
                            } else {
                                strLJIJJLI = null;
                            }
                            Aweme aweme2 = c2383509Fm2.b;
                            if (aweme2 != null) {
                                strLJIJJLI2 = C1695730u7U.LJIJJLI(aweme2);
                            }
                            if (Intrinsics.areEqual(strLJIJJLI, strLJIJJLI2) && Intrinsics.areEqual(RecommendFeedAwemeModelKt.LIZ(c2383509Fm), RecommendFeedAwemeModelKt.LIZ(c2383509Fm2))) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }
        };
        this.B = new C2397609Kx();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Pair<? extends RecyclerView.ViewHolder, ? extends List<Object>> pair = this.z;
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), viewHolder) && (viewHolder instanceof C09L0)) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            this.y.LIZIZ((C09L0) viewHolder, (InterfaceC2383809Fp) obj, i, pair.getSecond());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.z = new Pair<>(holder, payloads);
        super.onBindViewHolder(holder, i, payloads);
    }
}
