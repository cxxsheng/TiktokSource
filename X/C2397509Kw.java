package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.Direction;
import com.ss.android.ugc.aweme.lvideo.theater.block.HotBlock;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.PageCardManager;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.09Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2397509Kw extends BaseAdapter<C09L5> {
    public Pair<? extends RecyclerView.ViewHolder, ? extends List<Object>> A;
    public OScrollStateHelper B;
    public final C2397609Kx C;
    public final LifecycleOwner x;
    public final C2391109Ik y;
    public int z;

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLL(int i) {
        this.c = i;
        this.z = i;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(1, new C2204331B8y(), this.x);
        this.B = oScrollStateHelper;
        oScrollStateHelper.LIZJ(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        OScrollStateHelper oScrollStateHelper = this.B;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        this.B = null;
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

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof C09L0) {
            if (holder instanceof HotBlock) {
                for (OIDisplayListener oIDisplayListener : ((HotBlock) holder).l) {
                    OScrollStateHelper oScrollStateHelper = this.B;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJIILJJIL(oIDisplayListener);
                    }
                }
            }
            ((C09L0) holder).onDetached();
        }
        this.C.LIZJ(holder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i >= 0 && i <= this.mItems.size()) {
            C2391109Ik c2391109Ik = this.y;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C09L5 card = (C09L5) obj;
            c2391109Ik.getClass();
            Intrinsics.checkNotNullParameter(card, "card");
            Iterator<Map.Entry<Integer, C09L3>> it = c2391109Ik.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().LIZ(card)) {
                    return card.LIZIZ;
                }
            }
            return -1;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        DmtStatusView dmtStatusView;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNull(viewGroup);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
        boolean zLIZ = LVTheaterLargeFontAdaptationExp.LIZ();
        if (zLIZ) {
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewInflate).setTextSize(2, 13.0f);
        }
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        this.g = (TextView) viewInflate;
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate2;
        textView.setText("上拉加载更多");
        textView.setGravity(17);
        if (zLIZ) {
            textView.setTextSize(2, 14.0f);
        }
        int i = this.z;
        if (i != 0) {
            textView.setTextColor(i);
        }
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewGroup.getContext());
            builderCreateDefaultBuilder.setEmptyView(viewInflate);
            builderCreateDefaultBuilder.setErrorView(textView);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C09L0) {
            ((C09L0) holder).LLJILJIL();
            if (holder instanceof HotBlock) {
                for (OIDisplayListener oIDisplayListener : ((HotBlock) holder).l) {
                    OScrollStateHelper oScrollStateHelper = this.B;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJIIJJI(oIDisplayListener);
                    }
                }
                TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.09L2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        OScrollStateHelper oScrollStateHelper2 = this.a.B;
                        if (oScrollStateHelper2 != null) {
                            oScrollStateHelper2.LIZLLL(CardContextState.TriggerReason.INIT);
                        }
                    }
                });
            }
        }
        this.C.LIZIZ(holder);
    }

    public C2397509Kw(Fragment lifecycleOwner, C2391109Ik delegate) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.x = lifecycleOwner;
        this.y = delegate;
        this.C = new C2397609Kx();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        C09L3 c09l3;
        C09L0 c09l0CreateViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2391109Ik c2391109Ik = this.y;
        c2391109Ik.getClass();
        Map<Integer, C09L3> map = c2391109Ik.LIZ;
        if (map == null || (c09l3 = map.get(PageCardManager.LIZ.get(Integer.valueOf(i)))) == null || (c09l0CreateViewHolder = c09l3.createViewHolder(parent)) == null) {
            return new C09L0(new View(parent.getContext()));
        }
        return c09l0CreateViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iDp2px;
        int width;
        View view;
        if (viewHolder != null && viewHolder.itemView != null) {
            C09L5 c09l5 = (C09L5) this.mItems.get(i);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c09l5.getClass();
            float f = c09l5.LJIIIIZZ;
            int iDp2px2 = 0;
            if (f < 1.0f && f > 0.0f) {
                Object parent = itemView.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    width = view.getWidth();
                } else {
                    width = itemView.getWidth();
                }
                iDp2px = UnitUtils.dp2px((int) (width * c09l5.LJIIIIZZ));
            } else {
                if (c09l5.LJI > 0.0f) {
                    iDp2px = UnitUtils.dp2px((int) r1);
                } else {
                    iDp2px = 0;
                }
            }
            Intrinsics.checkNotNullExpressionValue(viewHolder.itemView, "itemView");
            if (c09l5.LJIIIZ > 0.0f) {
                iDp2px2 = UnitUtils.dp2px((int) (r1 * r6.getWidth()));
            } else {
                if (c09l5.LJII > 0.0f) {
                    iDp2px2 = UnitUtils.dp2px((int) r1);
                }
            }
            if (iDp2px > 0) {
                marginLayoutParams.width = iDp2px;
            }
            if (iDp2px2 > 0) {
                marginLayoutParams.height = iDp2px2;
            }
            marginLayoutParams.leftMargin = c09l5.LIZ(Direction.LEFT);
            marginLayoutParams.topMargin = c09l5.LIZ(Direction.TOP);
            marginLayoutParams.rightMargin = c09l5.LIZ(Direction.RIGHT);
            marginLayoutParams.bottomMargin = c09l5.LIZ(Direction.BOTTOM);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, marginLayoutParams);
        }
        Pair<? extends RecyclerView.ViewHolder, ? extends List<Object>> pair = this.A;
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), viewHolder) && (viewHolder instanceof C09L0)) {
            C2391109Ik c2391109Ik = this.y;
            C09L0 holder = (C09L0) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C09L5 data = (C09L5) obj;
            List<Object> payloads = pair.getSecond();
            c2391109Ik.getClass();
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            if (payloads.isEmpty()) {
                C09L3 c09l3 = c2391109Ik.LIZ.get(Integer.valueOf(c2391109Ik.LIZ(data)));
                if (c09l3 != null) {
                    c09l3.LIZIZ(holder, data, i);
                    return;
                }
                return;
            }
            C09L3 c09l32 = c2391109Ik.LIZ.get(Integer.valueOf(c2391109Ik.LIZ(data)));
            if (c09l32 == null) {
                return;
            }
            c09l32.LIZIZ(holder, data, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.A = new Pair<>(holder, payloads);
        super.onBindViewHolder(holder, i, payloads);
    }
}
