package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.async.ImTaskMonitorConfigExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.security.SecureRandom;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753510vcg {
    public static final SecureRandom LIZ = new SecureRandom();

    public static final <R> R LIZ(String taskName, Function0<? extends R> block) {
        double dLIZ;
        Map mapEmptyMap;
        Double d;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        Lazy lazy = ImTaskMonitorConfigExperiment.LIZIZ;
        Map<String, Double> mapLIZIZ = ((C965920b8N) lazy.getValue()).LIZIZ();
        if (mapLIZIZ != null && (d = mapLIZIZ.get(taskName)) != null) {
            dLIZ = d.doubleValue();
        } else {
            dLIZ = ((C965920b8N) lazy.getValue()).LIZ();
        }
        if (LIZ.nextInt(100000) < dLIZ * 100000) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            R rInvoke = block.invoke();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String name = ThreadMethodProxy.currentThread().getName();
            C1723450uqC.LIZ().getClass();
            Set<String> setLLLLLLLZIL = C20433614qh.LJ().LLLLLLLZIL();
            Intrinsics.checkNotNullExpressionValue(setLLLLLLLZIL, "foreGroundConversationIds(...)");
            if (true ^ setLLLLLLLZIL.isEmpty()) {
                C1723450uqC.LIZ().getClass();
                Set<String> setLLLLLLLZIL2 = C20433614qh.LJ().LLLLLLLZIL();
                Intrinsics.checkNotNullExpressionValue(setLLLLLLLZIL2, "foreGroundConversationIds(...)");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII((String) CollectionsKt___CollectionsKt.firstOrNull(setLLLLLLLZIL2));
                if (conversationLJII != null) {
                    mapEmptyMap = C1717280ugF.LJ(conversationLJII);
                    mapEmptyMap.put("in_chat", ProfileManager.VERSION);
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("name", taskName);
            c1849320y7D.LJIJJLI(jCurrentTimeMillis2 - jCurrentTimeMillis, "duration");
            c1849320y7D.LJJIFFI("thread", name);
            C1866710yZG.LJFF("im_task_monitor2", MapsKt__MapsKt.plus(c1849320y7D.builder(), mapEmptyMap));
            return rInvoke;
        }
        return block.invoke();
    }
}
