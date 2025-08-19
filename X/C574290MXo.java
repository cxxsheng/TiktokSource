package X;

import Y.ACListenerS50S0100000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574290MXo extends BasicViewHolder<C574330MXs> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public RemoteImageView P4;
    public RemoteImageView Q4;
    public RemoteImageView R4;
    public DmtTextView S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        int i;
        String strLJIJ;
        String str;
        String str2;
        super.onAttachedToWindow();
        if (!(this.C1 instanceof ShareStickerContent)) {
            return;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Z2().getUuid());
        sb.append("key_sticker_card_first_show");
        if (!c1754050vdYLJ.LJII(StringBuilderCache.release(sb))) {
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Z2().getUuid());
            sb2.append("key_sticker_card_first_show");
            c1754050vdYLJ2.LJJLJLI(StringBuilderCache.release(sb2), true);
            i = 1;
        } else {
            i = 0;
        }
        if (Z2().getConversationType() != IMEnum.ConversationType.SINGLE_CHAT || (strLJIJ = ConversationExtKt.LJIJ(C1723450uqC.LIZ().LJII(Z2().getConversationId()))) == null) {
            strLJIJ = "";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (Z2().getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", Z2().getConversationId());
        c1849320y7D.LJJIFFI("to_user_id", strLJIJ);
        c1849320y7D.LJIL(1, "if_contain_button");
        c1849320y7D.LJIL(i, "if_first_time");
        if (this.g2) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        c1849320y7D.LJJIFFI("user_role", str2);
        C1866710yZG.LJFF("chat_prop_share_show", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.S4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li0);
        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li1);
        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li2);
        DmtTextView dmtTextView = null;
        if (ABIMExperienceOptPart1.LJFF()) {
            RemoteImageView remoteImageView = this.M4;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                remoteImageView = null;
            }
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
            }
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 272));
        }
        DmtTextView dmtTextView2 = this.S4;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS50S0100000_13(this, 273));
        DmtTextView dmtTextView3 = this.S4;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView3 = null;
        }
        dmtTextView3.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f114b3d));
        DmtTextView dmtTextView4 = this.S4;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView4 = null;
        }
        dmtTextView4.setVisibility(0);
        this.V1.LJIIL(this.x);
        C0MZ8 c0mz8 = this.V1;
        View[] viewArr = new View[1];
        DmtTextView dmtTextView5 = this.S4;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
        } else {
            dmtTextView = dmtTextView5;
        }
        viewArr[0] = dmtTextView;
        c0mz8.LJIIJ(viewArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574290MXo(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.N4;
            DmtTextView dmtTextView2 = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView = null;
            }
            DmtTextView dmtTextView3 = this.N4;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                dmtTextView3 = null;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
            DmtTextView dmtTextView4 = this.O4;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
                dmtTextView4 = null;
            }
            DmtTextView dmtTextView5 = this.O4;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descView");
            } else {
                dmtTextView2 = dmtTextView5;
            }
            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    public final void o4(ShareStickerContent shareStickerContent, Message message, String str) {
        List<UrlModel> awemeCoverList;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null && message != null) {
            if (sessionInfo.isSingleChat()) {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", "private");
            } else {
                ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("chat_type", "group");
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("conversation_id", sessionInfo.getConversationId());
            c1849320y7D.LJJIFFI("to_user_id", sessionInfo.getSingleChatFromUserId());
            int i = 1;
            if (shareStickerContent.getAwemeCoverList() != null && (awemeCoverList = shareStickerContent.getAwemeCoverList()) != null && awemeCoverList.size() >= 3) {
                c1849320y7D.LJIL(1, "if_contain_button");
            } else {
                c1849320y7D.LJIL(0, "if_contain_button");
            }
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(message.getUuid());
            sb.append("key_sticker_card_first_click");
            if (!c1754050vdYLJ.LJII(StringBuilderCache.release(sb))) {
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(message.getUuid());
                sb2.append("key_sticker_card_first_click");
                c1754050vdYLJ2.LJJLJLI(StringBuilderCache.release(sb2), true);
            } else {
                i = 0;
            }
            c1849320y7D.LJIL(i, "if_first_time");
            if (this.u2) {
                c1849320y7D.LJJIFFI("user_role", "sender");
            } else {
                c1849320y7D.LJJIFFI("user_role", "receiver");
            }
            c1849320y7D.LJJIFFI("enter_method", str);
            C1866710yZG.LJFF("chat_prop_share_click", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r20, int r21, java.util.List r22) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C574290MXo.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
