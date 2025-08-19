package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.GroupSessionData;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860680yPX implements InterfaceC1861790yRK {
    public final InjectionAware LIZ;
    public final SessionListLogicApi LIZIZ;
    public final C1860970yQ0 LIZJ;

    @Override // X.InterfaceC1861790yRK
    public final IMSessionInteract LIZ(AbstractC1860600yPP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InjectionAware injectionAware = this.LIZ;
        String conversationId = data.LIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return new GroupSessionInteract(injectionAware, conversationId, (GroupSessionData) data, this.LIZJ, this.LIZIZ);
    }

    @Override // X.InterfaceC1861790yRK
    public final boolean LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (conversation.isGroupChat() && !C1856290yIS.LIZ(conversation)) {
            return true;
        }
        return false;
    }

    public C1860680yPX(InjectionAware injectionAware, BaseSessionListLogic logicApi, C1860970yQ0 logHelper) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(logicApi, "logicApi");
        Intrinsics.checkNotNullParameter(logHelper, "logHelper");
        this.LIZ = injectionAware;
        this.LIZIZ = logicApi;
        this.LIZJ = logHelper;
    }
}
