package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFK extends BasicViewHolder<C573510MUo> {
    public Message M4;
    public Message N4;
    public View O4;
    public View P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        String conversationId;
        super.onAttachedToWindow();
        Message message = this.M4;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        C1866710yZG.LJFF("group_code_card_show", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewH2 = H2(R.id.l7x);
        this.P4 = viewH2;
        if (viewH2 != null) {
            viewH2.setVisibility(8);
        }
        if (this.y == null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        View viewH22 = H2(R.id.root_layout);
        this.O4 = viewH22;
        if (viewH22 != null) {
            this.x = new ContentViewContainer(viewH22);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dwv), new ACListenerS40S0100000_2(this, 2444));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MFK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        View view = this.O4;
        if (view != null) {
            view.setBackgroundResource(R.drawable.im_bg_msg_exp1_card_opt);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Intrinsics.areEqual(this.N4, item.LIZ);
        Message message = item.LIZ;
        this.N4 = message;
        this.M4 = message;
    }
}
