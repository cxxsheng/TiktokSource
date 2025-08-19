package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504820JkD {
    public static final HashMap<String, C504830JkE> LIZ = new HashMap<>();

    public static C504830JkE LIZ() {
        HashMap<String, C504830JkE> map = LIZ;
        C504830JkE c504830JkE = map.get("search_middle_page");
        if (c504830JkE == null) {
            c504830JkE = new C504830JkE();
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jCurrentTimeMillis);
            sb.append('_');
            sb.append(DeviceRegisterManager.getDeviceId());
            Intrinsics.checkNotNullParameter(StringBuilderCache.release(sb), "<set-?>");
            map.put("search_middle_page", c504830JkE);
        }
        return c504830JkE;
    }
}
