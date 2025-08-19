package X;

import X.C577040MdP;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1747760vTP<T extends C577040MdP<? extends FlamePetSynopsisContent>> extends BasicViewHolder<T> {
    public DuxTextView M4;
    public DuxTextView N4;
    public RemoteImageView O4;
    public DuxTextView P4;
    public View Q4;
    public DuxImageView R4;
    public int S4;

    public abstract String o4();

    public abstract String p4(FlamePetSynopsisContent flamePetSynopsisContent);

    public abstract void r4();

    public abstract void s4();

    public void u4() {
    }

    public abstract String v4();

    public abstract String w4();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l79);
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zcq);
        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l66);
        this.P4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a2b);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_w_res_0x7f0ac454);
        this.R4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tgh);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1747760vTP(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void q4(String str) {
        String conversationId;
        String uid;
        IMUser singleChatFromUser;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("card_type", o4());
        c1849320y7D.LJJIFFI("show_type", v4());
        c1849320y7D.LJJIFFI("button_action", str);
        SessionInfo sessionInfo = this.n4;
        CharSequence text = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 != null && (singleChatFromUser = sessionInfo2.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", uid);
        DuxTextView duxTextView = this.P4;
        if (duxTextView != null) {
            text = duxTextView.getText();
        }
        c1849320y7D.LJIILIIL(text, "button_name");
        c1849320y7D.LJJIFFI("params_for_special", "douyin_social_game");
        c1849320y7D.LJIL(this.S4, "pet_id");
        C1866710yZG.LJFF("invite_streak_monster_chat_card_click", c1849320y7D.builder());
    }

    public final void t4(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.P4;
            if (duxTextView != null) {
                duxTextView.setTextColor(-1);
            }
            DuxTextView duxTextView2 = this.P4;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg);
            }
            DuxTextView duxTextView3 = this.P4;
            if (duxTextView3 != null) {
                duxTextView3.setEnabled(true);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.P4;
        if (duxTextView4 != null) {
            duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView duxTextView5 = this.P4;
        if (duxTextView5 != null) {
            duxTextView5.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView duxTextView6 = this.P4;
        if (duxTextView6 == null) {
            return;
        }
        duxTextView6.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIU
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r6, int r7, java.util.List r8) {
        /*
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.r2(r6, r7, r8)
            r5.r4()
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            boolean r0 = r0.isSelf()
            r3 = 0
            if (r0 != 0) goto Ldf
            T r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent) r0
            if (r0 == 0) goto Leb
            java.lang.String r1 = r0.getTitleReceiver()
        L25:
            com.bytedance.dux.text.DuxTextView r0 = r5.M4
            if (r0 == 0) goto L2c
            r0.setText(r1)
        L2c:
            T r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent) r0
            if (r0 == 0) goto L3f
            java.lang.String r1 = r0.getSubTitle()
            if (r1 == 0) goto L3f
            com.bytedance.dux.text.DuxTextView r0 = r5.N4
            if (r0 == 0) goto L3f
            r0.setText(r1)
        L3f:
            T r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent) r0
            if (r0 == 0) goto Ldc
            int r0 = r0.getPetId()
        L49:
            r5.S4 = r0
            T r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent) r0
            if (r0 == 0) goto L62
            java.lang.String r4 = r0.getHeadUrl()
            if (r4 == 0) goto L62
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r2 = r5.O4
            if (r2 == 0) goto L62
            com.im.infra.utils.ImFrescoUtils r1 = com.im.infra.utils.ImFrescoUtils.INSTANCE
            java.lang.String r0 = "BaseFlamePetSynopsisCardViewHolder"
            r1.bindImage(r2, r4, r0)
        L62:
            T r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent) r0
            java.lang.String r1 = r5.p4(r0)
            com.bytedance.dux.text.DuxTextView r0 = r5.P4
            if (r0 == 0) goto L71
            r0.setText(r1)
        L71:
            r5.u4()
            r5.s4()
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper.LIZIZ(r0)
            if (r0 != 0) goto Ld9
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            java.lang.String r1 = r5.o4()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "card_type"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = "show_type"
            java.lang.String r0 = r5.v4()
            r2.LJJIFFI(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.n4
            if (r0 == 0) goto Lda
            java.lang.String r1 = r0.getConversationId()
        La1:
            java.lang.String r0 = "conversation_id"
            r2.LJJIFFI(r0, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.n4
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            if (r0 == 0) goto Lb4
            java.lang.String r3 = r0.getUid()
        Lb4:
            java.lang.String r0 = "to_user_id"
            r2.LJJIFFI(r0, r3)
            java.lang.String r1 = "pet_id"
            int r0 = r5.S4
            r2.LJIL(r0, r1)
            java.lang.String r1 = "params_for_special"
            java.lang.String r0 = "douyin_social_game"
            r2.LJJIFFI(r1, r0)
            java.lang.String r1 = "status"
            java.lang.String r0 = r5.w4()
            r2.LJJIFFI(r1, r0)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "invite_streak_monster_chat_card_show"
            X.C1866710yZG.LJFF(r0, r1)
        Ld9:
            return
        Lda:
            r1 = r3
            goto La1
        Ldc:
            r0 = 0
            goto L49
        Ldf:
            T r0 = r6.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent) r0
            if (r0 == 0) goto Leb
            java.lang.String r1 = r0.getTitle()
            goto L25
        Leb:
            r1 = r3
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1747760vTP.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
