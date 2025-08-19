package X;

import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379940lu9 implements LoadMoreRecyclerViewAdapter.ILoadMore, InterfaceC1380260luf {
    public boolean a;
    public final /* synthetic */ InfoStickerListView b;

    public C1379940lu9(InfoStickerListView infoStickerListView) {
        this.b = infoStickerListView;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.LoadMoreRecyclerViewAdapter.ILoadMore
    public final void loadMore(boolean z) {
        if (!this.b.getHasMore() || this.a) {
            return;
        }
        this.a = true;
        this.b.getUiAction().LJ.invoke(this.b.getCategory(), Integer.valueOf(this.b.getCursor()), Integer.valueOf(this.b.getSortingPosition()), new ALambdaS860S0100000_29(this, 1104));
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Integer num = this.b.v;
        if (num != null && i == num.intValue()) {
            int position = this.b.getPosition() - 1;
            Function2<Integer, String, Unit> function2 = this.b.getUiAction().LJII;
            Integer numValueOf = Integer.valueOf(position);
            C1379050lsi category = this.b.getCategory();
            if (category == null || (str = category.LIZIZ) == null) {
                str = "表情";
            }
            function2.invoke(numValueOf, str);
        }
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        int itemCount;
        int iRoundToInt;
        int itemCount2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.b.v == null) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (layoutParams == null || (iRoundToInt = layoutParams.height) <= 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 93.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            int height = this.b.getRv().getHeight() / iRoundToInt;
            RecyclerView.Adapter adapter = this.b.getRv().getAdapter();
            if (adapter instanceof C1379880lu3) {
                itemCount2 = ((RecyclerViewWithFooterAdapter) adapter).getBasicItemCount();
            } else {
                itemCount2 = this.b.getLayoutManager().getItemCount();
            }
            int iMin = Math.min(this.b.g * height, itemCount2) - 1;
            if (iMin < 0) {
                iMin = 0;
            }
            this.b.v = Integer.valueOf(iMin);
            C743850Szs c743850Szs = C743850Szs.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("itemHeight:");
            sb.append(iRoundToInt);
            sb.append(" rowCount:");
            sb.append(height);
            sb.append(" lastVisibleItemIndex:");
            sb.append(this.b.v);
            c743850Szs.LJIILIIL("mobPanelLoad", "onBindBasicViewHolder", StringBuilderCache.release(sb));
        }
        int childCount = i + this.b.getRv().getChildCount();
        InfoStickerListView infoStickerListView = this.b;
        int i2 = childCount + infoStickerListView.g;
        RecyclerView.Adapter adapter2 = infoStickerListView.getRv().getAdapter();
        if (adapter2 != null) {
            itemCount = adapter2.getItemCount();
        } else {
            itemCount = UserPublishActiveness.INVALID_VALUE;
        }
        if (i2 >= itemCount) {
            loadMore(true);
        }
    }
}
