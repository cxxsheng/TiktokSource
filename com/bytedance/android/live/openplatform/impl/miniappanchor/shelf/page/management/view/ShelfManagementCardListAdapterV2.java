package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view;

import X.C1303404wf;
import X.C1470590oGM;
import X.C1472130oIq;
import X.C1472240oJ1;
import X.C1621630sBy;
import X.C1752906my;
import X.C1EVN;
import X.C634170OnM;
import X.InterfaceC1472140oIr;
import X.InterfaceC1472150oIs;
import X.InterfaceC290340BJl;
import X.InterfaceC304980Bqf;
import Y.ACListenerS4S0201000_6;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductIntroductionLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductLabelLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductPriceView;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS60S0201000_6;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class ShelfManagementCardListAdapterV2 extends RecyclerView.Adapter<C1472130oIq> implements C1EVN {
    public final Activity a;
    public final boolean b;
    public InterfaceC1472150oIs c;
    public InterfaceC290340BJl d;
    public InterfaceC1472140oIr e;
    public OnItemClickListener f;
    public InterfaceC304980Bqf g;
    public List<C1472240oJ1> h;

    @Override // X.C1EVN
    public final boolean isDraggable() {
        return true;
    }

    @Override // X.C1EVN
    public final void LIZJ() {
        InterfaceC1472140oIr interfaceC1472140oIr = this.e;
        if (interfaceC1472140oIr != null) {
            interfaceC1472140oIr.LIZJ();
        }
    }

    @Override // X.C1EVN
    public final void LJ() {
        InterfaceC1472140oIr interfaceC1472140oIr = this.e;
        if (interfaceC1472140oIr != null) {
            interfaceC1472140oIr.LJ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    public interface OnItemClickListener {
        void LIZ(ShelfCardInfo shelfCardInfo, ClickPosition clickPosition, int i);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class ClickPosition {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ ClickPosition[] $VALUES;
            public static final ClickPosition Cover;
            public static final ClickPosition MORE;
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
                ClickPosition clickPosition3 = new ClickPosition("MORE", 2);
                MORE = clickPosition3;
                ClickPosition clickPosition4 = new ClickPosition("REVIEW_REJECTED", 3);
                REVIEW_REJECTED = clickPosition4;
                ClickPosition[] clickPositionArr = {clickPosition, clickPosition2, clickPosition3, clickPosition4};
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

    public ShelfManagementCardListAdapterV2(ShelfManagementActivityV2 activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = z;
        this.h = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f81, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1472130oIq(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C1EVN
    public final void LJIL(RecyclerView.ViewHolder source, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        int adapterPosition = source.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        Collections.swap(this.h, adapterPosition, adapterPosition2);
        notifyItemMoved(adapterPosition, adapterPosition2);
        InterfaceC1472140oIr interfaceC1472140oIr = this.e;
        if (interfaceC1472140oIr != null) {
            interfaceC1472140oIr.LIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        List<ProductLabelInfo> list;
        ProductPriceInfo productPriceInfo;
        List<ProductIntroductionInfo> list2;
        final C1472130oIq viewHolder2 = (C1472130oIq) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C1472240oJ1 shelfManagementCardInfo = this.h.get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(shelfManagementCardInfo, "shelfManagementCardInfo");
        viewHolder2.b.setChecked(shelfManagementCardInfo.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.b, new ACListenerS4S0201000_6(i, viewHolder2, viewHolder2.n, 1));
        C1303404wf.LIZ(viewHolder2.a, new ALambdaS60S0201000_6(viewHolder2, viewHolder2.n, i, 3));
        viewHolder2.d.setText(String.valueOf(i + 1));
        ShelfCardInfo shelfCardInfo = shelfManagementCardInfo.LIZ;
        ImageLoader.LJIIJ(viewHolder2.c, shelfCardInfo.LJI());
        C1303404wf.LIZ(viewHolder2.c, new ALambdaS80S0201000_30(viewHolder2.n, shelfCardInfo, i, 4));
        C1303404wf.LIZ(viewHolder2.f, new ALambdaS80S0201000_30(viewHolder2.n, shelfCardInfo, i, 5));
        if (C1470590oGM.LIZ.getValue().LJIJ()) {
            viewHolder2.g.setVisibility(0);
            C1303404wf.LIZ(viewHolder2.g, new ALambdaS80S0201000_30(viewHolder2.n, shelfCardInfo, i, 6));
            TextView textView = viewHolder2.g;
            final ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2 = viewHolder2.n;
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0Bqe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV22 = this.a;
                    TextView textView2 = viewHolder2.g;
                    shelfManagementCardListAdapterV22.getClass();
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_SELLING_POINT_BUBBLE;
                    if (pluginProperty.LIZ().booleanValue()) {
                        C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                        LiveBubbleView.Builder builder = new LiveBubbleView.Builder(shelfManagementCardListAdapterV22.a);
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a916);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        builder.LJIIJ = strLJJIII;
                        LiveBubbleView liveBubbleView = new LiveBubbleView(builder);
                        liveBubbleView.LJII();
                        liveBubbleView.LJIIJ(textView2, 80, liveBubbleView.LJI(), (textView2.getMeasuredWidth() + ((UtilityKotlinExtentionsKt.LJIIJ(7) * 8) / 3)) - liveBubbleView.LJI());
                        InterfaceC304980Bqf interfaceC304980Bqf = shelfManagementCardListAdapterV22.g;
                        if (interfaceC304980Bqf != null) {
                            interfaceC304980Bqf.LIZ();
                        }
                    }
                }
            });
        } else {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08695a);
            drawableLJIIJJI.setBounds(0, 0, (int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 8.0f), (int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 8.0f));
            viewHolder2.h.setVisibility(0);
            viewHolder2.h.setCompoundDrawables(null, null, drawableLJIIJJI, null);
            C1303404wf.LIZ(viewHolder2.h, new ALambdaS80S0201000_30(viewHolder2.n, shelfCardInfo, i, 7));
        }
        if (viewHolder2.n.b && shelfCardInfo.getStatus() == 1) {
            viewHolder2.e.setVisibility(0);
        } else {
            viewHolder2.e.setVisibility(8);
        }
        boolean zLIZJ = shelfCardInfo.LIZJ(true);
        if (zLIZJ) {
            viewHolder2.j.setVisibility(0);
            viewHolder2.j.setText(shelfCardInfo.LIZIZ());
        } else {
            viewHolder2.j.setVisibility(8);
        }
        if (viewHolder2.n.b) {
            if (shelfCardInfo.LJJJIL(-1)) {
                viewHolder2.i.setVisibility(0);
                viewHolder2.i.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a88d));
                viewHolder2.i.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620dc));
                viewHolder2.i.setBackgroundResource(R.drawable.__res_0x7f086fbc);
                viewHolder2.i.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fbd), (Drawable) null);
                viewHolder2.i.setCompoundDrawablePadding((int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 2.0f));
                C1303404wf.LIZ(viewHolder2.i, new ALambdaS80S0201000_30(viewHolder2.n, shelfCardInfo, i, 8));
            } else if (shelfCardInfo.LJJJJ(-1)) {
                viewHolder2.i.setVisibility(0);
                viewHolder2.i.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a88e));
                viewHolder2.i.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620db));
                viewHolder2.i.setBackgroundResource(R.drawable.__res_0x7f086fbe);
                viewHolder2.i.setCompoundDrawables(null, null, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fbd), null);
                viewHolder2.i.setCompoundDrawablePadding((int) C1752906my.LIZ(viewHolder2.itemView.getContext(), 2.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.i, null);
            } else {
                viewHolder2.i.setVisibility(8);
            }
        } else {
            viewHolder2.i.setVisibility(8);
        }
        viewHolder2.f.setText(shelfCardInfo.LJII(null));
        ProductInfo productInfo = shelfCardInfo.getProductInfo();
        C634170OnM c634170OnM = C634170OnM.LIZ;
        if (c634170OnM.LJII() && productInfo != null) {
            viewHolder2.h.setVisibility(8);
            if (c634170OnM.LJIIIIZZ() && (list2 = productInfo.d) != null && !list2.isEmpty()) {
                CommonProductIntroductionLayout commonProductIntroductionLayout = viewHolder2.k;
                List<ProductIntroductionInfo> list3 = productInfo.d;
                Intrinsics.checkNotNull(list3);
                commonProductIntroductionLayout.LJIJJLI(c634170OnM.LJIIJ(list3));
                viewHolder2.k.setVisibility(0);
                z = true;
            } else {
                viewHolder2.k.setVisibility(8);
                z = false;
            }
            if ((!zLIZJ || !z) && c634170OnM.LJIIIZ() && (list = productInfo.e) != null && !list.isEmpty()) {
                CommonProductLabelLayout commonProductLabelLayout = viewHolder2.l;
                List<ProductLabelInfo> list4 = productInfo.e;
                Intrinsics.checkNotNull(list4);
                commonProductLabelLayout.LJIJJLI(c634170OnM.LJIIJJI(list4));
                viewHolder2.l.setVisibility(0);
            } else {
                viewHolder2.l.setVisibility(8);
            }
            if (c634170OnM.LJ() && (productPriceInfo = productInfo.f) != null) {
                CommonProductPriceView commonProductPriceView = viewHolder2.f3387m;
                Intrinsics.checkNotNull(productPriceInfo);
                commonProductPriceView.LIZIZ(productPriceInfo);
                viewHolder2.f3387m.setVisibility(0);
                return;
            }
            viewHolder2.f3387m.setVisibility(8);
            return;
        }
        viewHolder2.k.setVisibility(8);
        viewHolder2.l.setVisibility(8);
        viewHolder2.f3387m.setVisibility(8);
    }
}
