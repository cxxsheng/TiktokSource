package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRecGroupLeaveSettings;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionExposureManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856290yIS {
    public static boolean LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (ConversationExtKt.LLIZ(conversation)) {
            if (C522410KUa.LIZIZ(-1, conversation.getLocalKV().get("a:s_sesion_exposure_count")) < ((Number) ImRecGroupLeaveSettings.LIZJ.getValue()).intValue()) {
                return false;
            }
            SessionExposureManager sessionExposureManager = SessionExposureManager.a;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            sessionExposureManager.getClass();
            if (((HashMap) SessionExposureManager.e.getValue()).containsKey(conversationId)) {
                return false;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("a:recommend_group_delete_status", "2");
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C1754620veT.LIZ(conversationId2).LJIILJJIL(linkedHashMap, null);
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("MessageTabConversationUtil_isRecGroupNotAccept", true);
            C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
            String conversationId3 = conversation.getConversationId();
            c1859830yOALJIIIIZZ.getClass();
            C1859830yOA.LJFF(conversationId3, traceLog);
            return true;
        }
        if (!ConversationExtKt.LLILZLL(conversation)) {
            return false;
        }
        return true;
    }
}
