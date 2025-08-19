package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import com.ss.android.ugc.aweme.livetab.api.ItemType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Czb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252721Czb extends RecyclerView.Adapter<AbstractC2252701CzZ<?>> {
    public final LiveTabViewModel a;
    public final List<InterfaceC2252791Czi> b;
    public boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        boolean z;
        if (((ArrayList) this.b).size() > 0 && !this.c) {
            z = true;
        } else {
            z = false;
        }
        return ((Number) new C409430Fuk(Boolean.valueOf(z), Integer.valueOf(((ArrayList) this.b).size() + 1)).LIZ(Integer.valueOf(((ArrayList) this.b).size()))).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getClass();
    }

    public C2252721Czb(LiveTabViewModel tabViewModel) {
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        this.a = tabViewModel;
        this.b = new ArrayList();
        this.c = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            return ((InterfaceC2252791Czi) ((ArrayList) this.b).get(i)).getType().getType();
        }
        return ItemType.EMPTY.getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewRecycled: holder(");
        sb.append(holder);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        holder.getClass();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == ItemType.Live.getType()) {
            LiveTabViewModel liveTabViewModel = this.a;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b19, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C2252691CzY(liveTabViewModel, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == ItemType.REPLAY.getType()) {
            LiveTabViewModel liveTabViewModel2 = this.a;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b1a, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C2252731Czc(liveTabViewModel2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        final LiveTabViewModel liveTabViewModel3 = this.a;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DuxTextView duxTextView = new DuxTextView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-1, C1501905na.LIZ(40.0f)));
        duxTextView.setGravity(17);
        duxTextView.setText(context.getString(R.string.__res_0x7f115302));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061214));
        return new AbstractC2252701CzZ<C2252771Czg>(liveTabViewModel3, duxTextView) { // from class: X.1Cza
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(liveTabViewModel3, duxTextView);
                Intrinsics.checkNotNullParameter(liveTabViewModel3, "tabViewModel");
                Intrinsics.checkNotNullParameter(duxTextView, "itemView");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2252721Czb.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
