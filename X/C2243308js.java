package X;

import Y.ACListenerS6S0300000_4;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2243308js extends RecyclerView.Adapter<C2243408jt> {
    public final List<C2243108jq> a = CollectionsKt__CollectionsKt.listOf((Object[]) new C2243108jq[]{new C2243108jq(0, "综合排序", true, "general"), new C2243108jq(2, "最新发布", false, "timeline"), new C2243108jq(1, "最多点赞", false, "like")});
    public final InterfaceC2243208jr b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C2243308js(C2243008jp c2243008jp) {
        this.b = c2243008jp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2243408jt holder = (C2243408jt) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2243108jq c2243108jq = this.a.get(i);
        holder.b.setText(c2243108jq.LIZIZ);
        if (c2243108jq.LIZJ) {
            DmtTextView dmtTextView = holder.b;
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
            DmtTextView dmtTextView2 = holder.b;
            StringBuilder sb = StringBuilderCache.get();
            CharSequence text = holder.b.getText();
            Intrinsics.checkNotNull(text);
            sb.append((Object) text);
            sb.append("已选中");
            dmtTextView2.setContentDescription(StringBuilderCache.release(sb));
        } else {
            DmtTextView dmtTextView3 = holder.b;
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060097));
            DmtTextView dmtTextView4 = holder.b;
            dmtTextView4.setContentDescription(dmtTextView4.getText());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS6S0300000_4(holder, c2243108jq, this, 86));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DmtTextView dmtTextView = new DmtTextView(parent.getContext());
        dmtTextView.setTextSize(2, 13.0f);
        dmtTextView.setLineHeight(C08SH.LIZ(18));
        dmtTextView.setMaxLines(1);
        dmtTextView.setPadding(C08SH.LIZ(26), C08SH.LIZ(13), C08SH.LIZ(26), C08SH.LIZ(13));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new ViewGroup.LayoutParams(-2, -2));
        return new C2243408jt(dmtTextView, this.b);
    }
}
