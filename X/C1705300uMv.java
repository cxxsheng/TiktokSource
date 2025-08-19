package X;

import android.os.Handler;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705300uMv {
    public static final ConcurrentHashMap<String, C1705300uMv> LIZIZ = new ConcurrentHashMap<>();
    public final Map<String, C1705290uMu> LIZ = new LinkedHashMap();

    public final C1705290uMu LIZ(String str) {
        C1705290uMu c1705290uMu = (C1705290uMu) ((LinkedHashMap) this.LIZ).get(str);
        if (c1705290uMu == null) {
            C1705290uMu c1705290uMu2 = new C1705290uMu();
            this.LIZ.put(str, c1705290uMu2);
            return c1705290uMu2;
        }
        return c1705290uMu;
    }

    public final void LIZJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyy onChatDestroy ");
        sb.append(conversationId);
        sb.append(' ');
        sb.append(this);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1705290uMu c1705290uMuLIZ = LIZ(conversationId);
        c1705290uMuLIZ.LIZLLL.clear();
        c1705290uMuLIZ.LIZ.clear();
        c1705290uMuLIZ.LIZIZ = false;
        Handler handler = c1705290uMuLIZ.LIZJ;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
    }

    public final void LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationId() == null) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1705290uMu c1705290uMuLIZ = LIZ(conversationId);
        if (!c1705290uMuLIZ.LIZ.contains(Long.valueOf(message.getMsgId()))) {
            if (message.getMsgId() != 0) {
                c1705290uMuLIZ.LIZ.add(Long.valueOf(message.getMsgId()));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("yyyyyyyyyyy mobExposeItem ");
            sb.append(message.getMsgId());
            sb.append(' ');
            sb.append(c1705290uMuLIZ);
            IMLog.LIZ(StringBuilderCache.release(sb));
            c1705290uMuLIZ.LIZLLL.add(message);
        }
    }

    public final void LIZLLL(String conversationId, String from) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyy onChatStop ");
        sb.append(conversationId);
        sb.append(' ');
        sb.append(this);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1705290uMu c1705290uMuLIZ = LIZ(conversationId);
        c1705290uMuLIZ.LIZIZ = false;
        Handler handler = c1705290uMuLIZ.LIZJ;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        c1705290uMuLIZ.LJ.run();
    }

    public final void LJ(String conversationId, String from) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyy onCreateMob ");
        sb.append(conversationId);
        sb.append(' ');
        sb.append(this);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1705290uMu c1705290uMuLIZ = LIZ(conversationId);
        c1705290uMuLIZ.LIZIZ = true;
        if (c1705290uMuLIZ.LIZJ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
            QmiHandler.setName2(transmitHandler, "IMMsgCardShowExposureManager_onCreateMob");
            c1705290uMuLIZ.LIZJ = transmitHandler;
        }
        Handler handler = c1705290uMuLIZ.LIZJ;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        c1705290uMuLIZ.LIZ();
    }
}
