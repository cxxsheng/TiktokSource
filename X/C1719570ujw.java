package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719570ujw extends BaseImComponent {
    public final Conversation g;
    public boolean h;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1719570ujw(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.g = conversation;
    }

    public final void LJIJ(ImOneCardViewContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.getType() != 8807 || this.h || Intrinsics.areEqual(this.g.getLocalKV().get("a:s_hot_selling_guide_notice"), ProfileManager.VERSION)) {
            return;
        }
        this.h = true;
        String conversationId = this.g.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1754620veT.LIZ(conversationId).LJIJ("a:s_hot_selling_guide_notice", ProfileManager.VERSION, new IRequestListener<Conversation>() { // from class: X.0ujx
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                C1754270vdu.LIZLLL().LJJIFFI(this.a.g);
            }
        }, true);
    }
}
