package X;

import com.bytedance.android.shopping.commentv3.utils.InteractionPerfMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RL {
    public static InteractionPerfMonitor LIZ(String key) {
        InteractionPerfMonitor interactionPerfMonitor;
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy<Map<String, InteractionPerfMonitor>> lazy = InteractionPerfMonitor.LJIIIIZZ;
        if (lazy.getValue().containsKey(key) && (interactionPerfMonitor = lazy.getValue().get(key)) != null) {
            return interactionPerfMonitor;
        }
        InteractionPerfMonitor interactionPerfMonitor2 = new InteractionPerfMonitor();
        lazy.getValue().put(key, interactionPerfMonitor2);
        return interactionPerfMonitor2;
    }
}
