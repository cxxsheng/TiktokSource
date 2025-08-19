package X;

import Y.ACListenerS0S0501000_34;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.viewholder.FormatAIMsgGuidanceView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706550uOw extends RecyclerView.Adapter<C1706560uOx> {
    public final List<C1707490uQS> a = new ArrayList();
    public Message b;
    public final /* synthetic */ FormatAIMsgGuidanceView c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1706550uOw(FormatAIMsgGuidanceView formatAIMsgGuidanceView) {
        this.c = formatAIMsgGuidanceView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a75, parent, false);
        FormatAIMsgGuidanceView formatAIMsgGuidanceView = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1706560uOx(formatAIMsgGuidanceView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DuxImageView duxImageView;
        DuxImageView duxImageView2;
        C1711350uWg c1711350uWg;
        C1706560uOx holder = (C1706560uOx) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1707490uQS guidanceData = (C1707490uQS) ((ArrayList) this.a).get(i);
        Message message = this.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(guidanceData, "guidanceData");
        DuxTextView duxTextView = holder.b;
        if (duxTextView != null) {
            duxTextView.setText(guidanceData.LIZ);
        }
        if (Intrinsics.areEqual(guidanceData.LIZLLL, "enter_comment_cluster")) {
            DuxImageView duxImageView3 = holder.d;
            if (duxImageView3 != null) {
                duxImageView3.setVisibility(0);
            }
            FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) holder.e.j.getValue();
            if (formatPlayServiceLogic != null) {
                c1711350uWg = formatPlayServiceLogic.e;
            } else {
                c1711350uWg = null;
            }
            C1707480uQR.LIZIZ(guidanceData, c1711350uWg);
        } else {
            DuxImageView duxImageView4 = holder.d;
            if (duxImageView4 != null) {
                duxImageView4.setVisibility(8);
            }
        }
        String str = guidanceData.LIZJ;
        if (str != null && str.length() != 0) {
            DuxTextView duxTextView2 = holder.c;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = holder.c;
            if (duxTextView3 != null) {
                duxTextView3.setText(guidanceData.LIZJ);
            }
        } else {
            DuxTextView duxTextView4 = holder.c;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
        }
        holder.e.getClass();
        if (C558280LoF.LJII(null)) {
            DuxTextView duxTextView5 = holder.b;
            if (duxTextView5 != null) {
                duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060565));
            }
            if (Intrinsics.areEqual(guidanceData.LIZLLL, "enter_comment_cluster") && (duxImageView2 = holder.d) != null) {
                duxImageView2.setBackground(holder.itemView.getContext().getDrawable(R.drawable.im_let_me_replay_arrow_white_right_icon));
            }
            View view = holder.itemView;
            if (view != null) {
                view.setBackground(view.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_wall_pager));
            }
        } else {
            DuxTextView duxTextView6 = holder.b;
            if (duxTextView6 != null) {
                duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.TextPrimary));
            }
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                View view2 = holder.itemView;
                if (view2 != null) {
                    view2.setBackground(view2.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke_dark));
                }
                if (Intrinsics.areEqual(guidanceData.LIZLLL, "enter_comment_cluster") && (duxImageView = holder.d) != null) {
                    duxImageView.setBackground(holder.itemView.getContext().getDrawable(R.drawable.im_let_me_replay_arrow_white_right_icon));
                }
            } else {
                View view3 = holder.itemView;
                if (view3 != null) {
                    view3.setBackground(view3.getContext().getResources().getDrawable(R.drawable.im_ai_msg_like_bg_stroke));
                }
            }
        }
        LinearLayout linearLayout = holder.a;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS0S0501000_34(linearLayout, guidanceData, holder.e, holder, message, i, 1));
        }
    }
}
