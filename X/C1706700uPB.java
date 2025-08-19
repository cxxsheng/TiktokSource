package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.infra.view.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneFanVbStyle2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneGroupOwnerVb;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.milestone.MileStoneViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.views.InterceptTouchRelativeLayout;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706700uPB extends BasicViewHolder<C573210MTk> {
    public SmartAvatarBorderView M4;
    public InterceptTouchRelativeLayout N4;
    public ImageView O4;
    public DmtTextView P4;
    public DmtTextView Q4;
    public DmtTextView R4;
    public C1706710uPC S4;
    public FansGroupMileStoneFanVbStyle2 T4;
    public FansGroupMileStoneGroupOwnerVb U4;
    public RemoteImageView V4;
    public ConstraintLayout W4;
    public C1706690uPA X4;
    public boolean Y4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        Message message;
        int type;
        T t2;
        FansGroupMileStoneContent fansGroupMileStoneContent;
        super.onAttachedToWindow();
        List<Pair<Integer, String>> list = MileStoneViewModel.l;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        MileStoneViewModel mileStoneViewModelLIZ = C1706680uP9.LIZ((FragmentActivity) context);
        T t3 = this.v2;
        String mileStoneType4Log = null;
        if (t3 != 0) {
            message = t3.LIZ;
            BaseContent baseContent = (BaseContent) t3.LIZIZ;
            if (baseContent != null) {
                type = baseContent.getType();
            }
            t2 = this.v2;
            if (t2 != 0 && (fansGroupMileStoneContent = (FansGroupMileStoneContent) t2.LIZIZ) != null) {
                mileStoneType4Log = fansGroupMileStoneContent.getMileStoneType4Log();
            }
            mileStoneViewModelLIZ.Yk1(type, message, mileStoneType4Log);
        }
        message = null;
        type = -1;
        t2 = this.v2;
        if (t2 != 0) {
            mileStoneType4Log = fansGroupMileStoneContent.getMileStoneType4Log();
        }
        mileStoneViewModelLIZ.Yk1(type, message, mileStoneType4Log);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        GenericDraweeHierarchy hierarchy;
        super.s3();
        this.M4 = (SmartAvatarBorderView) H2(R.id.kda);
        this.N4 = (InterceptTouchRelativeLayout) H2(R.id.root_view);
        SmartAvatarBorderView smartAvatarBorderView = this.M4;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060ee1);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = this.M4;
        if (smartAvatarBorderView2 != null) {
            smartAvatarBorderView2.setBorderWidth(5);
        }
        SmartAvatarBorderView smartAvatarBorderView3 = this.M4;
        if (smartAvatarBorderView3 != null && (hierarchy = smartAvatarBorderView3.getHierarchy()) != null) {
            hierarchy.setOverlayImage(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_msg_exp1_card_fans_group_invite_paw_circle));
        }
        this.O4 = (ImageView) H2(R.id.iv_close);
        this.P4 = (DmtTextView) H2(R.id.tv_title);
        this.Q4 = (DmtTextView) H2(R.id._2dq_res_0x7f0ab89f);
        this.V4 = (RemoteImageView) H2(R.id.ml__res_0x7f0a5516);
        this.R4 = (DmtTextView) H2(R.id.tv_hint);
        this.W4 = (ConstraintLayout) H2(R.id.dng);
        ViewStub viewStub = (ViewStub) H2(R.id._4rj_res_0x7f0ac76b);
        Intrinsics.checkNotNull(viewStub);
        this.S4 = new C1706710uPC(viewStub);
        ViewStub viewStub2 = (ViewStub) H2(R.id._4rk_res_0x7f0ac76c);
        Intrinsics.checkNotNull(viewStub2);
        this.T4 = new FansGroupMileStoneFanVbStyle2(viewStub2);
        ViewStub viewStub3 = (ViewStub) H2(R.id._4ro_res_0x7f0ac770);
        Intrinsics.checkNotNull(viewStub3);
        this.U4 = new FansGroupMileStoneGroupOwnerVb(viewStub3);
        ViewStub viewStub4 = (ViewStub) H2(R.id._4rr_res_0x7f0ac773);
        Intrinsics.checkNotNull(viewStub4);
        this.X4 = new C1706690uPA(viewStub4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706700uPB(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchRelativeLayout interceptTouchRelativeLayout = this.N4;
        if (interceptTouchRelativeLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchRelativeLayout.setIntercept(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        String conversationId;
        String cardHint;
        C573210MTk item = (C573210MTk) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        ImageView imageView = this.O4;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(item, 2435));
        }
        DmtTextView dmtTextView = this.R4;
        if (dmtTextView != null) {
            FansGroupMileStoneContent fansGroupMileStoneContent = (FansGroupMileStoneContent) item.LIZIZ;
            if (fansGroupMileStoneContent != null) {
                cardHint = fansGroupMileStoneContent.getCardHint();
            } else {
                cardHint = null;
            }
            dmtTextView.setText(cardHint);
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        GroupMemberManager.LJIIZILJ(conversationId, new ALambdaS507S0200000_34(this, item, 81));
    }
}
