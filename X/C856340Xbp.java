package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewDataManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856340Xbp {
    public static final C856340Xbp LIZ = new C856340Xbp();

    public static boolean LIZ(String taskId, Map map) {
        Lazy lazy = PizzaPopViewDataManager.LIZ;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        PizzaPopViewComponentData pizzaPopViewComponentData = (PizzaPopViewComponentData) PizzaPopViewDataManager.LIZJ().get(taskId);
        if (pizzaPopViewComponentData == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fillPizzaCommonMsg failed. taskId:");
            sb.append(taskId);
            sb.append(' ');
            C856410Xbw.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        pizzaPopViewComponentData.LIZ(map);
        return true;
    }
}
