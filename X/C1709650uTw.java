package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709650uTw {
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[PHI: r10
      0x0012: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:7:0x0010, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.im.core.model.Message r11, android.content.Context r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1709650uTw.LIZ(com.bytedance.im.core.model.Message, android.content.Context):boolean");
    }

    public static void LIZIZ(Message message, String conversationId, boolean z) {
        Long lValueOf;
        Long lValueOf2;
        int i;
        String string;
        AIRobotReplyScene aIRobotReplySceneLIZIZ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        Long lValueOf3 = null;
        if (message != null) {
            lValueOf = Long.valueOf(message.getSender());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (message != null) {
            lValueOf2 = Long.valueOf(message.getMsgId());
        } else {
            lValueOf2 = null;
        }
        String strValueOf2 = String.valueOf(lValueOf2);
        if (message != null) {
            lValueOf3 = Long.valueOf(message.getConversationShortId());
        }
        String strValueOf3 = String.valueOf(lValueOf3);
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        Integer numValueOf = Integer.valueOf(i);
        Long lLIZJ = C1708980uSr.LIZJ(message);
        if (message == null || (aIRobotReplySceneLIZIZ = C1709040uSx.LIZIZ(message)) == null || (string = Integer.valueOf(aIRobotReplySceneLIZIZ.getValue()).toString()) == null) {
            string = "0";
        }
        chatRoomApi.replyAIResponseFeedback(new C408090Fsa(strValueOf, strValueOf2, conversationId, strValueOf3, numValueOf, lLIZJ, string)).subscribeOn(Schedulers.io()).onErrorResumeNext(Observable.empty()).subscribe();
    }
}
