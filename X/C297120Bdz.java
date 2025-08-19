package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.model.api.GroupUser;
import com.bytedance.android.livesdk.ktvimpl.base.viewholder.KtvGroupUserViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bdz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297120Bdz extends RecyclerView.Adapter<KtvGroupUserViewHolder> {
    public final ArrayList<GroupUser> a;
    public final LayoutInflater b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C297120Bdz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        KtvGroupUserViewHolder vh = (KtvGroupUserViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        GroupUser groupUser = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(groupUser, "get(...)");
        vh.h2(groupUser);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup container, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3d97, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new KtvGroupUserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
