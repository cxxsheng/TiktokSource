package X;

import Y.ACListenerS7S0201000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551050Lca extends RecyclerView.Adapter<C551060Lcb> {
    public final List<String> a;
    public final int b;
    public final boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e87, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.b;
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = this.b;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C551060Lcb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C551060Lcb holder = (C551060Lcb) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.a.get(i));
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UIUtils.dip2Px(holder.itemView.getContext(), 4.0f));
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(holder.a);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0201000_13(holder, this, i, 7));
        if (this.a.size() > 3 && i == 2) {
            holder.b.setVisibility(0);
            holder.c.setText(String.valueOf(this.a.size()));
        } else {
            holder.b.setVisibility(8);
        }
    }

    public C551050Lca(List<String> imageList, int i, boolean z) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.a = imageList;
        this.b = i;
        this.c = z;
    }
}
