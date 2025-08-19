package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bd.im.model.share.MobParams;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393830FPm extends CommonSettingTextBlock<C393830FPm> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        int i;
        super.LJJIIZI();
        if (GroupConfigsManager.LLIIIL(C1723450uqC.LIZ().LJII(this.f3733t))) {
            i = 0;
        } else {
            i = 8;
        }
        LJJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity activity = (FragmentActivity) context;
        MobParams mobParams = new MobParams("chat_setting", null, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversationLJII));
        if (interfaceC2249731Cum != null) {
            interfaceC2249731Cum.LJJLIL(activity, conversationLJII, mobParams, null);
        }
        ChatProfileLogger.LJII(conversationLJII, "chat_setting");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C393830FPm(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (GroupConfigsManager.LLIIIL(C1723450uqC.LIZ().LJII(this.f3733t))) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        LJJIIJ(i2);
    }
}
