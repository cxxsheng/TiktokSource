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
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike.AIMsgGuidanceView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706260uOT extends RecyclerView.Adapter<AIMsgGuidanceView.GuidanceViewHolder> {
    public final List<C1707490uQS> a = new ArrayList();
    public Message b;
    public final /* synthetic */ AIMsgGuidanceView c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1706260uOT(AIMsgGuidanceView aIMsgGuidanceView) {
        this.c = aIMsgGuidanceView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a75, parent, false);
        AIMsgGuidanceView aIMsgGuidanceView = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new AIMsgGuidanceView.GuidanceViewHolder(aIMsgGuidanceView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String conversationId;
        AIMsgGuidanceView.GuidanceViewHolder holder = (AIMsgGuidanceView.GuidanceViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1707490uQS guidanceData = (C1707490uQS) ((ArrayList) this.a).get(i);
        Message message = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(guidanceData, "guidanceData");
        holder.c = message;
        DuxTextView duxTextView = holder.a;
        if (duxTextView != null) {
            duxTextView.setText(guidanceData.LIZ);
        }
        Message message2 = holder.d.f10490m;
        if (message2 != null) {
            conversationId = message2.getConversationId();
        } else {
            conversationId = null;
        }
        if (C558280LoF.LJII(conversationId)) {
            DuxTextView duxTextView2 = holder.a;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.TextPrimary));
            }
            View view = holder.b;
            if (view != null) {
                view.setBackground(holder.itemView.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_with_background));
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = holder.a;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.TextPrimary));
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            View view2 = holder.b;
            if (view2 == null) {
                return;
            }
            view2.setBackground(holder.itemView.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
            return;
        }
        View view3 = holder.b;
        if (view3 == null) {
            return;
        }
        view3.setBackground(holder.itemView.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
    }
}
