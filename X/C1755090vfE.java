package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755090vfE extends CommonSettingTextBlock<C1755090vfE> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1755090vfE() {
        super(new C0FQ7(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11490e), null, 0, 62));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        Object obj = LJIILLIIL().LIZ.get("chat_conversation");
        String conversationId = null;
        if (obj == null || !(obj instanceof Conversation)) {
            obj = null;
        }
        Conversation conversation = (Conversation) obj;
        ChatProfileLogger.LJFF(conversation);
        IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        EnterImSearchParams enterImSearchParams = new EnterImSearchParams((Activity) context);
        enterImSearchParams.setFrom("SingleChatSearchBlock");
        enterImSearchParams.setType(4);
        enterImSearchParams.setKeys("");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        enterImSearchParams.setConversationId(conversationId);
        enterImSearchParams.setPureUi(true);
        iMessageListServiceLJI.LJIL(enterImSearchParams);
    }
}
