package X;

import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYW, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYW extends CommonSettingTextBlock<C0FYW> {
    public boolean z;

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
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        String strLIZ = C0FQE.LIZ();
        if (this.z) {
            if (strLIZ != null) {
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f3733t);
                GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                if (GroupConfigsManager.LJ(conversationLJII2)) {
                    LJJIJ();
                    C0FY6.LIZ(LJJI(), 1, this.f3733t, "", "chat_setting");
                } else {
                    ConversationExtKt.LLJJJJ(conversationLJII2, true);
                }
            }
        } else {
            LJJIJ();
            C0FYA.LIZ(LJJI(), this.f3733t, null, "chat_setting");
        }
        C1849320y7D c1849320y7D = (C1849320y7D) ChatProfileLogger.LIZJ(conversationLJII);
        c1849320y7D.LJJIFFI("enter_from", "chat_setting");
        C1866710yZG.LJFF("group_notice_button", c1849320y7D.builder());
    }

    public final void LJJJ() {
        ConversationCoreInfo coreInfo;
        String notice;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        int i = 8;
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (notice = coreInfo.getNotice()) != null && notice.length() > 0) {
            LJJIIJ(0);
            CommonLinkCardContent commonLinkCardContentLJJIZ = ConversationExtKt.LJJIZ(conversationLJII);
            DuxTextView duxTextViewLJJIJL = LJJIJL();
            if (duxTextViewLJJIJL != null) {
                if (commonLinkCardContentLJJIZ != null) {
                    C574510MYk.LIZ(duxTextViewLJJIJL, commonLinkCardContentLJJIZ, new InterfaceC574540MYn() { // from class: X.0FYX
                        @Override // X.InterfaceC574540MYn
                        public final boolean LIZ(String str) {
                            return true;
                        }
                    }, true, R.color.__res_0x7f060198);
                } else {
                    duxTextViewLJJIJL.setText(notice);
                }
            }
            DuxTextView duxTextViewLJJIL = LJJIL();
            if (duxTextViewLJJIL != null) {
                duxTextViewLJJIL.setVisibility(8);
            }
            DuxTextView duxTextViewLJJIJL2 = LJJIJL();
            if (duxTextViewLJJIJL2 != null) {
                duxTextViewLJJIJL2.setVisibility(0);
            }
            DuxTextView duxTextViewLJJIJL3 = LJJIJL();
            if (duxTextViewLJJIJL3 != null) {
                duxTextViewLJJIJL3.setMaxLines(1);
            }
            this.z = false;
        } else {
            DuxTextView duxTextViewLJJIL2 = LJJIL();
            if (duxTextViewLJJIL2 != null) {
                duxTextViewLJJIL2.setText("未填写");
            }
            DuxTextView duxTextViewLJJIL3 = LJJIL();
            if (duxTextViewLJJIL3 != null) {
                duxTextViewLJJIL3.setVisibility(0);
            }
            DuxTextView duxTextViewLJJIJL4 = LJJIJL();
            if (duxTextViewLJJIJL4 != null) {
                duxTextViewLJJIJL4.setVisibility(8);
            }
            this.z = true;
        }
        ImageView imageView = (ImageView) this.y.getValue();
        if (imageView != null) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJ(conversationLJII) || !this.z) {
                i = 0;
            }
            imageView.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FYW(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ();
    }
}
