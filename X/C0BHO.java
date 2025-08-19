package X;

import Y.ACListenerS10S0101000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BHO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BHO extends RecyclerView.Adapter<C0BHP> implements Filterable {
    public final List<IAssetsModel> a = new ArrayList();
    public final List<IAssetsModel> b = new ArrayList();
    public C0B88 c;

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return new C0BHQ(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d3c32, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0BHP(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String string;
        C0BHP holder = (C0BHP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = holder.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((IAssetsModel) ((ArrayList) this.b).get(i)).getId());
        sb.append(": ");
        String name = ((IAssetsModel) ((ArrayList) this.b).get(i)).getName();
        if (name != null) {
            string = StringsKt__StringsKt.trim((CharSequence) name).toString();
        } else {
            string = null;
        }
        sb.append(string);
        textView.setText(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS10S0101000_6(this, i, 0));
    }
}
