package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS29S1100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BHU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BHU extends RecyclerView.Adapter<C0BHV> implements Filterable {
    public final List<C0BHW> a = new ArrayList();
    public final List<C0BHW> b = new ArrayList();
    public C054A c;

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return new C0BHT(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d37cc, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0BHV(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0BHV holder = (C0BHV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0BHW c0bhw = (C0BHW) ((ArrayList) this.b).get(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0bhw.LIZ);
        sb.append(": ");
        sb.append(c0bhw.LIZIZ);
        sb.append(": ");
        sb.append(c0bhw.LIZJ);
        sb.append("kb");
        String string = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
        holder.a.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS19S0200000_6(holder, c0bhw, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS29S1100000_2(this, string, 2));
    }
}
