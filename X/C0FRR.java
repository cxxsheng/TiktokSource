package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRR extends CommonSettingTextBlock<C0FRR> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String conversationId;
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        Context context = LJIILJJIL().getContext();
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        C398470Fd4.LIZIZ(context, conversationId, new Runnable() { // from class: X.0FRS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Conversation conversation = conversationLJII;
                if (conversation != null && ConversationExtKt.LLJL(conversation, C1740710vI2.LJ(), null, null, null)) {
                    ChatProfileLogger.LJIIIZ(conversationLJII, "chat_setting", null, 4);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FRR(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
