package X;

import Y.ACListenerS4S0201000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUIV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BDQ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BDQ extends RecyclerView.Adapter<C0BDR> {
    public final List<String> a = new ArrayList();
    public boolean b;
    public C0BDP c;
    public int d;
    public int e;
    public final /* synthetic */ FormatPersonalCardCellUIV2 f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C0BDQ(FormatPersonalCardCellUIV2 formatPersonalCardCellUIV2) {
        this.f = formatPersonalCardCellUIV2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d124d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BDR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C0BDR holder = (C0BDR) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) ((ArrayList) this.a).get(i);
        if (i == this.e) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = holder.a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        if (z) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.white));
            holder.a.setTypeface(null, 1);
            holder.a.setBackground(ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.__res_0x7f08207b));
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f060198));
            holder.a.setTypeface(null, 0);
            holder.a.setBackground(ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.__res_0x7f08207a));
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (this.b) {
            int iMax = Math.max(((ArrayList) this.a).size(), 1);
            int iLIZ = (this.d - ((iMax - 1) * ((int) C1752906my.LIZ(this.f.getItemView().getContext(), 8.0f)))) / ((ArrayList) this.a).size();
            layoutParams.width = -2;
            holder.a.setMinWidth(iLIZ);
        } else {
            layoutParams.width = -2;
            holder.a.setMinWidth(UnitUtils.dp2px(this.f.getItemView().getContext(), 84.0d));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS4S0201000_6(i, this, this.f, 7));
    }
}
