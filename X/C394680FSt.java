package X;

import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394680FSt extends CommonSettingSwitchBlock {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ();
    }

    public final void LJJJ() {
        boolean z;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        SwitchCompat switchCompatLJJIJL = LJJIJL();
        if (conversationLJII != null && ConversationExtKt.LJJIIJZLJL(conversationLJII) == 0) {
            z = true;
        } else {
            z = false;
        }
        switchCompatLJJIJL.setChecked(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C394680FSt(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        C1754620veT.LIZ(this.f3733t).LJIILJJIL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:s_allow_member_invite", String.valueOf(!z ? 1 : 0))), new IRequestListener<Conversation>() { // from class: X.0FF1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, String.valueOf(iMError));
                this.LJJJ();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                String conversationId;
                String str;
                Conversation conversation2 = conversation;
                if (conversation2 == null || (conversationId = conversation2.getConversationId()) == null) {
                    conversationId = "";
                }
                boolean z2 = z;
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (z2) {
                    str = "on";
                } else {
                    str = "off";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("to_status", str);
                c1849320y7D.LJJIFFI("conversation_id", conversationId);
                C1866710yZG.LJFF("chat_invite_allowance_click", c1849320y7D.builder());
            }
        });
    }
}
