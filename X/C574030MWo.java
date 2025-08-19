package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "新人报道欢迎语功能没了")
/* renamed from: X.0MWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574030MWo extends BasicViewHolder<C0MTZ> {
    public int M4;
    public final int N4;
    public RemoteImageView O4;
    public TextView P4;
    public FrameLayout Q4;
    public TextView R4;
    public ConstraintLayout S4;
    public Conversation T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final boolean p4() {
        Intrinsics.areEqual(Z2().getLocalExt().get("overdue"), ProfileManager.VERSION);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = C1848800y6N.LIZ;
        SessionInfo sessionInfo = this.n4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (sessionInfo instanceof GroupSessionInfo) {
            linkedHashMap.put("group_type", ((GroupSessionInfo) sessionInfo).getGroupType());
        }
        C1866710yZG.LJFF("group_newcomer_show", linkedHashMap);
        p4();
    }

    public final void o4() {
        String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(this.T4);
        boolean z = true;
        int i = this.M4 + 1;
        this.M4 = i;
        if (i >= this.N4) {
            return;
        }
        if (strLJJIIJ != null && strLJJIIJ.length() != 0) {
            z = false;
        }
        if (z) {
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheet", "icon is empty");
            RemoteImageView remoteImageView = this.O4;
            if (remoteImageView != null) {
                TimonTransmit.android_view_View_postDelayed(remoteImageView, new Runnable() { // from class: X.0MWp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.o4();
                    }
                }, 1000L);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindImageView:");
        sb.append(strLJJIIJ);
        sb.append(",currentTimes:");
        sb.append(this.M4);
        CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheet", StringBuilderCache.release(sb));
        RemoteImageView remoteImageView2 = this.O4;
        if (remoteImageView2 == null) {
            remoteImageView2 = null;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView2);
        frescoLoadParams.LIZLLL = strLJJIIJ;
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_CENTER;
        frescoLoadParams.setCallerId("cause_WelcomeWordsCardViewHolder");
        ImFrescoHelper.loadFresco(frescoLoadParams);
        ConstraintLayout constraintLayout = this.S4;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(R.drawable.im_bg_creator_fans_group_invite_password_round_opt);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.O4 = (RemoteImageView) H2(R.id.h_l_res_0x7f0a3951);
        this.P4 = (TextView) H2(R.id._4_e_res_0x7f0aca93);
        this.Q4 = (FrameLayout) H2(R.id.r4f);
        this.R4 = (TextView) H2(R.id.r4g);
        this.S4 = (ConstraintLayout) H2(R.id.c3c);
        View viewH2 = H2(R.id.dwv);
        if (viewH2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewH2, new ACListenerS40S0100000_2(this, 4602));
        }
        FrameLayout frameLayout = this.Q4;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 4603));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574030MWo(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.N4 = 5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        if (this.T4 == null) {
            this.T4 = C1723450uqC.LIZ().LJII(Z2().getConversationId());
        }
        o4();
        Conversation conversation = this.T4;
        if (conversation != null && conversation.getConversationId() != null) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            TextView textView = this.P4;
            Conversation conversation2 = this.T4;
            if (textView != null && conversation2 != null) {
                InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation2));
                if (interfaceC2249731Cum != null) {
                    interfaceC2249731Cum.LJJJJIZL(conversation2, textView);
                }
            }
        }
        p4();
        Z2().addLocalExt("overdue", ProfileManager.VERSION);
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        Message messageZ2 = Z2();
        UpdateMessageParam.LJIIIIZZ.getClass();
        messageOperatorImplLIZ.LJIILIIL(messageZ2, null, UpdateMessageParam.LJIIJJI);
        FrameLayout frameLayout = this.Q4;
        if (frameLayout != null) {
            frameLayout.setEnabled(false);
        }
        TextView textView2 = this.R4;
        if (textView2 != null) {
            textView2.setEnabled(false);
        }
        TextView textView3 = this.R4;
        if (textView3 != null) {
            textView3.setText("新人报道");
        }
    }
}
