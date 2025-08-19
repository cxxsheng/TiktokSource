package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860810yPk implements InterfaceC1861790yRK {
    public final InjectionAware LIZ;
    public final SessionListLogicApi LIZIZ;

    @Override // X.InterfaceC1861790yRK
    public final boolean LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        return conversation.isSingleChat();
    }

    @Override // X.InterfaceC1861790yRK
    public final IMSessionInteract LIZ(AbstractC1860600yPP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InjectionAware injectionAware = this.LIZ;
        String conversationId = data.LIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return new SingleSessionInteract(injectionAware, conversationId, (SingleSessionData) data, this.LIZIZ);
    }

    public C1860810yPk(InjectionAware injectionAware, BaseSessionListLogic logicApi) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(logicApi, "logicApi");
        this.LIZ = injectionAware;
        this.LIZIZ = logicApi;
    }
}
