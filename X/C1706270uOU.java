package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.respcard.AIGuidanceComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706270uOU extends RecyclerView.Adapter<AIGuidanceComponent.GuidanceViewHolder> {
    public final List<C1707490uQS> a = new ArrayList();
    public Message b;
    public final /* synthetic */ AIGuidanceComponent c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1706270uOU(AIGuidanceComponent aIGuidanceComponent) {
        this.c = aIGuidanceComponent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a75, parent, false);
        AIGuidanceComponent aIGuidanceComponent = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new AIGuidanceComponent.GuidanceViewHolder(aIGuidanceComponent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String conversationId;
        AIGuidanceComponent.GuidanceViewHolder holder = (AIGuidanceComponent.GuidanceViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1707490uQS guidanceData = (C1707490uQS) ((ArrayList) this.a).get(i);
        Message message = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(guidanceData, "guidanceData");
        holder.b = message;
        DuxTextView duxTextView = holder.a;
        if (duxTextView != null) {
            duxTextView.setText(guidanceData.LIZ);
        }
        Message message2 = holder.c.f;
        if (message2 != null) {
            conversationId = message2.getConversationId();
        } else {
            conversationId = null;
        }
        if (C558280LoF.LJII(conversationId)) {
            DuxTextView duxTextView2 = holder.a;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060565));
            }
            View view = holder.itemView;
            view.setBackground(view.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_wall_pager));
            return;
        }
        DuxTextView duxTextView3 = holder.a;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.TextPrimary));
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            View view2 = holder.itemView;
            view2.setBackground(view2.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
        } else {
            View view3 = holder.itemView;
            view3.setBackground(view3.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
        }
    }
}
