package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755100vfF extends CommonSettingTextBlock<C1755100vfF> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String conversationId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        ChatProfileLogger.LJFF(conversationLJII);
        LJJIJ();
        IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        EnterImSearchParams enterImSearchParams = new EnterImSearchParams((Activity) context);
        enterImSearchParams.setFrom("GroupSearchBlock");
        enterImSearchParams.setType(4);
        enterImSearchParams.setKeys("");
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        enterImSearchParams.setConversationId(conversationId);
        enterImSearchParams.setPureUi(true);
        iMessageListServiceLJI.LJIL(enterImSearchParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1755100vfF(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
