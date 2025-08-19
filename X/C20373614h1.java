package X;

import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;

/* renamed from: X.14h1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class C20373614h1 implements IMessageFilter {
    public final /* synthetic */ GetConversationInfoHandlerMultiInstanceExt LIZ;

    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        return this.LIZ.getAspectWrapper().w2(message, "GetConversationInfoHandlerMultiInstanceExt.getlastHintMessage");
    }
}
