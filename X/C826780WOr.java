package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826780WOr extends RecyclerView.Adapter<C0WEE> {
    public List<? extends Challenge> a;
    public final C0WEF b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C826780WOr(List list, C0YUZ challengeCallback) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(challengeCallback, "challengeCallback");
        this.a = list;
        this.b = challengeCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20d7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0WEE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0WEE holder = (C0WEE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Challenge challenge = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        holder.c = i;
        holder.b = challenge;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.c_z_res_0x7f0a19ad);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(challenge.getChallengeName());
        textView.setText(StringBuilderCache.release(sb));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._4lr_res_0x7f0ac682)).setText(holder.itemView.getContext().getString(R.string.__res_0x7f111124, C1HGI.LIZ(challenge.getViewCount())));
        FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.uvb), challenge.getChallengeProfileUrl());
        holder.a.LIZIZ(i);
    }
}
