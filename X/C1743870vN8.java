package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743870vN8 {
    public static final IIMXRtcProxy LIZ = C1754270vdu.LIZ().getProxy().getXrtcProxy();

    public static void LIZ(List list) {
        Message message;
        String strLJJIIJ;
        String conversationId = null;
        if (list != null) {
            message = (Message) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            message = null;
        }
        IIMXRtcProxy iIMXRtcProxy = LIZ;
        if (iIMXRtcProxy != null) {
            strLJJIIJ = iIMXRtcProxy.LJJIIJ();
        } else {
            strLJJIIJ = null;
        }
        if (message != null) {
            conversationId = message.getConversationId();
        }
        if (Intrinsics.areEqual(strLJJIIJ, conversationId)) {
            try {
                ThreadExtensionKt.LIZ(new ALambdaS865S0100000_34(message, 936));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.fee130", "ogme", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
