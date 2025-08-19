package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560320LrX {
    public final Message LIZ;

    public C560320LrX(Conversation conversation, String text, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        SystemContent systemContent = new SystemContent();
        systemContent.setType(164);
        systemContent.setScene(str);
        systemContent.setTips(text);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversation);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
        builderLIZ.msgType(1);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        messageBuild.putLocalCache(-1, Boolean.TRUE);
        this.LIZ = messageBuild;
    }
}
