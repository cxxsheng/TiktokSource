package X;

import com.bytedance.falconx.debug.WebOfflineDebug;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0qSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554880qSJ {
    public static List<C1554900qSL> LIZ;
    public static final List<C1554910qSM> LIZIZ = new ArrayList();

    public static void LIZ(long j) {
        if (!WebOfflineDebug.LIZ) {
            return;
        }
        List<C1554910qSM> list = LIZIZ;
        synchronized (list) {
            ((ArrayList) list).add(new C1554910qSM());
        }
    }
}
