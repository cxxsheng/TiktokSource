package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECPathWhiteLists;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1Y, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1Y {
    public static final C0D1Y LIZ = new C0D1Y();

    public static boolean LIZ(String str) {
        if (str != null) {
            Json json = Json.INSTANCE;
            String ecom_network_monitor_switcher = ECSettingKeys.getECOM_NETWORK_MONITOR_SWITCHER();
            json.getClass();
            List<String> paths = ((ECPathWhiteLists) GsonProtectorUtils.fromJson((Gson) Json.LIZ.getValue(), ecom_network_monitor_switcher, ECPathWhiteLists.class)).getPaths();
            if (paths != null) {
                Iterator<String> it = paths.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(str, it.next())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
