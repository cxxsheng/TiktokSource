package X;

import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A22, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A22 {
    @JvmStatic
    public static final boolean LIZ(RoomCreateInfo createInfo) {
        List<C2491709iq> list;
        Intrinsics.checkNotNullParameter(createInfo, "createInfo");
        List<Integer> list2 = createInfo.y;
        if ((list2 == null || list2.contains(5)) && (list = createInfo.x) != null) {
            for (C2491709iq c2491709iq : list) {
                if (c2491709iq.b == 46 && c2491709iq.c == 26) {
                    return true;
                }
            }
        }
        return false;
    }
}
