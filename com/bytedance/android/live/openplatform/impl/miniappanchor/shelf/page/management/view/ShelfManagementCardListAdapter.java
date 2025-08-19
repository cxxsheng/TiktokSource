package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view;

import X.AbstractC1461890o2K;
import X.C08TS;
import X.C1461940o2P;
import X.C1469960oFL;
import X.C1470590oGM;
import X.C1472110oIo;
import X.C1621630sBy;
import X.C1752906my;
import X.C1EVN;
import X.C634170OnM;
import X.InterfaceC1472120oIp;
import X.InterfaceC549450La0;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS7S0201000_13;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductIntroductionLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductLabelLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductPriceView;
import com.ss.android.ugc.aweme.R;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShelfManagementCardListAdapter extends RecyclerView.Adapter<C1472110oIo> implements C1EVN {
    public final boolean a;
    public C08TS b;
    public InterfaceC549450La0 c;
    public InterfaceC1472120oIp d;
    public OnItemClickListener e;
    public boolean f;
    public boolean g;
    public List<ShelfCardInfo> h = CollectionsKt__CollectionsKt.emptyList();
    public Boolean[] i = new Boolean[0];

    @Override // X.C1EVN
    public final void LIZJ() {
        InterfaceC1472120oIp interfaceC1472120oIp = this.d;
        if (interfaceC1472120oIp != null) {
            interfaceC1472120oIp.LIZJ();
        }
    }

    @Override // X.C1EVN
    public final void LJ() {
        InterfaceC1472120oIp interfaceC1472120oIp = this.d;
        if (interfaceC1472120oIp != null) {
            interfaceC1472120oIp.LJ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    @Override // X.C1EVN
    public final boolean isDraggable() {
        return !this.f;
    }

    /* loaded from: classes45.dex */
    public interface OnItemClickListener {
        void LIZ(ShelfCardInfo shelfCardInfo, ClickPosition clickPosition);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ClickPosition {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ClickPosition[] $VALUES;
            public static final ClickPosition Cover;
            public static final ClickPosition REVIEW_REJECTED;
            public static final ClickPosition Title;

            public static EnumEntries<ClickPosition> getEntries() {
                return $ENTRIES;
            }

            public static ClickPosition[] values() {
                return (ClickPosition[]) $VALUES.clone();
            }

            static {
                ClickPosition clickPosition = new ClickPosition("Cover", 0);
                Cover = clickPosition;
                ClickPosition clickPosition2 = new ClickPosition("Title", 1);
                Title = clickPosition2;
                ClickPosition clickPosition3 = new ClickPosition("REVIEW_REJECTED", 2);
                REVIEW_REJECTED = clickPosition3;
                ClickPosition[] clickPositionArr = {clickPosition, clickPosition2, clickPosition3};
                $VALUES = clickPositionArr;
                $ENTRIES = EnumEntriesKt.enumEntries(clickPositionArr);
            }

            public static ClickPosition valueOf(String str) {
                return (ClickPosition) Enum.valueOf(ClickPosition.class, str);
            }

            public ClickPosition(String str, int i) {
            }
        }
    }

    public ShelfManagementCardListAdapter(boolean z) {
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f80, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1472110oIo(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C1EVN
    public final void LJIL(RecyclerView.ViewHolder source, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        int adapterPosition = source.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        if (adapterPosition < this.h.size() && adapterPosition2 < this.h.size()) {
            Collections.swap(this.h, adapterPosition, adapterPosition2);
            notifyItemMoved(adapterPosition, adapterPosition2);
            notifyItemRangeChanged(Math.min(adapterPosition, adapterPosition2), Math.abs(adapterPosition - adapterPosition2) + 1);
            InterfaceC1472120oIp interfaceC1472120oIp = this.d;
            if (interfaceC1472120oIp != null) {
                interfaceC1472120oIp.LIZ();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Pair pair;
        ProductPriceInfo productPriceInfo;
        List<ProductLabelInfo> list;
        List<ProductIntroductionInfo> list2;
        C1472110oIo viewHolder2 = (C1472110oIo) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        ShelfCardInfo shelfCardInfo = this.h.get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
        viewHolder2.a.setChecked(viewHolder2.l.i[i].booleanValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.a, new ACListenerS7S0201000_13(viewHolder2, viewHolder2.l, i, 0));
        viewHolder2.c.setText(String.valueOf(i + 1));
        ImageLoader.LJIIJ(viewHolder2.b, shelfCardInfo.LJI());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.b, new ACListenerS18S0200000_4(viewHolder2.l, shelfCardInfo, 18));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.d, new ACListenerS18S0200000_4(viewHolder2.l, shelfCardInfo, 19));
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08695a);
        drawableLJIIJJI.setBounds(0, 0, (int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 8.0f), (int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 8.0f));
        viewHolder2.e.setCompoundDrawables(null, null, drawableLJIIJJI, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.e, new ACListenerS18S0200000_4(viewHolder2.l, shelfCardInfo, 20));
        if (viewHolder2.l.f) {
            viewHolder2.a.setVisibility(0);
            viewHolder2.h.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = viewHolder2.b.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UtilityKotlinExtentionsKt.LJIIJ(12);
        } else {
            viewHolder2.a.setVisibility(8);
            viewHolder2.a.setChecked(false);
            viewHolder2.h.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = viewHolder2.b.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
        }
        ShelfManagementCardListAdapter shelfManagementCardListAdapter = viewHolder2.l;
        if (!shelfManagementCardListAdapter.g && !shelfManagementCardListAdapter.f) {
            viewHolder2.e.setVisibility(0);
            viewHolder2.b.setEnabled(true);
            viewHolder2.d.setEnabled(true);
        } else {
            viewHolder2.e.setVisibility(8);
            viewHolder2.b.setEnabled(false);
            viewHolder2.d.setEnabled(false);
        }
        if (viewHolder2.l.a && shelfCardInfo.getStatus() == 1) {
            viewHolder2.f.setVisibility(0);
        } else {
            viewHolder2.f.setVisibility(8);
        }
        if (viewHolder2.l.a) {
            if (shelfCardInfo.LJJJIL(-1)) {
                viewHolder2.g.setVisibility(0);
                viewHolder2.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a88d));
                viewHolder2.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620dc));
                viewHolder2.g.setBackgroundResource(R.drawable.__res_0x7f086fbc);
                viewHolder2.g.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fbd), (Drawable) null);
                viewHolder2.g.setCompoundDrawablePadding((int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 2.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.g, new ACListenerS18S0200000_4(viewHolder2.l, shelfCardInfo, 21));
            } else if (shelfCardInfo.LJJJJ(-1)) {
                viewHolder2.g.setVisibility(0);
                viewHolder2.g.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a88e));
                viewHolder2.g.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620db));
                viewHolder2.g.setBackgroundResource(R.drawable.__res_0x7f086fbe);
                viewHolder2.g.setCompoundDrawables(null, null, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fbd), null);
                viewHolder2.g.setCompoundDrawablePadding((int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 2.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.g, null);
            } else {
                viewHolder2.g.setVisibility(8);
            }
        } else {
            viewHolder2.g.setVisibility(8);
        }
        viewHolder2.d.setText(shelfCardInfo.LJII(null));
        ProductInfo productInfo = shelfCardInfo.getProductInfo();
        C634170OnM c634170OnM = C634170OnM.LIZ;
        if (c634170OnM.LJII() && productInfo != null) {
            viewHolder2.e.setVisibility(8);
            if (c634170OnM.LJIIIIZZ() && (list2 = productInfo.d) != null && !list2.isEmpty()) {
                CommonProductIntroductionLayout commonProductIntroductionLayout = viewHolder2.i;
                List<ProductIntroductionInfo> list3 = productInfo.d;
                Intrinsics.checkNotNull(list3);
                commonProductIntroductionLayout.LJIJJLI(c634170OnM.LJIIJ(list3));
                viewHolder2.i.setVisibility(0);
            } else {
                viewHolder2.i.setVisibility(8);
            }
            if (c634170OnM.LJIIIZ() && (list = productInfo.e) != null && !list.isEmpty()) {
                CommonProductLabelLayout commonProductLabelLayout = viewHolder2.j;
                List<ProductLabelInfo> list4 = productInfo.e;
                Intrinsics.checkNotNull(list4);
                commonProductLabelLayout.LJIJJLI(c634170OnM.LJIIJJI(list4));
                viewHolder2.j.setVisibility(0);
            } else {
                viewHolder2.j.setVisibility(8);
            }
            if (c634170OnM.LJ() && (productPriceInfo = productInfo.f) != null) {
                CommonProductPriceView commonProductPriceView = viewHolder2.k;
                Intrinsics.checkNotNull(productPriceInfo);
                commonProductPriceView.LIZIZ(productPriceInfo);
                viewHolder2.k.setVisibility(0);
            } else {
                viewHolder2.k.setVisibility(8);
            }
        } else {
            viewHolder2.i.setVisibility(8);
            viewHolder2.j.setVisibility(8);
            viewHolder2.k.setVisibility(8);
        }
        int iLJIILL = C1470590oGM.LIZ.getValue().LJIILL();
        if (iLJIILL != 1) {
            if (iLJIILL != 2) {
                pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)));
            } else {
                AbstractC1461890o2K.d.getClass();
                if (C1469960oFL.LIZLLL(C1461940o2P.LIZIZ())) {
                    pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)));
                } else {
                    pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(87)));
                }
            }
        } else {
            pair = TuplesKt.to(Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(116)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        HSImageView hSImageView = viewHolder2.b;
        ViewGroup.LayoutParams layoutParams3 = hSImageView.getLayoutParams();
        layoutParams3.width = iIntValue;
        layoutParams3.height = iIntValue2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams3);
    }
}
