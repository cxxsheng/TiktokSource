package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491220J8b extends RecyclerView.Adapter<C491280J8h> {
    public final Context a;
    public List<? extends Object> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C491220J8b(Context context, List<? extends Object> menuVOList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuVOList, "menuVOList");
        this.a = context;
        this.b = menuVOList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d2492, parent, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return new C491280J8h(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C491280J8h holder = (C491280J8h) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.b.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.minigame.merge.miniapp.titlemenu.BdpMenuItem<*>");
        BdpMenuItem bdpMenuItem = (BdpMenuItem) obj;
        ViewParent parent = bdpMenuItem.getView().getParent();
        if (parent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, bdpMenuItem.getView());
        }
        if (bdpMenuItem.getView().getParent() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(holder.b);
            holder.b.addView(bdpMenuItem.getView());
        }
    }
}
