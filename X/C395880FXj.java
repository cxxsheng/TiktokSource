package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.GroupUpgradeConfig;
import com.ss.android.ugc.aweme.im.abtest.ImGroupUpgradeSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395880FXj extends CommonSettingTextBlock<C395880FXj> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        int role;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        int iLJJJJJ = GroupConfigsManager.LJJJJJ(conversationLJII);
        if (ConversationExtKt.LJJJJIZL(conversationLJII) < iLJJJJJ && conversationLJII != null) {
            String str = this.f3733t;
            Member member = conversationLJII.getMember();
            if (member != null) {
                role = member.getRole();
            } else {
                role = -1;
            }
            String strLJJIJIIJIL = C1854550yFe.LJJIJIIJIL(role);
            String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            String strValueOf = String.valueOf(iLJJJJJ);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", str);
            c1849320y7D.LJJIFFI("user_role", strLJJIJIIJIL);
            c1849320y7D.LJJIFFI("group_type", strLJJJLZIJ);
            c1849320y7D.LJJIFFI("group_category", strLJJJI);
            c1849320y7D.LJJIFFI("upgrade_level", strValueOf);
            C1866710yZG.LJFF("group_scale_upgrade_click", c1849320y7D.builder());
            Context context = LJIILJJIL().getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            C395890FXk.LIZ((Activity) context, conversationLJII);
        }
    }

    public final void LJJJ() {
        boolean z;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        int iLJJJJJ = GroupConfigsManager.LJJJJJ(conversationLJII);
        if (ConversationExtKt.LJJJJIZL(conversationLJII) < iLJJJJJ) {
            LJJIIJ(0);
            DuxTextView duxTextViewLJJIL = LJJIL();
            if (duxTextViewLJJIL != null) {
                duxTextViewLJJIL.setText(LJJI().getString(R.string.__res_0x7f11422f, Integer.valueOf(iLJJJJJ)));
            }
            DuxTextView duxTextViewLJJIL2 = LJJIL();
            if (duxTextViewLJJIL2 != null) {
                duxTextViewLJJIL2.setVisibility(0);
            }
            ImageView imageView = (ImageView) this.y.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            IMViewExtKt.LJIIIIZZ(LJJIL(), UExKt.LIZIZ(4));
            LJJII();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS40S0100000_2(this, 2691));
            return;
        }
        if (ConversationExtKt.LJJJJIZL(conversationLJII) < iLJJJJJ) {
            return;
        }
        if (((GroupUpgradeConfig) ImGroupUpgradeSetting.LIZIZ.getValue()).getManagePageItem() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LJJIIJ(0);
            Context context = LJJI();
            Intrinsics.checkNotNullParameter(context, "context");
            LJJIFFI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060114));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), null);
            DuxTextView duxTextViewLJJIL3 = LJJIL();
            if (duxTextViewLJJIL3 != null) {
                duxTextViewLJJIL3.setText(LJJI().getString(R.string.__res_0x7f114220, Integer.valueOf(iLJJJJJ)));
            }
            DuxTextView duxTextViewLJJIL4 = LJJIL();
            if (duxTextViewLJJIL4 != null) {
                duxTextViewLJJIL4.setVisibility(0);
            }
            ImageView imageView2 = (ImageView) this.y.getValue();
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            IMViewExtKt.LJIIIIZZ(LJJIL(), UExKt.LIZIZ(0));
            return;
        }
        LJJIIJ(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395880FXj(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ();
    }
}
