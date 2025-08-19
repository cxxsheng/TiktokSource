package X;

import Y.ACListenerS1S0201000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.commentpanel.OutSideModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1433005cT extends RecyclerView.Adapter<C1433105cU> {
    public ArrayList<OutSideModel> a = new ArrayList<>();
    public Function1<? super OutSideModel, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d33e2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1433105cU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1433105cU holder = (C1433105cU) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < this.a.size()) {
            OutSideModel outSideModel = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(outSideModel, "get(...)");
            OutSideModel item = outSideModel;
            holder.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            holder.b.setImageResource(item.LJIILL());
            holder.c.setText(item.LJIILLIIL());
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS1S0201000_2(i, itemView, this, 48));
        }
    }
}
