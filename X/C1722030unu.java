package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722030unu {
    public static boolean LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() != 5 || msg.isSelf() || CommonExtKt.LJJJLL(msg) || C1731290v2q.LJIIL(msg)) {
            return false;
        }
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        Boolean bool = Boolean.TRUE;
        String secSender = msg.getSecSender();
        lightInteractionService.getClass();
        String strLJIIJJI = LightInteractionService.LJIIJJI(bool, secSender, msg);
        if (strLJIIJJI == null || strLJIIJJI.length() == 0) {
            return false;
        }
        String strLIZ = null;
        BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(strLJIIJJI, true, null, 4);
        if (baseInteractionMessageConfLIZIZ != null) {
            strLIZ = baseInteractionMessageConfLIZIZ.LIZ();
        }
        return StringUtilKt.isNotNullOrEmpty(strLIZ);
    }

    public static void LIZIZ(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!z) {
            C1722040unv.LIZIZ.remove(conversationId);
        } else {
            C1722040unv.LIZIZ.put(conversationId, Boolean.valueOf(z));
        }
    }
}
