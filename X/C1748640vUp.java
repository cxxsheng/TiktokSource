package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.CommandMessage;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748640vUp implements InterfaceC20414314na {
    public static final C1748640vUp LIZ = new C1748640vUp();

    @Override // X.InterfaceC20412414nH
    public final void LIZ(Message msgBody, CommandMessage commandMessage, int i) {
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        C1855070yGU.LIZIZ.LJIIIIZZ().LJIILJJIL(msgBody);
        String str = null;
        if (msgBody.getMsgType() == MessageType.MESSAGE_TYPE_BIZ_COMMAND.getValue() && !TextUtils.isEmpty(msgBody.getContent())) {
            IMModuleTag iMModuleTag = IMModuleTag.CONSECUTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle command msg: ");
            sb.append(msgBody);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            try {
                JSONObject jSONObject = new JSONObject(msgBody.getContent());
                String strOptString = jSONObject.optString("command_type");
                String strOptString2 = jSONObject.optString("scope");
                if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                    InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
                    Intrinsics.checkNotNull(strOptString2);
                    interfaceC1726040uuNLJIJJLI.LJIIIZ(strOptString2);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.biz16", "hcomcom5ms", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (IMClearMsgExp.LIZ() && msgBody.getMsgType() == MessageType.MESSAGE_TYPE_COMMAND.getValue() && commandMessage != null && commandMessage.LIZ == 3 && i == 2 && (conversationLJII = C1723450uqC.LIZ().LJII(msgBody.getConversationId())) != null) {
            IMLog2.LJIIJ(IMModuleTag.CLEAR_MSG, " flag local show_empty_conv", null);
            if (commandMessage != null) {
                str = commandMessage.LJJIJIL;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                ConversationExtKt.LJJI(conversationLJII);
            } else {
                ConversationExtKt.LJII(conversationLJII);
            }
        }
    }
}
