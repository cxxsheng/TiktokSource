package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;

/* renamed from: X.0LrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560310LrW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Conversation conversation, SystemContent systemContent) {
        if (systemContent == null) {
            return;
        }
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.conversation(conversation);
        builderLIZ.content(GsonUtil.LJIIJJI(systemContent));
        builderLIZ.msgType(1);
        Message messageBuild = builderLIZ.build();
        messageBuild.setMsgStatus(5);
        CommonExtKt.addMessage(messageBuild, null);
    }
}
