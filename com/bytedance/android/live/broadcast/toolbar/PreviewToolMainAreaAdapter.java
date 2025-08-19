package com.bytedance.android.live.broadcast.toolbar;

import X.C1443980nZR;
import Y.ACListenerS42S0200000_30;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewToolMainAreaAdapter extends RecyclerView.Adapter<C1443980nZR> {
    public final PreviewToolbarDataContext a;
    public RecyclerView b;
    public Function1<? super Integer, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a.n).size();
    }

    public PreviewToolMainAreaAdapter(PreviewToolbarDataContext dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.a = dataContext;
        this.c = AFLambdaS365S0000000_12.get$arr$(21);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4041, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1443980nZR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C1443980nZR holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PreviewSimpleToolbarItem item = (PreviewSimpleToolbarItem) ((ArrayList) this.a.n).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS42S0200000_30(item, holder, 17));
        holder.i2(item);
        item.LJJIIJ(holder);
        holder.h2(item);
    }
}
