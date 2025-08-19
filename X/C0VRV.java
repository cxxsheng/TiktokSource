package X;

import com.ss.android.account.TTAccountInit;
import java.util.List;
import java.util.Map;

/* renamed from: X.0VRV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRV {
    public static C0VRU LIZ(String str, int i, List list, Map map) {
        C0VRZ c0vrzLIZ = TTAccountInit.getConfig().LIZ();
        if (c0vrzLIZ != null) {
            return c0vrzLIZ.LJ(str, i, list, map);
        }
        return null;
    }
}
