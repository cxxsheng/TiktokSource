package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0krq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340070krq extends C10HA {
    public Function2<? super C10GY, ? super Integer, Unit> E;
    public Function1<? super Boolean, Unit> F;
    public Function2<? super Boolean, ? super FavoritesFolderInfo, Unit> G;

    @Override // X.C10HA, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3318, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C10GY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C10HA, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C10GY c10gy;
        FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2;
        List<T> list = this.mItems;
        RecyclerView.ViewHolder viewHolder2 = null;
        if (list != 0 && (viewHolder instanceof C10GY) && (favoritesFolderInfoViewHolderV2 = (FavoritesFolderInfoViewHolderV2) viewHolder) != null) {
            Object obj = list.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            favoritesFolderInfoViewHolderV2.k2((FavoritesFolderInfo) obj, i);
        }
        Function2<? super C10GY, ? super Integer, Unit> function2 = this.E;
        if (function2 != null) {
            if (viewHolder instanceof C10GY) {
                viewHolder2 = viewHolder;
            }
            function2.invoke(viewHolder2, Integer.valueOf(i));
        }
        boolean z = viewHolder instanceof C10GY;
        if (z) {
            C10GY c10gy2 = (C10GY) viewHolder;
            if (c10gy2 != null) {
                c10gy2.u = this.F;
            }
            if (z && (c10gy = (C10GY) viewHolder) != null) {
                c10gy.v = this.G;
            }
        }
    }
}
