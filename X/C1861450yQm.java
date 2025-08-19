package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861450yQm {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0K4t] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    public static void LIZ(TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        C1837890xom.LIZ().getClass();
        List<Conversation> listLJLJJL = C20433614qh.LJIIIZ().LJLJJL();
        if (listLJLJJL == null) {
            return;
        }
        ?? linkedHashMap = new LinkedHashMap();
        Iterator it = listLJLJJL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Conversation conversation = (Conversation) it.next();
            BaseSessionListLogic.Companion.getClass();
            AbstractC1860600yPP abstractC1860600yPPLIZ = BaseSessionListLogic.Companion.LIZ(conversation, null);
            if (abstractC1860600yPPLIZ != null) {
                linkedHashMap.put(conversation.getConversationId(), abstractC1860600yPPLIZ);
            }
            if (!NoticeSessionUtilsKt.LJI) {
                NoticeSessionUtilsKt.LIZLLL("ripsSession/account", "current is not active...");
                linkedHashMap = MapsKt__MapsKt.emptyMap();
                break;
            }
        }
        Iterator it2 = FoldSessionListLogic.mCallbacks.iterator();
        while (it2.hasNext()) {
            ((InterfaceC515840K4t) it2.next()).onQuerySessionData(linkedHashMap, traceLog);
        }
    }
}
