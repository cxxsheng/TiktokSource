package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E0H, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E0H {
    public static C2278251Dzg LIZ(String playerKey) {
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        if (playerKey.length() == 0) {
            return null;
        }
        HashMap<String, C2278251Dzg> map = C2278251Dzg.LJIIIZ;
        C2278251Dzg c2278251Dzg = map.get(playerKey);
        if (c2278251Dzg == null) {
            C2278251Dzg c2278251Dzg2 = new C2278251Dzg();
            map.put(playerKey, c2278251Dzg2);
            return c2278251Dzg2;
        }
        return c2278251Dzg;
    }
}
