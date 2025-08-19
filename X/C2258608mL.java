package X;

import Y.ACListenerS6S2200000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2258608mL extends RecyclerView.Adapter<C2258708mM> {
    public final List<Pair<String, String>> a = new ArrayList();
    public String b = LiveAudienceAvatarConfig.DEFAULT;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3af5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C2258708mM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C2258708mM holder = (C2258708mM) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) ((Pair) ((ArrayList) this.a).get(i)).getFirst();
        String str2 = (String) ((Pair) ((ArrayList) this.a).get(i)).getSecond();
        holder.a.setText(str2);
        ImageView imageView = holder.b;
        if (Intrinsics.areEqual(this.b, str)) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS6S2200000_4(this, str, str2, holder, 0));
    }
}
